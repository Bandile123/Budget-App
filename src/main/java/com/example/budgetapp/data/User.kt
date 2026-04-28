@Entity
data class User(@PrimaryKey(autoGenerate = true) val id: Int = 0,
                val username: String,
                val email: String,
                val password: String)