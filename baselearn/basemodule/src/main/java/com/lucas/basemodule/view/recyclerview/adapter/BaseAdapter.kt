package com.lucas.basemodule.view.recyclerview.adapter

import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView.Adapter
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.lucas.basemodule.R

/**
 * 适配器：
 * 1、内部class-VH实例：可以通过联动type构造不同的样式vh
 *
 * 2、基本方法：
 *      onCreateViewHolder:根据不同的type实例化不同的vh返回
 *      onBindView：拿到自己的ViewHolder进行view的初始化和点击事件处理
 *      getItemCount：告诉适配器有多少个size
 *      getItemViewType：根据不同的position区分type给onCreatevh区分创建
 */

/**
 * @author lucas
 * @data 2023/12/20
 * @desc
 */
class BaseAdapter(private val list: List<String>) : Adapter<ViewHolder>() {

    companion object{
        private const val TAG="RvAdapter"
    }


    class RvVH(item: View) : ViewHolder(item) {
        var tv: TextView? = null

        init {
            tv = item.findViewById<TextView>(R.id.view_recycler_item_tv)
        }
    }

    private var itemClickListener: RvItemOnClickListener? = null

    fun setItemOnClickListing(listener: RvItemOnClickListener) {
        itemClickListener = listener
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        Log.i(TAG,"onCreateViewHolder viewType:${viewType}")
        val view = LayoutInflater.from(parent.context).inflate(R.layout.layout_baserv_item, parent, false)
        return RvVH(view)
    }

    override fun getItemCount(): Int {
        Log.i(TAG,"getItemCount size:${list.size}")
        return list.size
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        Log.i(TAG,"onBindViewHolder position:${position}")
        (holder as? RvVH)?.let {
            it.tv?.text = list[position]
            it.tv?.setOnClickListener {
                itemClickListener?.onItemClick(position, list[position])
            }
        }?:let {
            Log.i(TAG,"onBindViewHolder vh is null")
        }
    }

    override fun getItemViewType(position: Int): Int {
        Log.i(TAG,"getItemViewType position :$position")
        return position
    }

    interface RvItemOnClickListener {
        fun onItemClick(position: Int, text: String) {
        }
    }
}