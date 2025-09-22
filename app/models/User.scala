package models

import play.api.libs.json.{Json, OFormat}

import java.time.LocalDateTime

case class User (
           id: Option[Long] = None,
           name: String,
           email: String,
           age: Int,
           createdAt: LocalDateTime = LocalDateTime.now(),
           updatedAt: LocalDateTime = LocalDateTime.now()
)

object User {
  implicit val userFormat: OFormat[User] = Json.format[User]
}
