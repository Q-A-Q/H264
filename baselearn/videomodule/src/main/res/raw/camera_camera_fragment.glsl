
#extension GL_OES_EGL_image_external : require

precision lowp float;
//片元 main  坐标值
varying vec2 aCoord;
//变量  第几个   0
uniform samplerExternalOES  vTexture;

void main() {
//    //    静止红色 gl_FragColor 输出的
    gl_FragColor=texture2D(vTexture,aCoord);


}

