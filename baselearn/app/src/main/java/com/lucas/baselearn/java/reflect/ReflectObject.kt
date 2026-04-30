package com.lucas.baselearn.java.reflect

import com.lucas.baselearn.java.annotation.MAnnotation


/**
 * @author lucas
 * @data 2024/1/11
 * @desc
 */

class ReflectObjectInstance {
    @MAnnotation("属性")
    var mName = "lucas"
    var mAge = 18
    private val favorite = 18

    fun getFavorite(): Int {
        return favorite
    }

    private fun setAge(age: Int): Int {
        this.mAge = age
        return mAge
    }
}

class ReflectObjectConstructorInstance(val name: String, val age: Int) {

    private fun getHappy(time: String): String {
        return "$name  happy $age  $time"
    }
}
@MAnnotation("类")
class ReflectObjectAnnotationInstance(){

    @MAnnotation("属性")
    val mName="lucas"

    @MAnnotation("方法")
    private fun showAnnotation(){
    }
}