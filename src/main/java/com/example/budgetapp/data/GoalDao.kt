@Dao
interface GoalDao {
    @Insert
    fun insert(goal: Goal)

    @Query("SELECT * FROM goals WHERE month = :month AND year = :year LIMIT 1")
    fun getGoal(month: Int, year: Int): Goal?
}
