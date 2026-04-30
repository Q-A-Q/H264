package com.lucas.videomodule.opengl.fbo

import android.content.Context
import android.opengl.GLES20
import com.lucas.videomodule.opengl.filter.AbsFilterShared
import com.lucas.videomodule.tool.OpenGlUtils


/**
 * @author lucas
 * @data 2024/6/20
 * @desc
 */
abstract class AbsFboFilter(context: Context,vSource:Int,fSource:Int) :AbsFilterShared(context,vSource,fSource){
    //fbo
    var mFrameBuffers: IntArray?=null

    //    纹理
    private var mFrameBufferTextures: IntArray?=null

    open fun destroyFrameBuffers() {
        //删除fbo的纹理
        if (mFrameBufferTextures != null) {
            GLES20.glDeleteTextures(1, mFrameBufferTextures, 0)
            mFrameBufferTextures = null
        }
        //删除fbo
        if (mFrameBuffers != null) {
            GLES20.glDeleteFramebuffers(1, mFrameBuffers, 0)
            mFrameBuffers = null
        }
    }

    override fun setSize(width: Int, height: Int) {
        super.setSize(width, height)
        if (mFrameBuffers != null) {
            destroyFrameBuffers()
        }
        //fbo的创建 (缓存)
        //1、创建fbo （离屏屏幕）
        mFrameBuffers = IntArray(1)
        // 1、创建几个fbo 2、保存fbo id的数据 3、从这个数组的第几个开始保存
        GLES20.glGenFramebuffers(mFrameBuffers?.size?:0, mFrameBuffers, 0)
        //2、创建属于fbo的纹理
        mFrameBufferTextures = IntArray(1) //用来记录纹理id
        //创建纹理
        OpenGlUtils.glGenTextures(mFrameBufferTextures!!)

        //让fbo与 纹理发生关系
        //创建一个 2d的图像
        // 目标 2d纹理+等级 + 格式 +宽、高+ 格式 + 数据类型(byte) + 像素数据
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, mFrameBufferTextures!![0])
        GLES20.glTexImage2D(
            GLES20.GL_TEXTURE_2D, 0, GLES20.GL_RGBA, mWidth, mHeight,
            0, GLES20.GL_RGBA, GLES20.GL_UNSIGNED_BYTE, null
        )
        // 让fbo与纹理绑定起来 ， 后续的操作就是在操作fbo与这个纹理上了
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, mFrameBuffers!![0])
        GLES20.glFramebufferTexture2D(
            GLES20.GL_FRAMEBUFFER, GLES20.GL_COLOR_ATTACHMENT0,
            GLES20.GL_TEXTURE_2D, mFrameBufferTextures!![0], 0
        )
        //解绑
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0)
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, 0)
    }

    override fun onDraw(texture: Int): Int {
        //告诉gl绘制到fbo的buffer中，最后数据会通过fbo的textures传出
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, mFrameBuffers!![0])
        super.onDraw(texture)
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, 0)
        return mFrameBufferTextures!![0]
    }

}