package aoc.days

import aoc.Day

object Day02 extends Day:
  private val waypoints = "roygbv"
  private val N = waypoints.length

  def parse(route: String): Vector[Int] =
    route.trim.toVector.map(c => waypoints.indexOf(c))

  def distance(a: Int, b: Int): Int = ((b - a + N - 1) % N) + 1

  /** Optimal visit order: colors by descending distance from origin
    * (r,v,b,g,y,o).
    */
  private val optimalOrder: Vector[Int] =
    Vector.tabulate(N)(i => (N - i) % N)

  /** Shared evaluator: total distance walked by a sequence of color indices. */
  private def walk(instructions: Vector[Int]): Long =
    instructions
      .foldLeft((total = 0L, cur = 0)) { case ((total, cur), nxt) =>
        (total + distance(cur, nxt), nxt)
      }
      .total

  def part1(input: String): Long =
    walk(parse(input))

  def part2(input: String): Long =
    val counts =
      parse(input).groupMapReduce(identity)(_ => 1)(_ + _).withDefaultValue(0)
    val rearranged =
      optimalOrder.flatMap(c => Vector.fill(counts(c))(c))
    walk(rearranged)
