package controllers

import javax.inject._
import play.api.mvc._
import play.api.libs.json._
import models.Perk
import services.PerkService
import scala.concurrent.{ExecutionContext, Future}

class PerkController @Inject()(cc: ControllerComponents,
                               perkService: PerkService)(implicit ec: ExecutionContext) extends AbstractController(cc) {


  // POST /api/perks
  def addPerk = Action.async(parse.json){request =>
    request.body.validate[Perk].fold(
      errors => Future.successful(BadRequest(Json.obj("error" -> JsError.toJson(errors)))),
      perk => {
        perkService.createPerk(perk).map {_ =>
          Ok(Json.obj("status" -> "Created", "ObjectID" -> perk.objectId))
        }
      }
    )
  }


}
