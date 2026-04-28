@Dao
interface CategoryDao {
    @Insert
    fun insert(category: Category)

    @Query("SELECT * FROM categories")
    fun getAllCategories(): List<Category>
}

