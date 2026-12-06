object Ex1 {

    // is_palindrome : string → bool
    def is_palindrome (s : String) = {
        val clean = for{x <- s if x.isLetter} yield x;
        clean == clean.reverse
    }

    // is_an_anagram : string → string list → boolean
    def is_an_anagram(s : String, d : List[String]) = {
        val sorted = s.map(_.toLower).sorted
        d.exists(_.map(_.toLower).sorted == sorted)
    }

    // factors: int → int list
    def factors(i : Int) = {
        for {
            primes <- for {
                numbers <- (2 to i).toList
                if (2 to (math.sqrt(numbers).toInt +1 )).toList
                    .filter(_ != numbers)
                    .filter(numbers % _ == 0)
                    .isEmpty
            } yield numbers
            if i % primes == 0
        } yield primes
    }

    //is_proper: int → boolean
    def is_proper(i : Int) = {
        val divisors = for {n <- (1 to i-1).toList if i % n == 0} yield n
        divisors.fold(0)(_ + _) == i
    }
}



