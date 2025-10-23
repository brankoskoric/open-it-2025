package sql_injection

import jakarta.persistence.EntityManager
import model.User
import org.springframework.stereotype.Service

@Service
class UserService(private val em: EntityManager, private val userRepositorySafe: UserRepositorySafe) {

    fun safe(username: String): User? {
        return userRepositorySafe.findByUsername(username)
    }

    // SAFE: native + setParameter (use mapping)
    fun safeNative(username: String): User? {
        val sql = "SELECT * FROM users WHERE username = :username"
        val q = em.createNativeQuery(sql, User::class.java)
        q.setParameter("username", username)
        val res = q.resultList
        return if (res.isEmpty()) null else res[0] as User
    }

    // NOT SAFE: manual concat
    fun notSafe(username: String): Any {
        val sql = "SELECT * FROM users WHERE username = '" + username + "'"

        val q = em.createNativeQuery(sql)
        return q.resultList
    }
}