object remider1{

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
            new Reminder(tag, time)
        }
    }

    object remind{
        def me (reminder : String) = new ReminderBuilder(reminder)
    }

}