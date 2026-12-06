object Ex2{

    //le tuple sono una merda
    def squared_numbers(list : List[Any]) : List[Any] = {

        for{
            element <- list
            result <- element match{
                case i : Int => List(i * i)
                case d : Double => List(d * d)
                case l : List[_] => squared_numbers(l)
                case _ => Nil
            }
        } yield result
    }

    def intersect(l1 : List[Any], l2 : List[Any]) : List[Any] = {
        for {
            e1 <- l1
            if l2.contains(e1)
        } yield e1
    }

    def symmetric_difference(l1 : List[Any], l2 : List[Any]) : List[Any] = {
        val inter = intersect(l1, l2)
        for{
            elements <- l1 ++ l2
            if !(inter.contains(elements))
        } yield elements
    }
}