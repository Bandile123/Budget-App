package com.example.budgetapp.data

@Dao
interface ExpenseDao {
    @Insert
    fun insert(expense: Expense)

    @Query("SELECT * FROM expenses WHERE date BETWEEN :start AND :end")
    fun getExpensesBetween(start: Date, end: Date): List<Expense>

    @Query("SELECT categoryId, SUM(amount) as total FROM expenses WHERE date BETWEEN :start AND :end GROUP BY categoryId")
    fun getTotalsByCategory(start: Date, end: Date): List<CategoryTotal>
}
data class CategoryTotal(
    val categoryId: Int,
    val total: Double
)
