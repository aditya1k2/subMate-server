package com.example.subscriptionserver.service

import com.example.subscriptionserver.model.User
import com.example.subscriptionserver.repository.UserRepository
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder
import org.springframework.stereotype.Service

@Service
class UserService @Autowired constructor(
    private val userRepository: UserRepository
) {
    private val passwordEncoder = BCryptPasswordEncoder()

    fun register(email: String, password: String): Boolean {
        if (userRepository.findByEmail(email) != null) return false
        val hashedPassword = passwordEncoder.encode(password)
        userRepository.save(User(email = email, password = hashedPassword))
        return true
    }

    fun login(email: String, password: String): Boolean? {
        val user = userRepository.findByEmail(email) ?: return null
        return passwordEncoder.matches(password, user.password)
    }
}
