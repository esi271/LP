object Comprehension {
  def squared_numbers(list: List[Any]): List[Any] = 
    for {
      x <- list
      y <- (x match {
        case sub: List[_] => List(squared_numbers(sub))
        case i: Int => List(i*i)
        case d: Double => List(d*d)
        case _ => Nil
      })
    } yield y

  def intersect(list1: List[Any], list2: List[Any]): List[Any] = 
    for { x <- list1 if list2.contains(x) } yield x

  def symmetric_difference(list1: List[Any], list2: List[Any]) = {
    val inter = intersect(list1, list2)
    for { 
      x <- (list1 ::: list2)
      if !(inter.contains(x))
    } yield x
  }

}
