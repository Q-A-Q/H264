cmake_minimum_required(VERSION 3.10.2)
project("myffmpeg")
include_directories(include)

set(CMAKE_CXX_FLAGS "${CMAKE_CXX_FLAGS} -L${CMAKE_SOURCE_DIR}/libs/${ANDROID_ABI}")
message(---->CMAKE_CXX_FLAGS "${CMAKE_CXX_FLAGS} -L${CMAKE_SOURCE_DIR}/libs/${ANDROID_ABI}")
message(---->CMAKE_LIBRARY_OUTPUT_DIRECTORY ${CMAKE_SOURCE_DIR})

#设置生成的so动态库最后输出的路径
#set(CMAKE_LIBRARY_OUTPUT_DIRECTORY ${CMAKE_SOURCE_DIR}/libs)

add_library( # Sets the name of the library.
        myffmpeg
        SHARED
        native-lib.cpp
        MNQueue.cpp)

#find_library(
#        android-lib
#        android)



#---------------------
set(JNI_LIBS_DIR ${CMAKE_SOURCE_DIR}/libs/${ANDROID_ABI})

add_library( avutil

        SHARED

        IMPORTED )

set_target_properties(avutil

        PROPERTIES IMPORTED_LOCATION

        ${JNI_LIBS_DIR}/libavutil.so )


add_library(avresample

        SHARED

        IMPORTED )

set_target_properties(avresample

        PROPERTIES IMPORTED_LOCATION

        ${JNI_LIBS_DIR}/libavresample.so )


add_library(swresample

        SHARED

        IMPORTED )

set_target_properties(swresample

        PROPERTIES IMPORTED_LOCATION

        ${JNI_LIBS_DIR}/libswresample.so )


add_library(swscale

        SHARED

        IMPORTED )

set_target_properties(swscale

        PROPERTIES IMPORTED_LOCATION

        ${JNI_LIBS_DIR}/libswscale.so )


add_library(avcodec

        SHARED

        IMPORTED )

set_target_properties(avcodec

        PROPERTIES IMPORTED_LOCATION

        ${JNI_LIBS_DIR}/libavcodec.so )


add_library(avformat

        SHARED

        IMPORTED )

set_target_properties(avformat

        PROPERTIES IMPORTED_LOCATION

        ${JNI_LIBS_DIR}/libavformat.so )


add_library(avfilter

        SHARED

        IMPORTED )

set_target_properties(avfilter

        PROPERTIES IMPORTED_LOCATION

        ${JNI_LIBS_DIR}/libavfilter.so )


add_library(avdevice

        SHARED

        IMPORTED )


set_target_properties(avdevice

        PROPERTIES IMPORTED_LOCATION

        ${JNI_LIBS_DIR}/libavdevice.so )
#---------------------



find_library( # Sets the name of the path variable.
        log-lib
        log)

target_link_libraries( # Specifies the target library.
        myffmpeg
        avutil
        avcodec
        avfilter
        avformat
        swresample
        swscale
        ${log-lib}
        android)