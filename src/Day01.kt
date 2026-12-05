import java.io.File

fun main() {
   // take in input file
   var input = File("src/input.txt").readLines()

   var totalSquares = 0

   val width = input[0].length
   val height = input.size

   for (y in 0 until height) for (x in 0 until width) {
      if (input[y][x] != '#') continue

      for (s in 1..maxOf(width, height)) {
         val x2 = x + s
         val y2 = y + s
         if (x2 >= width || y2 >= height) break
         if (input[y2][x2] != '#' || input[y][x2] != '#' || input[y2][x] != '#') continue
         totalSquares++
      }
   }

   println(totalSquares)

   /* PART 2 */

   totalSquares = 0

   for (y in 0 until height) for (x in 0 until width) {
      if (input[y][x] != '#') continue
      for (y2 in 0 until height) for (x2 in 0 until width) {
         if (input[y2][x2] != '#') continue
         if (y2 == y && x2 == x) continue

         val dy = y2 - y
         val dx = x2 - x

         val y3 = y2 + dx
         val x3 = x2 - dy
         val y4 = y3 - dy
         val x4 = x3 - dx
         if (y3 >= height || y3 < 0 ||
             x3 >= width || x3 < 0 ||
            input[y3][x3] != '#'
            ) continue
         if (y4 >= height || y4 < 0 ||
             x4 >= width || x4 < 0 ||
            input[y4][x4] != '#'
            ) continue
         totalSquares++
      }

   }

   println(totalSquares / 4)

}
