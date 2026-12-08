package aoc.days

class Day02Test extends munit.FunSuite:
  val example = """
  obbvb
  """.stripIndent.trim

  test("part 1 example"):
    assertEquals(Day02.part1(example), 16L)

  test("part 2 example".ignore):
    assertEquals(Day02.part2(example), 0L)
