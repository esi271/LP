trait Gruppoide[T] {
    val set : Seq[T]
    val op : (T, T) => T 
    val identity : T
    val inSet : T => Boolean

}

trait Commutative[T] extends Gruppoide[T] {
    
    def is_commutative: Boolean = {
        set.forall(
            a => set.forall(
                b => op(a, b) == op(b, a)
            )
        )
    }
}

trait Associative[T] extends Gruppoide[T]{

    def isAssociative = {
        set.forall(
            a => set.forall(
                b => set.forall(
                    c => op(op(a, b), c) == op(a, op(b,c))
                )
            )
        )
    }
}

trait Closure[T] extends Gruppoide[T]{

    def isClosed = {
        set.forall(
            a => set.forall(
                b => inSet(op(a, b))
            )
        )
    }
}

trait Identity[T] extends Gruppoide[T]{

    def isIdentity = set.forall(a => op(a, identity) == a)
}

trait Invertibility[T] extends Gruppoide[T]{

    def isInvertible = {
        set.forall(
            a => set.exists(op(a, _) == identity)
        )
    }
}

//------------------------------------------------

class Monoid[T]( val set: Seq[T], val op: (T, T) => T, val identity: T, val inSet: T => Boolean) extends 
    Closure[T] with
    Associative[T] with
    Identity[T] {

  def isMonoid = isClosed && isAssociative && isIdentity
}

class Group[T] (val set : Seq[T], val op : (T, T) => T, val identity : T, val inSet : T => Boolean) extends 
    Closure[T] with 
    Associative[T] with 
    Identity[T] with 
    Invertibility[T]{

    def isGroup = {
        isClosed && isAssociative && isIdentity && isInvertible
    }
}

class Ring[T](val set : Seq[T], val addition : (T, T) => T, val ad_identity : T, val multiplication : (T, T) => T, val m_identity : T, val inSet : T => Boolean){
    
    val additive = new Group[T](set, addition, ad_identity, inSet) with Commutative[T]
    val multiplicative = new Monoid[T](set, multiplication, m_identity, inSet)

    def isDistributive: Boolean =
        set.forall(a => set.forall(b => set.forall(c =>
        multiplication(a, addition(b, c)) == addition(multiplication(a, b), multiplication(a, c)) &&
        multiplication(addition(a, b), c) == addition(multiplication(a, c), multiplication(b, c))
        )))

    def isRing = {
        additive.isGroup && additive.is_commutative && multiplicative.isMonoid && is_distributive
    }
}
