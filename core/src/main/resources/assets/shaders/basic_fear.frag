#ifdef GL_ES
precision mediump float;
#endif

varying vec4 v_color;
varying vec2 v_texCoords;

uniform sampler2D u_texture;

uniform float u_proximity; // От 0.0 (далеко) до 1.0 (вплотную)
uniform float u_time;

// Оптимизированный генератор шума для мягкого тепла
float hash(vec2 p) {
    p = fract(p * vec2(123.34, 456.21));
    p += dot(p, p + 45.32);
    return fract(p.x * p.y);
}

float noise(vec2 p) {
    vec2 i = floor(p);
    vec2 f = fract(p);
    float a = hash(i);
    float b = hash(i + vec2(1.0, 0.0));
    float c = hash(i + vec2(0.0, 1.0));
    float d = hash(i + vec2(1.0, 1.0));
    vec2 u = f * f * (3.0 - 2.0 * f);
    return mix(a, b, u.x) + (c - a) * u.y * (1.0 - u.x) + (d - b) * u.x * u.y;
}

void main() {
    float effect = clamp(u_proximity, 0.0, 1.0);
    vec2 center = vec2(0.5, 0.5);
    vec2 direction = v_texCoords - center;
    float dist = length(direction);

    // --- 1. ЛЕГКОЕ ИСКАЖЕНИЕ (ТОЛЬКО НА ОКРАИНАХ) ---
    vec2 noiseCoords = v_texCoords * 6.0 + vec2(0.0, -u_time * effect);
    float fireNoise = noise(noiseCoords);

    // Возводим dist в квадрат (dist * dist).
    // Это гарантирует, что в центре экрана (где dist близко к 0) искажения вообще не будет!
    // Игрок будет четко видеть окружение перед собой.
    float distortStrength = (dist * dist) * 0.1 * effect;

    vec2 distortedCoords = v_texCoords + vec2(fireNoise - 0.5, fireNoise - 0.5) * distortStrength;

    // --- 2. СЕМПЛИРОВАНИЕ ТЕКСТУРЫ ---
    vec4 color = texture2D(u_texture, distortedCoords) * v_color;

    // --- 3. МЯГКИЙ КРАСНЫЙ ОТТЕНОК ---
    color.r += effect * 0.04 * fireNoise;
    color.g *= 1.0 - effect * 0.10;
    color.b *= 1.0 - effect * 0.18;

    float baseStart = 0.80;
    float baseEnd = 0.35;

    // Дополнительная пульсация при приближении
    float pulse = sin(u_time * 8.0) * 0.5 + 0.5;
    float pulseStrength = effect * 0.08;

    float vignetteStart = mix(baseStart, 0.55, effect);
    float vignetteEnd = mix(baseEnd, 0.20, effect);

    vignetteStart += (pulse - 0.5) * pulseStrength;
    vignetteEnd += (pulse - 0.5) * pulseStrength * 0.4;

    // Маска: 1.0 — видно изображение, 0.0 — чёрный цвет
    float vignette = smoothstep(vignetteStart, vignetteEnd, dist);

    // Постоянное затемнение + дополнительное при приближении
    float vignetteAlpha = 0.85;

    color.rgb = mix(
            vec3(0.0),
            color.rgb,
            mix(1.0, vignette, vignetteAlpha)
    );

    gl_FragColor = color;
}
