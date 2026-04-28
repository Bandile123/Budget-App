@Entity
data class Goal(@PrimaryKey(autoGenerate = true) val id: Int = 0,
                val minAmount: Double,
                val maxAmount: Double,
                val month: Int,
                val year: Int)