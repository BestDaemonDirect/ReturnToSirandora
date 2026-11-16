#ifdef GL_ES
    precision mediump float;
#endif


varying vec4 v_color;
varying vec2 v_texCoord;

uniform sampler2D u_texture;

uniform vec3 u_sourceColor;
uniform vec3 u_targetColor;

void main(){
    vec4 texColor = texture2D(u_texture, v_texCoord);

    float diff = distance(texColor.rgb, u_sourceColor);

    float mask = 1.0 - smoothstep(0.01, 0.08, diff);

    vec3 result = mix(texColor.rgb, u_targetColor, mask);

    gl_FragColor = vec4(result, texColor.a) * v_color;

}