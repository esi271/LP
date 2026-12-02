object Leap {
  def leap(x: Int): Boolean =
    (x % 4, x % 100, x % 400) match {
      case (_, _, 0) => true
      case (_, 0, _) => false
      case (0, _, _) => true
      case (_, _, _) => false
    }
}
