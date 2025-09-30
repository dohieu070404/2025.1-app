import kotlin.math.abs

data class PhanSo(val tu: Int, val mau: Int) : Comparable<PhanSo> {

    init {
        require(mau != 0) { " Mẫu số không được bằng 0" }
    }

    private val gcd: Int
        get() = gcd(abs(tu), abs(mau))

    val toiGian: PhanSo by lazy {
        var t = tu / gcd
        var m = mau / gcd
        if (m < 0) {
            t = -t
            m = -m
        }
        PhanSo(t, m, false)
    }

    private constructor(t: Int, m: Int, dummy: Boolean) : this(t, m)

    override fun toString(): String = "${toiGian.tu}/${toiGian.mau}"

    // Cộng phân số (operator)
    operator fun plus(other: PhanSo): PhanSo {
        val t = tu * other.mau + other.tu * mau
        val m = mau * other.mau
        return PhanSo(t, m).toiGian
    }

    // So sánh (operator)
    override fun compareTo(other: PhanSo): Int {
        val left = tu * other.mau
        val right = other.tu * mau
        return left.compareTo(right)
    }

    // Hàm nhập
    companion object {
        fun nhap(): PhanSo {
            while (true) {
                print("Nhập tử số: ")
                val t = readln().toInt()
                print("Nhập mẫu số (≠ 0): ")
                val m = readln().toInt()
                if (m != 0) return PhanSo(t, m)
                println("❌ Mẫu số không hợp lệ, nhập lại!")
            }
        }

        private tailrec fun gcd(a: Int, b: Int): Int = if (b == 0) a else gcd(b, a % b)
    }
}

fun main() {
    print("Nhập số lượng phân số: ")
    val n = readln().toInt()

    val arr =
        List(n) {
            println("➡ Nhập phân số thứ ${it + 1}:")
            PhanSo.nhap()
        }

    println("\n--- Mảng phân số vừa nhập ---")
    arr.forEach { println(it) }

    println("\n--- Mảng sau khi tối giản ---")
    arr.forEach { println(it.toiGian) }

    val tong = arr.reduce { acc, ps -> acc + ps }
    println("\n--- Tổng các phân số ---\n$tong")

    val maxPS = arr.maxOrNull()
    println("\n--- Phân số lớn nhất ---\n$maxPS")

    val sapXep = arr.sortedDescending()
    println("\n--- Mảng sắp xếp giảm dần ---")
    sapXep.forEach { println(it) }
}
