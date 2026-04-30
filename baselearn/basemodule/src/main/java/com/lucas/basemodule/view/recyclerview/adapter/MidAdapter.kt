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
class MidAdapter(val list: List<String>) : Adapter<ViewHolder>() {

    companion object {
        private const val TAG = "MidAdapter"
    }

    class HfVH(item: View) : ViewHolder(item)

    class RvVH(item: View) : ViewHolder(item) {
        var tv: TextView? = null

        init {
            tv = item.findViewById<TextView>(R.id.view_recycler_mid_item_tv)
        }
    }

    private var itemClickListener: RvItemOnClickListener? = null

    fun setItemOnClickListing(listener: RvItemOnClickListener) {
        itemClickListener = listener
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        Log.i(TAG, "onCreateViewHolder viewType:${viewType}")

        return when (viewType) {
            0 -> {
                HfVH(
                    LayoutInflater.from(parent.context)
                        .inflate(R.layout.layout_heardrv_item, parent, false)
                )
            }

            2 -> {
                HfVH(
                    LayoutInflater.from(parent.context)
                        .inflate(R.layout.layout_footrv_item, parent, false)
                )
            }

            else -> {
                RvVH(
                    LayoutInflater.from(parent.context)
                        .inflate(R.layout.layout_midrv_item, parent, false)
                )
            }
        }

    }

    override fun getItemCount(): Int {
        Log.i(TAG, "getItemCount size:${list.size}")
        return list.size + 2
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        Log.i(TAG, "onBindViewHolder position:${position}")
        when (position) {
            0 -> {
                Log.i(TAG, "onBindViewHolder header")
            }

            (itemCount - 1) -> {
                Log.i(TAG, "onBindViewHolder foot")
            }

            else -> {
                (holder as? RvVH)?.let {
                    it.tv?.text = list[position - 1]
                    it.tv?.setOnClickListener {
                        Log.i(TAG, "setOnClickListener position:$position")
                        itemClickListener?.onItemClick(position - 1, list[position - 1])
                    }
                } ?: let {
                    Log.i(TAG, "onBindViewHolder vh is null")
                }
            }
        }
    }

    override fun getItemViewType(position: Int): Int {
        Log.i(TAG, "getItemViewType position :$position")
        return when (position) {
            0 -> {
                0
            }

            (itemCount - 1) -> {
                2
            }

            else -> {
                1
            }
        }
    }

    interface RvItemOnClickListener {
        fun onItemClick(position: Int, text: String) {
        }
    }
}