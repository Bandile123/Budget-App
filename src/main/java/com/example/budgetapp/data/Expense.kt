@Entity
data class Expense(@PrimaryKey(autoGenerate = true) val id: Int = 0,
                   val amount: Double,
                   val date: Date,
                   val startTime: String,
                   val endTime: String,
                   val description: String,
                   val categoryId: Int,
                   val photoUri: String?)