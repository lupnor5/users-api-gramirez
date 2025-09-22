package filters

import javax.inject.Inject
import play.api.mvc._
import play.api.libs.streams.Accumulator
import scala.concurrent.{ExecutionContext, Future}

class CORSFilter @Inject()(
                            implicit val ec: ExecutionContext
                          ) extends EssentialFilter {

  def apply(next: EssentialAction): EssentialAction = EssentialAction { req =>
    if (req.method == "OPTIONS") {
      Accumulator.done(
        Future.successful(
          Results.Ok
            .withHeaders(
              "Access-Control-Allow-Origin" -> "*",
              "Access-Control-Allow-Methods" -> "GET, POST, PUT, DELETE, OPTIONS",
              "Access-Control-Allow-Headers" -> "Origin, Content-Type, Accept, Authorization",
              "Access-Control-Max-Age" -> "86400"
            )
        )
      )
    } else {
      next(req).map { result =>
        result.withHeaders(
          "Access-Control-Allow-Origin" -> "*",
          "Access-Control-Allow-Methods" -> "GET, POST, PUT, DELETE, OPTIONS",
          "Access-Control-Allow-Headers" -> "Origin, Content-Type, Accept, Authorization"
        )
      }
    }
  }
}