class Matrix(private val rows : List[List[Int]]){
    
    require(!rows.isEmpty, "L'elenco delle righe non può essere vuoto.")
    require(rows.forall(_.length == rows.head.length), "le righe devono avere la stessa lunghezza")

    val nRows = rows.length
    val nColums = rows.head.length

    def apply(row : Int, column : Int) = rows(row)(column)

    def copy = new Matrix(rows)

    def transpose = new Matrix(Matrix getColumns this)

    def norm = (Matrix getColumns this).map(_.map(math.abs(_)).sum).max

    def +(m : Matrix) = {
        require(nRows == m.nRows && nColums == m.nColums, "Impossibile sommare matrici con dimensioni diverse")

        val result = rows.zip(m.rows).map(
            {case (r1, r2) => r1.zip(r2).map({case (e1, e2) => e1 + e2}) }
        )
        new Matrix(result)
    }

    def -(m : Matrix) = this + (Matrix negate m)

    def *(m : Matrix) = {
        require(nColums == m.nRows, "dimensioni incompatibili")
        val t = m.transpose
        val result = rows.map(
            r => t.rows.map(
                c => r.zip(c).map({case (e1, e2) => e1 * e2}).sum
            )
        )
    }

    override def equals(other: Any): Boolean = other match{
        case m : Matrix => rows == m.rows
        case _ => false
    }

    override def hashCode: Int = rows.hashCode

    override def toString: String = rows.map(_.mkString(" ")).mkString("\n")
}

object Matrix{

    implicit class Scalar(i: Int){

        def *(m : Matrix) = {
            val result = m.rows.map(_.map(_ * i))
            new Matrix(result)
        }
    }

    def identity(rows : Int, columns : Int) = new Matrix(List.fill(rows)(List.fill(columns)(1)))


    def zeroes(rows : Int, columns : Int) = new Matrix(List.fill(rows)(List.fill(columns)(0)))

    def negate(m : Matrix) = {
        val result = m.rows.map(
            _.map(-1 * _)
        )
        new Matrix(result)
    }

    def getRow(m : Matrix, r : Int) = {
        require(r < m.nRows, "Indice di riga non valido")
        m.rows(r)
    }

    def getColumn(m : Matrix, c : Int) = {
        require(c < m.nColums, "Indice di colonna non valido")
        m.rows.map(_(c))
    }

    def getColumns(m : Matrix) = {
        for{
            c <- (0 to m.nColums-1).toList
        } yield Matrix.getColumn(m, c)
    }

}