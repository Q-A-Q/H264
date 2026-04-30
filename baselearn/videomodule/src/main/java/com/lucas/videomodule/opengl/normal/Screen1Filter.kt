package com.lucas.videomodule.opengl.normal

import android.content.Context
import android.opengl.GLES20
import android.opengl.GLES20.GL_FLOAT
import android.opengl.GLES20.GL_TEXTURE0
import com.lucas.videomodule.R
import com.lucas.videomodule.tool.OpenGlUtils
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
class Screen1Filter(context: Context){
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
        val vertShared = OpenGlUtils.readRawTextFile(context, R.raw.camera_base_vert)
        val fragShared = OpenGlUtils.readRawTextFile(context, R.raw.camera_base_fragment)
        program=OpenGlUtils.loadProgram(vertShared, fragShared)

        //建立ByteBuffer通道
        vertexBuffer =
            ByteBuffer.allocateDirect(4 * 2 * 4).order(ByteOrder.nativeOrder()).asFloatBuffer()
        vertexBuffer?.clear()
        vertexBuffer?.put(VERTEX);

        textureBuffer =
            ByteBuffer.allocateDirect(4 * 4 * 2).order(ByteOrder.nativeOrder()).asFloatBuffer();
        textureBuffer?.clear();
        textureBuffer?.put(TEXTURE);
    }

    fun onDraw(mWidth: Int, mHeight: Int, mtx: FloatArray?, textures: Int) {
//        GPU
//        GLES20.glViewport(0, 0, mWidth, mHeight)
//        GLES20.glUseProgram(program)
//        //        原因  第二次读  重新读
//        vertexBuffer!!.position(0)
//        textureBuffer!!.position(0)
//        //定位到GPU的变量地址
////定位到GPU的变量地址
//        vPosition = GLES20.glGetAttribLocation(program, "vPosition")
//        vCoord = GLES20.glGetAttribLocation(program, "vCoord")
//        //        定位到 GPu 的片元程序的 变量vTexture
//        vTexture = GLES20.glGetUniformLocation(program, "vTexture")
//        //变换矩阵， 需要将原本的vCoord（01,11,00,10） 与矩阵相乘
//        vMatrix = GLES20.glGetUniformLocation(program, "vMatrix")
//        //将cpu的数据 传给GPU vPosition
////        1    GPU的 变量地址
////        2          每个坐标  有几个值组成
////        3
//
////
//        GLES20.glVertexAttribPointer(vPosition, 2, GLES20.GL_FLOAT, false, 0, vertexBuffer)
//        //        GPU启动 了变量
//        GLES20.glEnableVertexAttribArray(vPosition)
//
////-------------------------------------vCoord------------------------------
////
//        GLES20.glVertexAttribPointer(vCoord, 2, GLES20.GL_FLOAT, false, 0, textureBuffer)
//        //        GPU启动 了变量
//        GLES20.glEnableVertexAttribArray(vCoord)
//
////
//        GLES20.glActiveTexture(GLES20.GL_TEXTURE0)
//        //        绑定一个采样器  摄像头的内容  textures
//        GLES20.glBindTexture(GLES20.GL_TEXTURE0, textures)
//
////        传值    片元  变量    不需要
////        定位到  片元的变量 第一次  懵 opengl  输出视频
////        GPU  摄像头 采集数据    现在第几个图层
//        GLES20.glUniform1i(vTexture, 0)
//        GLES20.glUniformMatrix4fv(vMatrix, 1, false, mtx, 0)
//
////        通知GPU渲染
//        GLES20.glDrawArrays(GLES20.GL_TRIANGLE_STRIP, 0, 4)

        GLES20.glViewport(0, 0, mWidth, mHeight);
//        使用程序
        GLES20.glUseProgram(program);


        vPosition = GLES20.glGetAttribLocation(program, "vPosition")
        vCoord = GLES20.glGetAttribLocation(program, "vCoord")
        //        定位到 GPu 的片元程序的 变量vTexture
        vTexture = GLES20.glGetUniformLocation(program, "vTexture")
        //变换矩阵， 需要将原本的vCoord（01,11,00,10） 与矩阵相乘
        vMatrix = GLES20.glGetUniformLocation(program, "vMatrix")


        vertexBuffer?.position(0);
        GLES20.glVertexAttribPointer(vPosition,2,GL_FLOAT, false,0,vertexBuffer);
//        生效
        GLES20.glEnableVertexAttribArray(vPosition);


        textureBuffer?.position(0);
        GLES20.glVertexAttribPointer(vCoord, 2, GLES20.GL_FLOAT,
            false, 0, textureBuffer);
        //CPU传数据到GPU，默认情况下着色器无法读取到这个数据。 需要我们启用一下才可以读取
        GLES20.glEnableVertexAttribArray(vCoord);









        GLES20.glActiveTexture(GL_TEXTURE0);

//生成一个采样  纹理使用的是什么采样器 ，两种 1   普通采样  限定在GPU
//          GL_TEXTURE_2D  GPU内存1     GL_TEXTURE_EXTERNAL_OES 外接设备
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, textures);
        GLES20.glUniform1i(vTexture, 0);



        GLES20.glUniformMatrix4fv(vMatrix, 1, false, mtx, 0)

//        beforeDraw();
//真正开始渲染
        GLES20.glDrawArrays(GLES20.GL_TRIANGLE_STRIP,0,4);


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