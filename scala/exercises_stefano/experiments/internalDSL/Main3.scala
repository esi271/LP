import scontrino._

object Main{

    def main (args : Array[String]) : Unit = {
        val scontrino = carrello { c =>
            c contiene 3 x "pane" a 2.euro
            c contiene 1 x "latte" a 1.euro + 50.centesimi
            c sconto 10.percento
            c sconto 50.percento
        }
        println(scontrino)  
    }
}