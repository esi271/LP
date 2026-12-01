object Functional {
  def is_palindrome(s: String): Boolean = {
    val cleaned = for {c <- s if c.isLetter} yield c.toLower
    cleaned == cleaned.reverse
  }

  def is_an_anagram(s: String, list: List[String]): Boolean = {
    list.exists(_.sorted == s.sorted)
  }

  def is_prime(i: Int) = {
    (for {j <- List.range(2, (i/2)+1) if i % j == 0} yield j) == Nil
  }

  def factors(n: Int): List[Int] = {
    val primes = for {p <- List.range(2, (n/2)+1) if is_prime(p)} yield p
    def aux(n: Int, acc: List[Int], primes: List[Int]): List[Int] = {
      n match {
        case 1 => acc
        case x => if (x % primes.head == 0) aux(n/primes.head, primes.head :: acc, primes) else
                  aux(n, acc, primes.tail)
      }
    }
    if (is_prime(n)) List() else aux(n, List(), primes)
  }
    
}
