import remider2._

object Main {

    def main (args : Array[String]) : Unit = {
        val lista = reminders {
        remind me "studiare" in 2.hours
        remind me "cena" in 5.hours
        remind me "film" in 3.hours
        }
        lista.foreach(println(_))
    }
}