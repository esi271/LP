import calculator._

object Calculator {

    //^ serve come base un double
    def main(args : Array[String]) = {
        calculate{
            2 + 2 result println
            3 * 7 result println
            3 + (8 * 2) result println
            10 / 3 result println
            2.0 ^ 3 result println
            sqrt(4) + 3 result println
            sin(30) result println
            cos(30) result println
            tan(30) result println
            Variable ('A') =: Variable ('B') =: 5+7 result println
            2 * Variable ('A') + 2 result println
        }
    }
}