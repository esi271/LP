object Goldbach{

    type Partition = (Int, Int, Int)

    private def isPrime(n : Int) = {
        n > 1 && !(2 to (math.sqrt(n).toInt)).exists(n % _ == 0)
    }

    def goldbach(n : Int) : List[Partition] = {
        val primes = for{
            numbers <- (1 to n).toList
            if isPrime(numbers)
        } yield numbers

        for{
            e1 <- primes
            e2 <- primes
            if e1 <= e2 && (e1 + e2 == n)
        } yield (n, e1, e2)

    }

    def goldbach_list(n : Int, m : Int) : List[Partition] = {
        val even = for{
            numbers <- (n to m+1).toList
            if numbers % 2 == 0
        } yield numbers
        even.map(goldbach(_)(0))
    }
}