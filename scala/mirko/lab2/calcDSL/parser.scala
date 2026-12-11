object Calculator {

  // da normale a rpn
  def parse(line: String): List[String] = {
    var tokens: List[String] = line.split(" ").toList
    val prec = Map("+" -> 1, "-" -> 1, "*" -> 2, "/" -> 2)

    val (out, ops) = tokens.foldLeft((List.empty[String], List.empty[String])) {
      case((out, ops), tok) if tok.forall(_.isDigit) => 
        (tok :: out, ops)
      case ((out, ops), "(") =>
        (out, "(" :: ops)
      case ((out, ops), ")") =>
        val (popped, rest) = ops.span(_ != "(")
        (popped.reverse ::: out, rest.drop(1))
      case ((out, ops), op) => 
        val (toPop, rest) = ops.span(o => prec.contains(o) && prec(o) >= prec(op))
        (toPop.reverse ::: out, op :: rest)
    }
    (ops.reverse ::: out).reverse
  }

  def eval(rpn: List[String]): Int = {
    rpn.foldLeft(List.empty[Int]) { (stack, tok) =>
      (tok, stack) match {
        case("+", b :: a :: rest) => (a + b)   :: rest
        case("-", b :: a :: rest) => (a - b)   :: rest
        case("*", b :: a :: rest) => (a * b)   :: rest
        case("/", b :: a :: rest) => (a / b)   :: rest
        case(n, _)                => n.toInt   :: stack
      }
    }.head
  }

}
