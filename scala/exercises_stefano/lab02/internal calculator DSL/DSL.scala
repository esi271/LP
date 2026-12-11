import scala.language.implicitConversions
import scala.collection.mutable.HashMap

object calculator{

    implicit class Result(val d : Double){

        def result(f : Any => Unit) : Unit = f(d)

        def ^(exp : Double) : Double = math.pow(d, exp)

        def =:(v : Variable) : Variable = {v.value = Some(d); v}
    }

    def sqrt(r : Result) = math.sqrt(r.d)

    def sin(r : Result) = math.sin(r.d)

    def cos(r : Result) = math.cos(r.d)

    def tan(r : Result) = math.tan(r.d)


    //Variabili-----------------------------------------------------------------------------
    class Variable(val c : Char){
        protected[calculator] var value : Option[Double] = None

        def getvalue : Double = value match{
            case Some(v) => v
            case None => throw new IllegalArgumentException(s"Variabile $c non esiste")
        }

        def =:(v : Variable) : Variable = { v.value = value; v }

        def +(e : Double) = getvalue + e

        def result(f : Any => Unit) : Unit = f(this)

        override def toString = f"$c = $getvalue"

    }

    object Variable{

        implicit def toDouble(v : Variable) : Double = v.getvalue

        implicit def toResult(v : Variable) : Result = new Result(v.getvalue)

        def apply(c : Char) = calculate.bindings.getOrElseUpdate(c, new Variable(c))
    }

    //calculate-----------------------------------------------------------------------------
    object calculate{
        
        val bindings = new HashMap[Char, Variable]

        def apply(operations : => Unit) = {
            bindings.clear()
            operations
        }
    }
}