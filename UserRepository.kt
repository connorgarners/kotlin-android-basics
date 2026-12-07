class UserRepository {
    private val users = mutableListOf<User>()
    fun add(user: User) { users.add(user) }
    fun getAll(): List<User> = users
}
