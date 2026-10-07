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
    vec2 noiseCoords = v_texCoords * 3.0 + vec2(0.0, -u_time * 1.5);
    float fireNoise = noise(noiseCoords);

    // Возводим dist в квадрат (dist * dist).
    // Это гарантирует, что в центре экрана (где dist близко к 0) искажения вообще не будет!
    // Игрок будет четко видеть окружение перед собой.
    float distortStrength = (dist * dist) * 0.025 * effect;

    vec2 distortedCoords = v_texCoords + vec2(fireNoise - 0.5, fireNoise - 0.5) * distortStrength;

    // --- 2. СЕМПЛИРОВАНИЕ ТЕКСТУРЫ ---
    vec4 color = texture2D(u_texture, distortedCoords) * v_color;

    // --- 3. МЯГКАЯ ПУЛЬСАЦИЯ И СБАЛАНСИРОВАННЫЙ ЦВЕТ ---
    // Замедляем пульсацию, делая её похожей на тяжелое дыхание, а не на эпилептический сбой
    float pulse = sin(u_time * 3.0) * 0.05 + 0.95;

    // Снижаем интенсивность красного прилива (0.15 вместо 0.75), чтобы он не выжигал глаза
    color.r += effect * 0.15 * fireNoise * pulse;
    // Меньше душим зеленый и синий каналы, сохраняя читаемость игровых текстур
    color.g *= 1.0 - (effect * 0.15);
    color.b *= 1.0 - (effect * 0.25);

    // --- 4. КОМФОРТНАЯ ВИНЬЕТКА ТЕМНОТЫ (НЕ СЛЕПИТ КРАСНЫМ) ---
    // Делаем границы виньетки шире, чтобы переход был очень мягким
    float vignetteStart = mix(0.85, 0.55, effect);
    float vignetteEnd = mix(0.4, 0.25, effect);
    float vignette = smoothstep(vignetteStart, vignetteEnd, dist);

    // Вместо ядовито-красного (1.0, 0.0, 0.0) уводим края в глубокий хоррор-дымный цвет
    // Темно-серый с едва заметным багровым отливом
    vec3 vignetteColor = vec3(0.08, 0.01, 0.01) * effect;

    color.rgb = mix(vignetteColor, color.rgb, vignette);

    gl_FragColor = color;
}
