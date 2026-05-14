package com.example.xiaoliuren.data

import com.example.xiaoliuren.model.FocusArea
import com.example.xiaoliuren.model.Palace

object PalaceRepository {
    val palaces = listOf(
        Palace(
            name = "大安",
            tone = "稳",
            poem = "身不动时，五行属木。青龙临位，凡事平安。",
            summary = "局面稳定，不必急着推动。先把边界和节奏定住，事情会更容易落地。",
            advice = mapOf(
                FocusArea.Overview to "局面稳定，不必急着推动。先把边界和节奏定住，事情会更容易落地。",
                FocusArea.Love to "关系里先求安心，不必用试探换确定感。",
                FocusArea.Career to "维持现有节奏，把流程、合同、排期确认清楚。",
                FocusArea.Study to "适合稳扎稳打，今天的重点是复习和补漏。",
                FocusArea.Wellness to "作息和饮食会比猛然改变更有用。",
            ),
        ),
        Palace(
            name = "留连",
            tone = "缓",
            poem = "人未归时，五行属水。玄武临位，凡事迟缓。",
            summary = "事情还在缠绕期，信息慢、反馈慢。适合复盘和等待，不适合硬冲。",
            advice = mapOf(
                FocusArea.Overview to "事情还在缠绕期，信息慢、反馈慢。适合复盘和等待，不适合硬冲。",
                FocusArea.Love to "对方或你都还没想清楚，给一点空间，别逼问答案。",
                FocusArea.Career to "项目卡在沟通或审批，催之前先补齐材料。",
                FocusArea.Study to "理解慢一点不是坏事，换一种材料再读。",
                FocusArea.Wellness to "留意拖延的小毛病，别把不舒服一直往后放。",
            ),
        ),
        Palace(
            name = "速喜",
            tone = "快",
            poem = "人便至时，五行属火。朱雀临位，喜事将近。",
            summary = "有快速回音或转机，适合主动发起、确认消息，也适合把心意说清楚。",
            advice = mapOf(
                FocusArea.Overview to "有快速回音或转机，适合主动发起、确认消息，也适合把心意说清楚。",
                FocusArea.Love to "适合约见、表态、破冰，回应会比预期来得快。",
                FocusArea.Career to "抓住窗口期，今天适合发消息、投递、争取机会。",
                FocusArea.Study to "灵感和效率都在，先攻最想逃避的那一块。",
                FocusArea.Wellness to "适合开始轻运动，但别因为兴奋过量。",
            ),
        ),
        Palace(
            name = "赤口",
            tone = "冲",
            poem = "官事凶时，五行属金。白虎临位，口舌宜防。",
            summary = "容易有误会、争执或判断偏激。少说重话，先核实，再行动。",
            advice = mapOf(
                FocusArea.Overview to "容易有误会、争执或判断偏激。少说重话，先核实，再行动。",
                FocusArea.Love to "别在情绪最高点做结论，尤其别翻旧账。",
                FocusArea.Career to "会议、协作和谈判要留痕，措辞越清楚越好。",
                FocusArea.Study to "容易烦躁分心，先做短题和可验证的任务。",
                FocusArea.Wellness to "注意上火、磕碰和压力型不适。",
            ),
        ),
        Palace(
            name = "小吉",
            tone = "顺",
            poem = "人来喜时，五行属水。六合临位，小事可成。",
            summary = "小范围顺利，有人帮忙，适合做轻量推进，别一口气押太大。",
            advice = mapOf(
                FocusArea.Overview to "小范围顺利，有人帮忙，适合做轻量推进，别一口气押太大。",
                FocusArea.Love to "小小的善意会有回声，适合温柔推进。",
                FocusArea.Career to "有人愿意帮你，但目标要具体，别让对方猜。",
                FocusArea.Study to "适合请教、组队、做阶段性总结。",
                FocusArea.Wellness to "状态会慢慢回升，做一点能坚持的小调整。",
            ),
        ),
        Palace(
            name = "空亡",
            tone = "虚",
            poem = "音信稀时，五行属土。勾陈临位，事多落空。",
            summary = "这件事目前像雾里看花，承诺和期待都要打折。先收信息，别急着下注。",
            advice = mapOf(
                FocusArea.Overview to "这件事目前像雾里看花，承诺和期待都要打折。先收信息，别急着下注。",
                FocusArea.Love to "先别把沉默解读成答案，事实还不够。",
                FocusArea.Career to "谨慎对待口头承诺，重要事项等落到文字。",
                FocusArea.Study to "方向感暂时弱，先整理资料和问题清单。",
                FocusArea.Wellness to "不确定的症状别靠猜，必要时找专业意见。",
            ),
        ),
    )

    fun byName(name: String): Palace = palaces.first { it.name == name }
}
