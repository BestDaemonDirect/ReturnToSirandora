#ifdef GL_ES
precision mediump float;
#endif

varying vec4 v_color;
varying vec2 v_texCoords;

uniform sampler2D u_texture;

uniform float u_proximity; // 0.0 — далеко, 1.0 — очень близко
uniform float u_time;      // время для анимации

void main() {
    // Сила эффекта
    float effect = clamp(u_proximity, 0.0, 1.0);

    // Центр экрана
    vec2 center = vec2(0.5, 0.5);

    // Направление от центра к текущему пикселю
    vec2 direction = v_texCoords - center;

    // Волнообразное искажение
    float wave = sin(u_time * 5.0 + length(direction) * 35.0);

    // Сильнее искажаем края экрана
    float edgeStrength = length(direction) * 2.0;

    vec2 distortedCoords = v_texCoords;

    distortedCoords += direction
        * wave
        * edgeStrength
        * 0.055
        * effect;

    // Красный оттенок при приближении убийцы
    vec4 color = texture2D(u_texture, distortedCoords) * v_color;

    color.r += effect * 0.8;
    color.g *= 1.0 - effect * 0.45;
    color.b *= 1.0 - effect * 0.45;

    // Лёгкое затемнение краёв
    float vignette = smoothstep(0.85, 0.25, length(direction));
    color.rgb *= mix(0.75, 1.0, vignette * (1.0 - effect * 0.4));

    gl_FragColor = color;
}