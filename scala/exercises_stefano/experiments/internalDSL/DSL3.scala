object scontrino{

    case class Sconto(val s : Double){

        override def toString = f"${s * 100}%.1f%%"
    }

    implicit class IntToSconto(n :Int){

        def percento = Sconto(n.toFloat / 100.0)
    }

    case class Soldi(centesimi : Int){

        def + (s : Soldi) = Soldi(centesimi + s.centesimi)
        def * (i : Int) = Soldi(centesimi * i)
        def sconta (sconto: Sconto) = Soldi(centesimi - (centesimi.toDouble * sconto.s).toInt)

        override def toString = f"${centesimi / 100}%d,${centesimi % 100}%d €."
    }

    implicit class IntToSoldi(n : Int){

        def euro = Soldi(n * 100)

        def centesimi = Soldi(n)
    }

    case class Prodotto(q : Int, name : String, p_u : Soldi){
        
        override def toString = {
            f"|nome prodotto: $name%10s | quantità: $q%10d | prezzo unitario: ${p_u.toString}%10s | prezzo totale : ${(p_u * q).toString}%10s|"
        }
    }

    class productToAdd(c : carrello, n : Int, tipo : String){

        def a (prezzo : Soldi) = c.add(Prodotto(n, tipo, prezzo))
    }

    class productBuilder(c : carrello, n : Int){

        def x(tipo : String) = new productToAdd(c, n, tipo)
    }


    class carrello{

        var elenco : List[Prodotto] = List()
        var sconti : List[Sconto] = List()

        def contiene(n : Int) = new productBuilder(this, n)

        def sconto(s : Sconto) = sconti = sconti :+ s

        def add(p : Prodotto) = elenco = elenco :+ p

        def totale = {
            val tot = elenco.foldLeft(0.euro){
                case (acc, Prodotto(q, tipo, prezzo)) => (prezzo * q) + acc 
            }
            sconti.foldLeft(tot){
                case (acc, sconto) => acc sconta sconto
            }
        }

        override def toString = {
            (
                elenco.map(_.toString) ++
                List("=" * 109) ++ 
                sconti.map(s => s"Applicato sconto del ${s}.") ++
                List("=" * 109, f"Totale: ${totale.toString}%101s")
            ).mkString("\n")
        }
    }

    object carrello{

        def apply(block: carrello => Unit)={
            val c = new carrello()
            block(c)
            c
        }
    }

}