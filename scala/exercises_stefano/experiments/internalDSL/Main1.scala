import remider1._

object Main {

    def main (args : Array[String]) : Unit = {
        val r = remind me "studiare Scala" in 2.hours
        println(r)
    }
}