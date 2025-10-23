package sql_injection

import model.User
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import org.springframework.stereotype.Repository

@Repository
interface UserRepositorySafe: JpaRepository<User, Long> {
    fun findByUsername(username: String): User?

    @Query("SELECT u FROM User u WHERE u.username = :username")
    fun findByUsernameJPQL(@Param("username") username: String): User?

    @Query(value = "SELECT * FROM users WHERE username = :username", nativeQuery = true)
    fun findByUsernameNative(@Param("username") username: String): User?
}