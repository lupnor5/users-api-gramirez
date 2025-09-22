package controllers

import models.User
import play.api.mvc.{AbstractController, Action, AnyContent, ControllerComponents}
import play.api.libs.json._
import repositories.UserRepository

import javax.inject.{Inject, Singleton}
import scala.concurrent.{ExecutionContext, Future}


@Singleton
class UserController @Inject() (
                               cc: ControllerComponents,
                               userRepository: UserRepository
)(implicit ec: ExecutionContext) extends AbstractController(cc){

  def getAll: Action[AnyContent] = Action.async{ implicit request =>
    userRepository.getAll.map(users => Ok(Json.toJson(users)))
  }

  def getById(id: Long): Action[AnyContent] = Action.async{ implicit request =>
    userRepository.getById(id).map{
      case Some(user) => Ok(Json.toJson(user))
      case None => NotFound(Json.obj("error" -> s"User with id $id not found"))
    }
  }

  def create: Action[JsValue] = Action.async(parse.json) { implicit request =>
    request.body.validate[User].fold (
      errors => {
        Future.successful(BadRequest(Json.obj("status" -> "Error", "message" -> JsError.toJson(errors))))
      },
      user => {
        userRepository.create(user).map(id => Created(Json.obj("id" -> id)))
      }
    )
  }

  def update(id: Long): Action[JsValue] = Action.async(parse.json) { implicit request =>
    request.body.validate[User].fold (
      errors => {
        Future.successful(BadRequest(Json.obj("status" -> "Error", "message" -> JsError.toJson(errors))))
      },
      user => {
        userRepository.update(id, user).map {
          case 1 => Ok(Json.obj("status" -> "OK", "message" -> "User updated successfully"))
          case _ => NotFound(Json.obj("status" -> "Error", "error" -> s"User with id $id not found"))
        }
      }
    )
  }

  def delete(id: Long): Action[AnyContent] = Action.async {
    userRepository.delete(id).map {
      case 1 => Ok(Json.obj("status" -> "OK", "message" -> "User deleted successfully"))
      case _ => NotFound(Json.obj("status" -> "Error", "error" -> s"User with id $id not found"))
    }
  }

}
