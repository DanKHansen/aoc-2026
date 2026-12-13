package aoc.days

import aoc.Day

object Day01 extends Day:
  def part1(input: String): Long =
    input.linesIterator
      .map(_.trim)
      .filter(_.nonEmpty)
      .map(_.toLong)
      .toSeq
      .groupBy(identity)
      .toSeq
      .sortBy(_._2.length)
      .takeRight(3)
      .map(_._1)
      .product

  def part2(input: String): Long =
    input.linesIterator
      .map(_.trim)
      .filter(_.nonEmpty)
      .map(_.toLong)
      .toSeq
      .groupBy(identity)
      .toSeq
      .sortBy(_._2.length)
      .take(3)
      .map(_._1)
      .product
