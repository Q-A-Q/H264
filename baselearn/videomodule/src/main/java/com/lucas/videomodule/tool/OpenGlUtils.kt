package com.lucas.videomodule.tool

import android.content.Context
import android.opengl.GLES20
import java.io.BufferedReader
import java.io.IOException
import java.io.InputStreamReader


/**
 * @author lucas
 * @data 2024/6/20
 * @desc
 */
object OpenGlUtils {
    val VERTEX = floatArrayOf(
        -1.0f, -1.0f,
        1.0f, -1.0f,
        -1.0f, 1.0f,
        1.0f, 1.0f
    )

    val TEXURE = floatArrayOf(
        0.0f, 1.0f,
        1.0f, 1.0f,
        0.0f, 0.0f,
        1.0f, 0.0f
    )

    val TEXTURE_NO_ROTATION = floatArrayOf(
        0.0f, 1.0f,
        1.0f, 1.0f,
        0.0f, 0.0f,
        1.0f, 0.0f
    )

    fun glGenTextures(textures: IntArray) {
        GLES20.glGenTextures(textures.size, textures, 0)
        for (i in textures.indices) {
            //与摄像头不同,摄像头是外部纹理 external oes
            GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, textures[i])
            /**
             * 必须：设置纹理过滤参数设置
             */
            /*设置纹理缩放过滤*/
            // GL_NEAREST: 使用纹理中坐标最接近的一个像素的颜色作为需要绘制的像素颜色
            // GL_LINEAR:  使用纹理中坐标最接近的若干个颜色，通过加权平均算法得到需要绘制的像素颜色
            // 后者速度较慢，但视觉效果好
            GLES20.glTexParameteri(
                GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_MAG_FILTER,
                GLES20.GL_LINEAR
            ) //放大过滤
            GLES20.glTexParameteri(
                GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_MIN_FILTER,
                GLES20.GL_LINEAR
            ) //缩小过滤
            /**
             * 可选：设置纹理环绕方向
             */
            //纹理坐标的范围是0-1。超出这一范围的坐标将被OpenGL根据GL_TEXTURE_WRAP参数的值进行处理
            //GL_TEXTURE_WRAP_S, GL_TEXTURE_WRAP_T 分别为x，y方向。
            //GL_REPEAT:平铺
            //GL_MIRRORED_REPEAT: 纹理坐标是奇数时使用镜像平铺
            //GL_CLAMP_TO_EDGE: 坐标超出部分被截取成0、1，边缘拉伸
//            GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_WRAP_S,
//                    GLES20.GL_CLAMP_TO_EDGE);
//            GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_WRAP_T,
//                    GLES20.GL_CLAMP_TO_EDGE);
            GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0)
        }
    }

    fun readRawTextFile(context: Context, rawId: Int): String? {
        val raw = context.resources.openRawResource(rawId)
        val br = BufferedReader(InputStreamReader(raw))
        var line: String?
        val sb = StringBuilder()
        try {
            while (br.readLine().also { line = it } != null) {
                sb.append(line)
                sb.append("\n")
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        try {
            br.close()
        } catch (e: IOException) {
            e.printStackTrace()
        }
        return sb.toString()
    }


    fun loadProgram(vertexShared: String?, fragSharder: String?): Int {
        /**
         * 顶点着色器
         */
        val vShader = GLES20.glCreateShader(GLES20.GL_VERTEX_SHADER)
        //加载着色器代码
        GLES20.glShaderSource(vShader, vertexShared)
        //编译（配置）
        GLES20.glCompileShader(vShader)

        //查看配置 是否成功
        val status = IntArray(1)
        GLES20.glGetShaderiv(vShader, GLES20.GL_COMPILE_STATUS, status, 0)
        check(status[0] == GLES20.GL_TRUE) {
            //失败
            "load vertex shader:" + GLES20.glGetShaderInfoLog(vShader)
        }
        /**
         * 片元着色器
         * 流程和上面一样
         */
        val fShader = GLES20.glCreateShader(GLES20.GL_FRAGMENT_SHADER)
        //加载着色器代码
        GLES20.glShaderSource(fShader, fragSharder)
        //编译（配置）
        GLES20.glCompileShader(fShader)

        //查看配置 是否成功
        GLES20.glGetShaderiv(fShader, GLES20.GL_COMPILE_STATUS, status, 0)
        check(status[0] == GLES20.GL_TRUE) {
            //失败
            "load fragment shader:" + GLES20.glGetShaderInfoLog(vShader)
        }
        /**
         * 创建着色器程序
         */
        val program = GLES20.glCreateProgram()
        //绑定顶点和片元
        GLES20.glAttachShader(program, vShader)
        GLES20.glAttachShader(program, fShader)
        //链接着色器程序
        GLES20.glLinkProgram(program)


        //获得状态
        GLES20.glGetProgramiv(program, GLES20.GL_LINK_STATUS, status, 0)
        check(status[0] == GLES20.GL_TRUE) { "link program:" + GLES20.glGetProgramInfoLog(program) }
        GLES20.glDeleteShader(vShader)
        GLES20.glDeleteShader(fShader)

//        //        -----------------------------------------顶点----------------------
//
//        val vShared=GLES20.glCreateShader(GLES20.GL_VERTEX_SHADER)
//        GLES20.glShaderSource(vShared, vertexShared)
//        //编译（配置）
//        GLES20.glCompileShader(vShared)
//        //查看配置 是否成功
//        var status = IntArray(1)
//        GLES20.glGetShaderiv(vShared, GLES20.GL_COMPILE_STATUS, status, 0)
//        if(status[0] != GLES20.GL_TRUE) {
//            //失败
//            throw  IllegalStateException("load vertex shader:" + GLES20.glGetShaderInfoLog
//                (vShared));
//
//
//        }
//
//
//        //        -----------------------------------------片元----------------------
//        val fShader = GLES20.glCreateShader(GLES20.GL_FRAGMENT_SHADER)
//        GLES20.glShaderSource(fShader, fragSharder)
////java  javac  class
//        //编译（配置）
//        //java  javac  class
//        //编译（配置）
//        GLES20.glCompileShader(fShader)
////编译成功
//        //查看配置 是否成功
//        //编译成功
//        //查看配置 是否成功
//        status = IntArray(1)
//        GLES20.glGetShaderiv(fShader, GLES20.GL_COMPILE_STATUS, status, 0)
//        check(!(status[0] !== GLES20.GL_TRUE)) {
//            //失败
//            "load fragment shader:" + GLES20.glGetShaderInfoLog(fShader)
//        }
//        // /----------------------创建一个总程序------------exe------
//        val program=GLES20.glCreateProgram();
//        //         加载顶点程序
//        GLES20.glAttachShader(program, vShared);
//        //         加载片元程序
//        GLES20.glAttachShader(program, fShader);
//
//        //链接着色器程序  gou 激活状态
//        GLES20.glLinkProgram(program);


        return program
    }

}