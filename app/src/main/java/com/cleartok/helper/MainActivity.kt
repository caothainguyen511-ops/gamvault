package com.cleartok.helper

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.net.Uri
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.view.View
import android.widget.*

class MainActivity : Activity() {
    private val selected = linkedSetOf<Int>()
    private lateinit var count: TextView
    private lateinit var action: Button
    private val samples = listOf(
        "Ca Van Hung..." to "#_hung_22_ 🧸  #ddnxuhuong",
        "Video đề xuất" to "#fyp  #xuhuong",
        "Gaming clips" to "#gaming  #gameplay",
        "Khoảnh khắc vui" to "#daily  #viral",
        "Video đã lưu" to "#tiktok  #repost"
    )
    private fun dp(v: Int) = (v * resources.displayMetrics.density).toInt()
    private fun text(value: String, size: Float, color: Int, bold: Boolean = false): TextView =
        TextView(this).apply {
            text = value; textSize = size; setTextColor(color)
            if (bold) setTypeface(typeface, Typeface.BOLD)
        }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.BLACK
        window.navigationBarColor = Color.BLACK
        window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR.inv()
        val bg = Color.rgb(0,0,0); val fg = Color.rgb(245,242,238); val muted = Color.rgb(150,150,150)
        val root = LinearLayout(this).apply { orientation=LinearLayout.VERTICAL; setBackgroundColor(bg); setPadding(dp(22),dp(20),dp(22),dp(12)) }
        val header = LinearLayout(this).apply { gravity=Gravity.CENTER_VERTICAL }
        header.addView(text("ClearTok",30,fg,true), LinearLayout.LayoutParams(0,dp(58),1f))
        header.addView(text("⚙",26,fg).apply { gravity=Gravity.CENTER; setPadding(dp(12),0,dp(12),0) })
        root.addView(header)
        root.addView(text("100",104,fg,true).apply { gravity=Gravity.CENTER; setPadding(0,dp(12),0,0) })
        root.addView(text("BÀI ĐĂNG LẠI ĐANG HIỂN THỊ",14,muted).apply { gravity=Gravity.CENTER })
        root.addView(text("Tài khoản",22,fg,true).apply { setPadding(0,dp(38),0,dp(12)) })
        val account = TextView(this).apply {
            text = "  ●  TikTok\n       Mở ứng dụng TikTok để xem tài khoản"
            textSize=16f; setTextColor(fg); setPadding(dp(16),dp(18),dp(16),dp(18))
            setBackgroundColor(Color.rgb(25,25,25))
            setOnClickListener { openTikTok() }
        }
        root.addView(account, LinearLayout.LayoutParams(-1,dp(84)))
        root.addView(text("Bài đăng lại",22,fg,true).apply { setPadding(0,dp(30),0,dp(12)) })
        count = text("Đã chọn 0",15,muted,true)
        root.addView(count)
        val scroll = ScrollView(this)
        val list = LinearLayout(this).apply { orientation=LinearLayout.VERTICAL }
        samples.forEachIndexed { i, item ->
            val row = LinearLayout(this).apply {
                gravity=Gravity.CENTER_VERTICAL; setPadding(dp(14),dp(12),dp(14),dp(12))
                setBackgroundColor(Color.rgb(22,22,22))
            }
            val label = TextView(this).apply {
                text = "▣   ${item.first}\n      ${item.second}"
                textSize=15f; setTextColor(fg)
            }
            row.addView(label,LinearLayout.LayoutParams(0,dp(66),1f))
            val cb = CheckBox(this).apply {
                buttonTintList=android.content.res.ColorStateList.valueOf(Color.rgb(145,112,255))
                setOnCheckedChangeListener { _, checked -> if(checked) selected.add(i) else selected.remove(i); refresh() }
            }
            row.addView(cb)
            val lp=LinearLayout.LayoutParams(-1,dp(82)); lp.bottomMargin=dp(8); list.addView(row,lp)
        }
        scroll.addView(list)
        root.addView(scroll,LinearLayout.LayoutParams(-1,0,1f))
        root.addView(text("Lưu ý: đây là trợ lý thủ công. Danh sách mẫu không được lấy từ TikTok; app không tự xóa bài.",12,muted).apply { setPadding(0,dp(10),0,dp(8)) })
        action = Button(this).apply {
            text="Mở TikTok để gỡ thủ công"; isAllCaps=false
            setTextColor(Color.WHITE); setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.rgb(126,92,235)))
            setOnClickListener { openTikTok() }
        }
        root.addView(action,LinearLayout.LayoutParams(-1,dp(54)))
        setContentView(root)
        refresh()
    }
    private fun refresh() { count.text="Đã chọn ${selected.size} mục (mẫu minh họa)" }
    private fun openTikTok() {
        val launch = packageManager.getLaunchIntentForPackage("com.zhiliaoapp.musically")
            ?: Intent(Intent.ACTION_VIEW, Uri.parse("https://www.tiktok.com/"))
        try { startActivity(launch) } catch (_: Exception) { startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://www.tiktok.com/"))) }
    }
}
