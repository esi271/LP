class Editor(var buffer: String, var cursor: Int) {

  def x() = {
    if (!buffer.isEmpty) {
      buffer = buffer.take(cursor) + buffer.drop(cursor+1)
    }
  }

  def dw() = {
    if (!buffer.isEmpty) {
      val first_space = buffer.indexOf(' ', cursor) match {
        case -1 => buffer.length
        case n => n
      }
      buffer = buffer.take(cursor) + buffer.drop(first_space)
    }
  }

  def i(c: Char) = {
    if (buffer.isEmpty) { buffer = ""+c; cursor+=1 }
    else {
      buffer = buffer.take(cursor) + c + buffer.take(cursor+1)
      cursor+=1
    }
  }

  def iw(word: String) = {
    buffer = buffer.take(cursor+1)+word+" "+buffer.drop(cursor+2)
    cursor += word.length+1
  }

  def l(amt: Int = 1) = {
    if ((cursor+amt) > (buffer.length)) cursor = buffer.length-1
    else cursor += amt
  }

  def h(amt: Int = 1) = {
    if ((cursor-amt) < 0) cursor = 0
    else cursor -= amt
  }

  def print() = {
    println(buffer)
  }

}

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

trait UndoRedo extends Editor {

  var hist: List[String] = List(buffer)
  // which buffer in the history
  var depth: Int = 0

  abstract override def x() = { super.x(); add_history() }
  abstract override def dw() = { super.dw(); add_history() }
  abstract override def i(c: Char) = { super.i(c); add_history() }
  abstract override def iw(word: String) = { super.iw(word); add_history() }
  abstract override def l(amt: Int) = { super.l(amt); add_history() }
  abstract override def h(amt: Int) = { super.h(amt); add_history() }

  def add_history() = {
    if (depth == 0) hist = buffer :: hist
    else {
      hist = hist.drop(depth)
      depth = 0
    }
  }

  def u() = {
    if (depth > hist.length) {}
    else {
      depth += 1
      buffer = hist(depth)
    }
  }

  def ctrlr() = {
    if (depth == 0) {}
    else {
      depth -= 1
      buffer = hist(depth)
    }
  }

}
