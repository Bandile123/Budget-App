@Entity
data class Category(@PrimaryKey(autoGenerate = true) val id: Int = 0,
                    val name: String)