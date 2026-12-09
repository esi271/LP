trait Debug extends Editor {

  var lastOp = "no operation"

  abstract override def x() = { lastOp = "x"; super.x() }
  abstract override def dw() = { lastOp = "dw"; super.dw() }
  abstract override def i(c: Char) = { lastOp = "i"; super.i(c) }
  abstract override def iw(word: String) = { lastOp = "iw"; super.iw(word) }
  abstract override def l(amt: Int) = { lastOp = "l"; super.l(amt) }
  abstract override def h(amt: Int) = { lastOp = "h"; super.h(amt) }

  abstract override def print() = {
    super.print()
    println(s"Last operation: $lastOp, cursor: $cursor")
  }

}
