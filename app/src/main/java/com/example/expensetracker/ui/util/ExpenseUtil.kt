// ExpenseUtils.kt
package com.example.expensetracker.ui.util

object ExpenseUtils {
    private val expensesTypeList = listOf("Food", "Fun", "Bills", "Rent", "Other")

    fun getExpensesTypeName(typeId: Int): String {
        return if (typeId in expensesTypeList.indices) {
            expensesTypeList[typeId]
        } else {
            "Unknown"
        }
    }
}
