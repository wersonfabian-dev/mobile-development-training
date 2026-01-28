package com.example.repository

data class User(val name: String, val email: String)

interface UserRepository {
    fun findUserOrNull(name: String): User?
    fun addUsers(users: List<User>)
    fun getUsers(): List<User> // 2. Created getUsers() at the Repository
}

class UserRepositoryImpl : UserRepository {
    // 4. Mock/dummy data initialized here
    private val _users = arrayListOf(
        User("Werson Fabian", "wfabian@77global.biz"),
        User("Jane Smith", "jsmith18@icloud.com"),
        User("John Doe", "johndoe04@gmail.com")
    )

    override fun findUserOrNull(name: String): User? = _users.firstOrNull { it.name == name }

    override fun addUsers(users: List<User>) {
        _users.addAll(users)
    }

    override fun getUsers(): List<User> = _users.toList()
}