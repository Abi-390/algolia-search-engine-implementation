package services

import javax.inject._
import io.getquill._
import models.Perk
import com.algolia.api.SearchClient
import com.algolia.model.search.SaveObjectResponse
import play.api.Configuration
import scala.concurrent.{ExecutionContext, Future}
import java.util.Map


@Singleton
class PerkService @Inject()(config: Configuration)(implicit ex:ExecutionContext) {

  val ctx = new MysqlJdbcContext(SnakeCase, "ctx")
  import ctx._

  private val appId = config.get[String]("algolia.appId")
  private val apiKey = config.get[String]("algolia.apikey")
  private val indexName = config.get[String]("algolia.indexName")

  private val algoliaClient = new SearchClient(appId,apiKey)

  private def perksQuery = quote(querySchema[Perk]("perks",_.objectId -> "id"))

  def createPerk(perk:Perk):Future[Unit] = Future{
    ctx.run(perksQuery.insertValue(lift(perk)))

    // Convert to java map for algolia sdk
    val documentMap = Map.of(
      "objectID",perk.objectId,
      "title",perk.title,
      "merchantName", perk.merchantName,
      "discountPercentage", java.lang.Integer.valueOf(perk.discountPercentage)
    )

    // Sync to algolia
    val response: SaveObjectResponse = algoliaClient.saveObject(indexName, documentMap)
    algoliaClient.waitForTask(indexName, response.getTaskID())
  }
   def getAllFromDb():Future[List[Perk]] = Future{
     ctx.run(perksQuery)
   }






}
