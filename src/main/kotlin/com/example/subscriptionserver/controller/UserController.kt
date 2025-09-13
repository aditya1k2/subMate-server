package com.example.subscriptionserver.controller

import com.example.subscriptionserver.service.UserService
import jakarta.servlet.http.HttpSession
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/auth")
class UserController @Autowired constructor(
    private val userService: UserService
) {
    data class AuthRequest(val email: String, val password: String)

    @PostMapping("/register")
    fun register(@RequestBody request: AuthRequest): ResponseEntity<String> {
        return if (userService.register(request.email, request.password)) {
            ResponseEntity.ok("User registered successfully")
        } else {
            ResponseEntity.badRequest().body("User already exists")
        }
    }

    @PostMapping("/login")
    fun login(@RequestBody request: AuthRequest, session: HttpSession): ResponseEntity<String> {
        val isAuthenticated = userService.login(request.email, request.password)
        return if (isAuthenticated == true) {
            session.setAttribute("user", request.email)
            ResponseEntity.ok("Login successful")
        } else {
            ResponseEntity.status(401).body("Invalid credentials")
        }
    }

    @PostMapping("/logout")
    fun logout(session: HttpSession): ResponseEntity<String> {
        session.invalidate()
        return ResponseEntity.ok("Logged out successfully")
    }

    @GetMapping("/protected")
    fun protectedEndpoint(session: HttpSession): ResponseEntity<String> {
        val user = session.getAttribute("user")
        return if (user != null) {
            ResponseEntity.ok("Access granted to protected resource for user: $user")
        } else {
            ResponseEntity.status(401).body("Unauthorized: Please log in.")
        }
    }
}
