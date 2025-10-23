package model

import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table

@Entity
@Table(name = "users")
class User {
    @Id
    var id: Long? = null
    var username: String? = null
    var password: String? = null
}