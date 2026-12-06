trait MonoidSupport[A] {

  def +(a: A): A
  def zero: A

}

class Monoid(supp: MonoidSupport)
