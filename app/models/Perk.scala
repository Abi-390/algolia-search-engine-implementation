package models

import play.api.libs.json._

case class Perk(
               objectId: String, // Algolia need this field to uniquely identify records
               title: String,
               merchantName: String,
               discountPercentage: Int,
               category: String
               )

object Perk {
  implicit val format:OFormat[Perk] = Json.format[Perk]    // parsing
}
