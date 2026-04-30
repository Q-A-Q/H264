package com.lucas.basemodule.view.recyclerview

import android.content.Context
import android.util.AttributeSet
import androidx.annotation.AttrRes
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.lucas.basemodule.view.recyclerview.adapter.BaseAdapter


/**
 * @author lucas
 * @data 2023/12/20
 * @desc
 */
class MyRecyclerView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    @AttrRes def: Int = -1
) : RecyclerView(context, attrs, def) {

    init {
        this.layoutManager = LinearLayoutManager(context, LinearLayoutManager.VERTICAL, false)
    }

    fun setOnItemClick(list: List<String>, action: (position: Int) -> Unit) {
        this.adapter = BaseAdapter(list).apply {
            setItemOnClickListing(object : BaseAdapter.RvItemOnClickListener {
                override fun onItemClick(position: Int, text: String) {
                    action.invoke(position)
                }
            })
        }
    }

}