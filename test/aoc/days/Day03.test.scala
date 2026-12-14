package aoc.days

class Day03Test extends munit.FunSuite:
  val example = """
  #####
  #####
  #####
  #####
  #####
    """.stripIndent.trim

  test("part 1 example"):
    assertEquals(Day03.part1(example), 30L)

  test("part 2 example".ignore):
    assertEquals(Day03.part2(example), 0L)
