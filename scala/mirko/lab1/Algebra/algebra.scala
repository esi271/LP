trait Support[A] {

  def op(a: A, b: A): A
  def zero: A

}

trait RingSupport[A] extends Support[A] {

  def op2(a: A, b: A): A
  def one: A

}

class Monoid[A](supp: Support[A]) {

  implicit class Ops(a: A) {
    def +(b: A): A = supp.op(a, b)
  }

  def is_zero(set: List[A]) = {
    set.forall(n => (n+supp.zero==n) && (supp.zero+n==n))
  }

  def is_assoc(set: List[A]) = {
    set.forall(
      x => set.forall(
        y => set.forall(
          z => ((x+y)+z) == (x+(y+z)))
      )
    )
  }

  def is_monoid(set: List[A]) = {
    is_zero(set) && is_assoc(set)
  }

}

class Group[A](supp: Support[A]) extends Monoid[A](supp) {

  def is_inverse(set: List[A]) = {
    set.forall(a => 
        set.exists(b => (a+b==supp.zero) && (b+a==supp.zero))
    )
  }

  def is_group(set: List[A]) = {
    is_inverse(set) && is_monoid(set)
  }

}

class Ring[A](supp: RingSupport[A]) extends Group[A](supp) {

  implicit class Ops2(a: A) {
    def *(b: A) = supp.op2(a, b)
  }

  def is_one(set: List[A]) = {
    set.forall(a => (a*supp.one==a) && (supp.one*a==a))
  }

  def is_mult_assoc(set: List[A]) = {
    set.forall(
      x => set.forall(
        y => set.forall(
          z => ((x*y)*z) == (x*(y*z)))
      )
    )
  }

  def is_dist(set: List[A]) = {
    set.forall(
      x => set.forall(
        y => set.forall(
          z => ((x*(y+z))==((x*y)+(x*z))) && (((y+z)*x)==((y*x)+(z*x))) 
        )
      )
    )
  }

  def is_ring(set: List[A]) = {
    is_group(set) && is_one(set) && is_mult_assoc(set) && is_dist(set)
  }
  
}

object Monoid {
  def main(args: Array[String]) = {

    val boolSupp = new Support[Boolean] {
      def op(a: Boolean, b: Boolean) = a || b
      def zero = false
    }
    val boolMon = new Monoid[Boolean](boolSupp)
    val boolSet = List(true, false)
    printf("is the boolset %s a monoid? %s\n", boolSet, boolMon.is_monoid(boolSet))

    val z5Supp = new Support[Int] {
      def op(a: Int, b: Int) = (a+b)%5
      def zero = 0
    }
    val z5Mon = new Monoid[Int](z5Supp)
    val z5Set = List.range(0, 5) 
    printf("is the set %s a monoid? %s\n", z5Set, z5Mon.is_monoid(z5Set))

    val boolGroup = new Group[Boolean](boolSupp)
    printf("is the boolset %s a group? %s\n", boolSet, boolGroup.is_group(boolSet))

    val zSupp = new Support[Int] {
      def op(a: Int, b: Int) = a+b
      def zero = 0
    }
    val zGroup = new Group[Int](zSupp)
    val zSet = List.range(-100, 101)
    printf("is the set Z a group? %s\n", zGroup.is_group(zSet))

    val z4Supp = new Support[Int] {
      def op(a: Int, b: Int) = (a*b)%4
      def zero = 1
    }
    val z4Group = new Group[Int](z4Supp)
    val z4Set = List.range(0, 4)
    printf("is the set Z4 a group with * operator? %s\n", z4Group.is_group(z4Set))

    val stringSupp = new Support[String] {
      def op(a: String, b: String) = if (a.length > b.length) a else b
      def zero = ""
    }
    val stringGroup = new Group[String](stringSupp)
    val stringSet = List("a", "aa", "aaa", "aaaa")
    printf("is the set %s a group? %s\n", stringSet, stringGroup.is_group(stringSet))

    val zeroSupp = new RingSupport[Int] {
      def op(a: Int, b: Int) = 0+0
      def op2(a: Int, b: Int) = 0*0
      def zero = 0
      def one = 1
    }
    val zeroRing = new Ring[Int](zeroSupp)
    val zeroSet = List(0)
    printf("is the set %s a ring? %s\n", zeroSet, zeroRing.is_ring(zeroSet))

    val zRingSupp = new RingSupport[Int] {
      def op(a: Int, b: Int) = a+b
      def op2(a: Int, b: Int) = a*b
      def zero = 0
      def one = 1
    }
    val zRing = new Ring[Int](zRingSupp)
    printf("is the set Z a ring? %s\n", zRing.is_ring(zSet))

    val z4RingSupp = new RingSupport[Int] {
      def op(a: Int, b: Int) = (a+b)%4
      def op2(a: Int, b: Int) = (a*b)%4
      def zero = 0
      def one = 1
    }
    val z4Ring = new Ring[Int](z4RingSupp)
    printf("is the set %s a ring? %s\n", z4Set, z4Ring.is_ring(z4Set))

  }
}
