package com.smart.errorbook.utils

import com.smart.errorbook.domain.model.Question

object ExportUtils {

    fun exportToMarkdown(questions: List<Question>): String {
        val sb = StringBuilder()
        sb.append("# 错题本导出\n\n")
        sb.append("导出时间: ${java.time.LocalDateTime.now()}\n\n")
        sb.append("共 ${questions.size} 道题目\n\n")

        questions.forEachIndexed { index, question ->
            sb.append("## ${index + 1}. 题目\n\n")
            sb.append("${question.content}\n\n")
            sb.append("**正确答案:** ${question.correctAnswer}\n\n")
            sb.append("**我的答案:** ${question.userAnswer}\n\n")
            sb.append("**解析:** ${question.analysis}\n\n")
            sb.append("---\n\n")
        }

        return sb.toString()
    }

    fun exportToHTML(questions: List<Question>): String {
        val sb = StringBuilder()
        sb.append("""<!DOCTYPE html><html lang="zh-CN"><head><meta charset="UTF-8"><title>错题本导出</title><style>
            body { font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, sans-serif; max-width: 800px; margin: 0 auto; padding: 20px; }
            .question { margin-bottom: 30px; padding: 20px; border: 1px solid #eee; border-radius: 8px; }
            .title { color: #333; border-bottom: 2px solid #007bff; padding-bottom: 10px; }
            .content { margin: 15px 0; line-height: 1.6; }
            .answer { font-weight: bold; margin: 10px 0; }
            .correct { color: #28a745; }
            .wrong { color: #dc3545; }
            .analysis { background: #f8f9fa; padding: 15px; border-radius: 4px; margin-top: 15px; }
        </style></head><body>""")

        sb.append("<h1>错题本导出</h1>")
        sb.append("<p>导出时间: ${java.time.LocalDateTime.now()}</p>")
        sb.append("<p>共 ${questions.size} 道题目</p>")

        questions.forEachIndexed { index, question ->
            sb.append("""<div class="question">
                <h2 class="title">${index + 1}. 题目</h2>
                <div class="content">${question.content}</div>
                <div class="answer correct">正确答案: ${question.correctAnswer}</div>
                <div class="answer wrong">我的答案: ${question.userAnswer}</div>
                <div class="analysis"><strong>解析:</strong> ${question.analysis}</div>
            </div>""")
        }

        sb.append("</body></html>")
        return sb.toString()
    }
}