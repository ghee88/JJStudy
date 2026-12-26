package com.jjstudy.app.data.hanja

import android.content.Context
import com.jjstudy.app.domain.model.HanjaEntry
import com.jjstudy.app.domain.model.HanjaGrade
import org.json.JSONArray

object HanjaRepository {

    @Volatile
    private var cachedEntries: List<HanjaEntry>? = null

    fun loadAll(context: Context): List<HanjaEntry> {
        cachedEntries?.let { return it }
        synchronized(this) {
            cachedEntries?.let { return it }
            val jsonText = context.assets.open("hanja_data.json").bufferedReader().use { it.readText() }
            val parsed = parseJson(jsonText)
            cachedEntries = parsed
            return parsed
        }
    }

    fun parseJson(jsonText: String): List<HanjaEntry> {
        val arr = JSONArray(jsonText)
        val list = ArrayList<HanjaEntry>(arr.length())
        for (i in 0 until arr.length()) {
            val obj = arr.getJSONObject(i)
            val strokesArr = obj.getJSONArray("k")
            val strokes = ArrayList<List<Pair<Int, Int>>>(strokesArr.length())
            for (s in 0 until strokesArr.length()) {
                val ptsArr = strokesArr.getJSONArray(s)
                val pts = ArrayList<Pair<Int, Int>>(ptsArr.length())
                for (p in 0 until ptsArr.length()) {
                    val pt = ptsArr.getJSONArray(p)
                    pts.add(pt.getInt(0) to pt.getInt(1))
                }
                strokes.add(pts)
            }
            list.add(
                HanjaEntry(
                    character = obj.getString("c"),
                    meaning = obj.getString("m"),
                    sound = obj.getString("s"),
                    grade = HanjaGrade.fromCode(obj.getString("g")),
                    radical = obj.optString("r", ""),
                    strokes = strokes
                )
            )
        }
        return list
    }
}
