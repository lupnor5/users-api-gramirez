package filters

import javax.inject.Inject
import play.api.http.HttpFilters
import play.api.mvc.EssentialFilter

class Filters @Inject() (
                          corsFilter: CORSFilter
                        ) extends HttpFilters {
  def filters: Seq[EssentialFilter] = Seq(corsFilter)
}