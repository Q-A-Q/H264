package com.lucas.baselearn.java.reflect

import android.os.Bundle
import android.util.Log
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.lucas.baselearn.R
import com.lucas.baselearn.java.annotation.MAnnotation
import com.lucas.basemodule.tool.FileHelp
import java.lang.StringBuilder
import kotlin.reflect.full.functions
import kotlin.reflect.full.memberProperties


/**
 * ******反射*******
 * 定义：在"运行状态中"，对任意一个类都能知道它的属性和方法；对任何对象都能调用他的任意方法和属性；
 * 原理：所有类都是java.lang.class的额子类，都能通过class类得到具体的类对象
 * 用法步骤：1.获取类对象，2.拿到实例，3.设置access权限 4.获取修改属性 5.获取使用方法
 * 注意：所有方法的使用，值的获取都要设置权限后，不然会crash
 * 注意2：方法的获取，记得参数一定要写上
 * 注意3：属性的获取，一定要用获取私有的方法
 *
 * --获取类的对象--
 * ①类名.Class,②对象.getClass(),③Class.forName("xxx")，④子类.class.getSuperClass() ⑤包装类.class
 *
 * --根据类得到类名--
 * ①getName() 全限定名，②getSimpleName()类名，③getPackage（）包名
 *
 * --Field-类的属性--
 * ①getField("")获取公共属性 ②getName()属性名字 ③getModifiers()获取修饰符号 ④getType()数据类型 ⑤field.set(object,"new value")属性赋值
 * ⑥get()获取属性 ⑦getDeclareField("")获取属性 ⑧setAccessible(true)设置属性能访问 ⑨getDeclaredMethod()获取所有属性
 *
 * --Method-类的方法--
 * ①getMethod(xxx)获取公共方法名字 ②getDeclaredMethod(xx)获取私有方法 ③invoke(对象，方法)执行方法
 * ④getParameterTypes()获得参数列表 ⑤getReturnType()获得返回值数据类型
 *
 * --constructor-构造方法
 * 获得带参数的对象实例
 * ①getConstructor 获得构造方法
 *
 * --annotation-注解的获取
 * ①getAnnotations()
 */

/**
 * @author lucas
 * @data 2024/1/11
 * @desc
 */
class ReflectActivity : AppCompatActivity() {
    companion object {
        private const val TAG = "ReflectActivity"
    }

