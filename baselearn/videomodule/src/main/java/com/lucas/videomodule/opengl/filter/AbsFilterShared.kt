package com.lucas.videomodule.opengl.filter

import android.content.Context
import android.opengl.GLES20
import android.opengl.GLES20.GL_FLOAT
import android.opengl.GLES20.GL_TEXTURE0
import com.lucas.videomodule.tool.OpenGlUtils
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.nio.FloatBuffer


/**
 * @author lucas
 * @data 2024/6/20
 * @desc
 */

abstract class AbsFilterShared(
    private val context: Context,
    private val vertSharedResource: Int,
    private val fragSharedResource:Int
) {


    var program = 0
    private var vPosition = 0
    private var vCoord = 0

    protected var vTexture = 0
    protected var vMatrix = 0
    var vertexBuffer: FloatBuffer? = null
    var textureBuffer: FloatBuffer? = null

    var mWidth = 0
    var mHeight = 0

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
        val vertShared = OpenGlUtils.readRawTextFile(context, vertSharedResource)
        val fragShared = OpenGlUtils.readRawTextFile(context, fragSharedResource)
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

    open fun setSize(width: Int, height: Int) {
        mWidth = width
        mHeight = height
    }

   open fun onDraw(texture: Int):Int {
        //布局
        GLES20.glViewport(0, 0, mWidth, mHeight);
        // 使用程序
        GLES20.glUseProgram(program);
        //声明变量-顶点坐标
        vPosition = GLES20.glGetAttribLocation(program, "vPosition")
        //声明变量-纹理坐标
        vCoord = GLES20.glGetAttribLocation(program, "vCoord")
        //声明片元-变量vTexture
        vTexture = GLES20.glGetUniformLocation(program, "vTexture")
//------------------------------------------------------------------------------
        //顶点坐标--每次重头开始
        vertexBuffer?.position(0);
        //把数据传入对应的gpu变量
        GLES20.glVertexAttribPointer(vPosition,2,GL_FLOAT, false,0,vertexBuffer);
        //生效
        GLES20.glEnableVertexAttribArray(vPosition);
//------------------------------------------------------------------------------
        //纹理坐标--每次重头开始
        textureBuffer?.position(0);
        //把数据传入对应的gpu变量
        GLES20.glVertexAttribPointer(vCoord, 2, GLES20.GL_FLOAT,
            false, 0, textureBuffer);
        //生效CPU传数据到GPU，默认情况下着色器无法读取到这个数据。 需要我们启用一下才可以读取
        GLES20.glEnableVertexAttribArray(vCoord);
//------------------------------------------------------------------------------
        //激活图层
        GLES20.glActiveTexture(GL_TEXTURE0);

        //生成一个采样  纹理使用的是什么采样器 ，两种 1   普通采样  限定在GPU
        //GL_TEXTURE_2D  GPU内存1     GL_TEXTURE_EXTERNAL_OES 外接设备
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, texture);
        //把值传入
        GLES20.glUniform1i(vTexture, 0);

        onDrawBefore();
        //真正开始渲染
        GLES20.glDrawArrays(GLES20.GL_TRIANGLE_STRIP,0,4);
        return texture
    }

    abstract  fun onDrawBefore()


}