package aoc.days

class Day02Test extends munit.FunSuite:
  val example = """
  obbvb
  """.stripIndent.trim

  val example2 = """
  vrvbvg
  """.stripIndent.trim

  test("part 1 example"):
    assertEquals(Day02.part1(example), 16L)

  test("part 2 example"):
    assertEquals(Day02.part2(example2), 33L)