    private val text = StringBuilder()
    private val showTv by lazy { findViewById<TextView>(R.id.java_reflect_content_tv) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_layout_java_reflect)
        text.append(
            "  * ******反射*******\n" +
                    " * 定义：在\"运行状态中\"，对任意一个类都能知道它的属性和方法；对任何对象都能调用他的任意方法和属性；\n" +
                    " * 原理：所有类都是java.lang.class的额子类，都能通过class类得到具体的类对象\n" +
                    " * 用法步骤：1.获取类对象，2.拿到实例，3.设置access权限 4.获取修改属性 5.获取使用方法\n" +
                    " * 注意：所有方法的使用，值的获取都要设置权限后，不然会crash\n" +
                    " * 注意2：方法的获取，记得参数一定要写上"
        )
        getClassName()
        getClassObjectInstance()
        getReflectField()
        getReflectMethod()
        getReflectConstructor()
        getReflectAnnotation()
        showTv.text = FileHelp.getDescribe(this,"java/reflect/describe.txt")
    }

    /**
     *  --根据类得到类名--
     * ①getName() 全限定名，②getSimpleName()类名，③getPackage（）包名
     */
    private fun getClassName() {
        val simpleName = ReflectObjectInstance::class.simpleName
        val qualifiedName = ReflectObjectInstance::class.qualifiedName
        val content =
            "--根据类得到类名--\nReflectObjectInstance::class\nsimpleName:$simpleName\nqualifiedName:$qualifiedName\n\n"
        Log.i(TAG, content)
    }

    /**
     * --获取类的对象--
     * ①类名.Class,②对象.getClass(),③Class.forName("xxx")，④子类.class.getSuperClass() ⑤包装类.class
     *
     */
    private fun getClassObjectInstance() {
        //①类名.Class
        val class1 = ReflectObjectInstance::class
        class1.constructors
        class1.functions
        class1.memberProperties
        //②对象.getClass()
        val class2 = ReflectObjectInstance().javaClass
        //③Class.forName("xxx")
        val class3 = Class.forName(ReflectObjectInstance::class.qualifiedName)

        val content =
            "--获取类的对象--\nReflectObjectInstance::class:${class1.hashCode()}\nReflectObjectInstance().javaClass:${class2.hashCode()}\nClass.forName${class3.hashCode()}\n\n"
        text.append(content)
        Log.i(TAG, content)
    }

    /**
     * --Field类的属性--
     * ①getField("")获取指定公共属性 ②getName()获取属性名字 ③getModifiers()获取修饰符号 ④getType()数据类型 ⑤set()属性赋值
     * ⑥get()获取属性 ⑦getDeclareField("")获取属性 ⑧setAccessible(true)设置属性能访问 ⑨getDeclaredMethod()获取所有属性
     * ⑩getFields获取所有属性
     */

    private fun getReflectField() {
        val classInstance = Class.forName(ReflectObjectInstance::class.qualifiedName)
        //getFields获取所有属性
        val getFields = classInstance.declaredFields

        val getField = classInstance.getDeclaredField("mName")

        val fieldName = getField.name
        val fieldModifiers = getField.modifiers
        val fieldType = getField.type
        val objectInstance = classInstance.newInstance()
        getField.isAccessible = true
        Log.i(TAG, "get：${getField.get(objectInstance)}")
        getField.set(objectInstance, "ouyang")
        getField.get(objectInstance)
        val content = "--Field类的属性--\n\n " +
                "getField:${getFields.toList()}\n\ngetFieldName:$fieldName,\nfieldModifiers:$fieldModifiers,\nfieldType:$fieldType\nget==value:${
                    getField.get(
                        objectInstance
                    )
                }\n\n"
        text.append(content)
        Log.i(TAG, content)
    }

    /**
     * --Method-类的方法--
     * ①getMethod(xxx)获取公共方法名字 ②getDeclaredMethod(xx,参数)获取私有方法 ③invoke(对象，方法)执行方法
     * ④getParameterTypes()获得参数列表 ⑤getReturnType()获得返回值数据类型
     */
    private fun getReflectMethod() {
        val classInstance = Class.forName(ReflectObjectInstance::class.qualifiedName)
        val objectInstance = classInstance.newInstance()
        //①getMethod(xxx)
        val publicMethod = classInstance.getMethod("getFavorite")
        publicMethod.name
        publicMethod.typeParameters
        publicMethod.returnType

        //②getDeclaredMethod(xx,参数)获取私有方法
        val privateMethod = classInstance.getDeclaredMethod("setAge", Int::class.java)
        privateMethod.isAccessible = true
        privateMethod.name
        privateMethod.typeParameters
        privateMethod.returnType

        //③invoke(对象，方法)执行方法
        val favoriteReturnValue = publicMethod.invoke(objectInstance)
        val ageReturnValue = privateMethod.invoke(objectInstance, 16)

        val content = "--Method-类的方法--\n" +
                "publicMethod:${publicMethod.name}\ntypeParameters:${publicMethod.typeParameters.toList()}\nreturnType:${publicMethod.returnType}\n"

        val content2 =
            "privateMethod:${privateMethod.name}\ntypeParameters:${privateMethod.typeParameters.toList()}\nreturnType:${privateMethod.returnType}\nfavoriteReturnValue:$favoriteReturnValue\nageReturnValue$ageReturnValue\n\n"
        text.append(content)
        text.append(content2)
        Log.i(TAG, content)
    }

    /**
     * --constructor-构造方法
     * ①getConstructor 获得构造方法
     */
    fun getReflectConstructor() {
        //拿到类对象
        val classObjectInstance =
            Class.forName(ReflectObjectConstructorInstance::class.qualifiedName)
        val constructor = classObjectInstance.getDeclaredConstructor(String::class.java, Int::class.java)
        constructor.isAccessible = true
        //拿到类实例
        val objectInstance = constructor.newInstance("lucas", 18)

        //拿到类方法
        val privateMethod = classObjectInstance.getDeclaredMethod("getHappy", String::class.java)
        //设置权限
        privateMethod.isAccessible = true
        val methodValue = privateMethod.invoke(objectInstance, "every day")

        val content =
            "     * --constructor-构造方法\n" +
                    "     * ①getConstructor 获得构造方法\n" +
                    "methodValue:$methodValue\n\n"
        text.append(content)
        Log.i(TAG, content)
    }


    /**
     * --annotation-注解的获取
     * ①getAnnotations()
     */
    private fun getReflectAnnotation() {
        //对象
        val classObjectInstance =
            Class.forName(ReflectObjectAnnotationInstance::class.qualifiedName)
        val annotationClassInstance =
            classObjectInstance.getAnnotation(MAnnotation::class.java)?.name
        //实例
        val objectInstance = classObjectInstance.newInstance()
        //方法
        val privateMethod = classObjectInstance.getDeclaredMethod("showAnnotation")
        privateMethod.isAccessible = true
        val annotationMethodInstance = privateMethod.getAnnotation(MAnnotation::class.java)?.name

        //属性
        val getField = classObjectInstance.getDeclaredField("mName")
        getField.isAccessible = true
//        val annotationFieldInstance = getField.getAnnotation(MAnnotation::class.java)?.name
        val annotationFieldInstance = getField.annotations.toList()

        val content =
            "--annotation-注解的获取\n" +
                    "①getAnnotations()\n" +
                    "annotationClassInstance:$annotationClassInstance\n" +
                    "annotationMethodInstance:$annotationMethodInstance\n" +
                    "annotationFieldInstance-name:${getField.name}\n" +
                    "annotationFieldInstance-value:${getField.get(objectInstance)}\n" +
                    "annotationFieldInstance:${annotationFieldInstance}\n"

        text.append(content)
        Log.i(TAG, content)

        val class1 = ReflectObjectAnnotationInstance::class.java
        class1.getDeclaredField("mName").apply {
            isAccessible = true
            val a = annotations.toList()
            val b = isAccessible
        }
    }
}