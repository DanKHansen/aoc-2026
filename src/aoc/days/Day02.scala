package aoc.days

import aoc.Day

object Day02 extends Day:
  private val waypoints = "roygbv"
  private val N = waypoints.length

  def parse(route: String): Vector[Int] =
    route.trim.toVector.map(c => waypoints.indexOf(c))

  def distance(a: Int, b: Int): Int = ((b - a + N - 1) % N) + 1

  def part1(input: String): Long =
    parse(input)
      .foldLeft((total = 0L, cur = 0)) { case ((total, cur), nxt) =>
        (total + distance(cur, nxt), nxt)
      }
      .total

  def part2(input: String): Long =
    val counts =
      input.trim.groupMapReduce(identity)(_ => 1)(_ + _)
    val optimalOrder =
      waypoints.zipWithIndex.sortBy((_, i) => -distance(0, i)).map(_._1)
    val rearranged =
      optimalOrder.map(c => c.toString * counts.getOrElse(c, 0)).mkString
    part1(rearranged)
