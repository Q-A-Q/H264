package com.lucas.videomodule.opengl.normal

import android.content.Context
import android.opengl.GLES20
import java.io.BufferedReader
import java.io.IOException
import java.io.InputStreamReader
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.nio.FloatBuffer


/**
 * @author lucas
 * @data 2024/6/20
 * @desc
 */
class ScreenFilter(context: Context){
    var program = 0
    private var vPosition = 0
    private var vCoord = 0

    private var vTexture = 0
    private var vMatrix = 0
    var vertexBuffer: FloatBuffer? = null
    var textureBuffer: FloatBuffer? = null

    var VERTEX = floatArrayOf(
        -1.0f, -1.0f,
        1.0f, -1.0f,
        -1.0f, 1.0f,
        1.0f, 1.0f
    )

    //    输出坐标系
    var TEXTURE = floatArrayOf(
        0.0f, 0.0f,
        1.0f, 0.0f,
        0.0f, 1.0f,
        1.0f, 1.0f
    )
    init {
        //        -----------------------------------------顶点----------------------

        val vertexShared = readRawTextFile(context, com.lucas.videomodule.R.raw.camera_base_vert )
        val vShared=GLES20.glCreateShader(GLES20.GL_VERTEX_SHADER)
        GLES20.glShaderSource(vShared, vertexShared)
        //编译（配置）
        GLES20.glCompileShader(vShared)
        //查看配置 是否成功
        var status = IntArray(1)
        GLES20.glGetShaderiv(vShared, GLES20.GL_COMPILE_STATUS, status, 0)
        if(status[0] != GLES20.GL_TRUE) {
            //失败
            throw  IllegalStateException("load vertex shader:" + GLES20.glGetShaderInfoLog
                (vShared));


        }


        //        -----------------------------------------片元----------------------
        val fragSharder = readRawTextFile(context, com.lucas.videomodule.R.raw.camera_base_fragment)
        val fShader = GLES20.glCreateShader(GLES20.GL_FRAGMENT_SHADER)
        GLES20.glShaderSource(fShader, fragSharder)
//java  javac  class
        //编译（配置）
        //java  javac  class
        //编译（配置）
        GLES20.glCompileShader(fShader)
//编译成功
        //查看配置 是否成功
        //编译成功
        //查看配置 是否成功
        status = IntArray(1)
        GLES20.glGetShaderiv(fShader, GLES20.GL_COMPILE_STATUS, status, 0)
        check(!(status[0] !== GLES20.GL_TRUE)) {
            //失败
            "load fragment shader:" + GLES20.glGetShaderInfoLog(fShader)
        }
       // /----------------------创建一个总程序------------exe------
        program=GLES20.glCreateProgram();
        //         加载顶点程序
        GLES20.glAttachShader(program, vShared);
        //         加载片元程序
        GLES20.glAttachShader(program, fShader);

        //链接着色器程序  gou 激活状态
        GLES20.glLinkProgram(program);

        // /---------------创建接收找色器buffer-------------
        //第一步建立ByteBuffer
        vertexBuffer = ByteBuffer.allocateDirect(4 * 2 * 4).order(ByteOrder.nativeOrder()).asFloatBuffer()
        vertexBuffer?.clear()
        vertexBuffer?.put(VERTEX);

        textureBuffer = ByteBuffer.allocateDirect(4 * 4 * 2).order(ByteOrder.nativeOrder()).asFloatBuffer();
        textureBuffer?.clear();
        textureBuffer?.put(TEXTURE);
    }

    fun onDraw(mWidth: Int, mHeight: Int, mtx: FloatArray?, textures: Int) {
//        GPU
        GLES20.glViewport(0, 0, mWidth, mHeight)
        GLES20.glUseProgram(program)
        //        原因  第二次读  重新读
        vertexBuffer!!.position(0)
        textureBuffer!!.position(0)
        //定位到GPU的变量地址
//定位到GPU的变量地址
        vPosition = GLES20.glGetAttribLocation(program, "vPosition")
        vCoord = GLES20.glGetAttribLocation(program, "vCoord")
        //        定位到 GPu 的片元程序的 变量vTexture
        vTexture = GLES20.glGetUniformLocation(program, "vTexture")
        //变换矩阵， 需要将原本的vCoord（01,11,00,10） 与矩阵相乘
        vMatrix = GLES20.glGetUniformLocation(program, "vMatrix")
        //将cpu的数据 传给GPU vPosition
//        1    GPU的 变量地址
//        2          每个坐标  有几个值组成
//        3

//
        GLES20.glVertexAttribPointer(vPosition, 2, GLES20.GL_FLOAT, false, 0, vertexBuffer)
        //        GPU启动 了变量
        GLES20.glEnableVertexAttribArray(vPosition)

//-------------------------------------vCoord------------------------------
//
        GLES20.glVertexAttribPointer(vCoord, 2, GLES20.GL_FLOAT, false, 0, textureBuffer)
        //        GPU启动 了变量
        GLES20.glEnableVertexAttribArray(vCoord)

//
        GLES20.glActiveTexture(GLES20.GL_TEXTURE0)
        //        绑定一个采样器  摄像头的内容  textures
        GLES20.glBindTexture(GLES20.GL_TEXTURE0, textures)

//        传值    片元  变量    不需要
//        定位到  片元的变量 第一次  懵 opengl  输出视频
//        GPU  摄像头 采集数据    现在第几个图层
        GLES20.glUniform1i(vTexture, 0)
        GLES20.glUniformMatrix4fv(vMatrix, 1, false, mtx, 0)

//        通知GPU渲染
        GLES20.glDrawArrays(GLES20.GL_TRIANGLE_STRIP, 0, 4)
    }


   private fun readRawTextFile(context: Context, rawId: Int): String? {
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
}