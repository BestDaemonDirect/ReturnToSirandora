attribute vec4 a_position;
attribute vec4 a_color;
attribute vec2 a_texCoord;

uniform mat4 u_projCamera;

varying vec4 v_color;
varying vec2 v_texCoord;

void main(){
    v_color = a_color;
    v_texCoord = a_texCoord;

    gl_Position = u_projCamera * a_position;

}
