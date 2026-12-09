object remider2{

    case class Duration(minutes: Int) {
        override def toString = s"$minutes minuti"
    }

    implicit class IntOps(val n: Int) {
        def minutes = Duration(n)
        def hours = Duration(n * 60)
    }

    class Reminder(tag : String, time : Duration){
        require(tag != "", "Tag can't be empty")

        override def toString = f"Reminder($tag, $time)"
    }

    class ReminderBuilder(tag : String){

        def in (time : Duration) = {
            val R = new Reminder(tag, time)
            reminders.add(R)
            R
        }
    }

    object remind{
        def me (reminder : String) = new ReminderBuilder(reminder)
    }

    object reminders{
        var list : Option[List[Reminder]] = None

        def apply(block: => Unit) = {
            list = Some(List())
            block
            val result = list.getOrElse(List())
            list = None
            result
        }

        def add(r: Reminder): Unit = list match{
            case Some(l) => list = Some(l.appended(r))
            case None =>
        }
    }

}