package repositories

import models.User
import play.api.db.slick.{DatabaseConfigProvider, HasDatabaseConfigProvider}
import slick.jdbc.OracleProfile
import slick.jdbc.OracleProfile.api._
import slick.lifted.ProvenShape

import javax.inject.{Inject, Singleton}
//import scala.concurrent.{ExecutionContext, Future}
import scala.concurrent.Future
import java.time.LocalDateTime


class UserTable(tag: Tag) extends Table[User](tag, "USERS") {

  def id: Rep[Long] = column[Long]("ID", O.PrimaryKey, O.AutoInc)

  private def name: Rep[String] = column[String]("NAME")

  private def email: Rep[String] = column[String]("EMAIL")

  private def age: Rep[Int] = column[Int]("AGE")

  private def createdAt: Rep[LocalDateTime] = column[java.time.LocalDateTime]("CREATED_AT")

  private def updatedAt: Rep[LocalDateTime] = column[java.time.LocalDateTime]("UPDATED_AT")

  override def * : ProvenShape[User] = (id.?, name, email, age, createdAt, updatedAt) <> ((User.apply _).tupled, User.unapply)
}

@Singleton
class UserRepository @Inject()(
   protected val dbConfigProvider: DatabaseConfigProvider
) extends HasDatabaseConfigProvider[OracleProfile]{

  import profile.api._

  val users = TableQuery[UserTable]

  def getAll: Future[Seq[User]] = db.run(users.result)
  def getById(id: Long): Future[Option[User]] = db.run(users.filter(_.id === id).result.headOption)
  def create(user: User): Future[Long] = db.run((users returning users.map(_.id)) += user)
  def update(id: Long, user: User): Future[Int] = {
    val userToUpdate: User= user.copy(id = Some(id),updatedAt = LocalDateTime.now())
    db.run(users.filter(_.id === id).update(userToUpdate))
  }
  def delete(id: Long): Future[Int] = db.run(users.filter(_.id === id).delete)
}
