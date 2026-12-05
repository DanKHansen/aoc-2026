package aoc.days

class Day01Test extends munit.FunSuite:
  val example = """
  57
  57
  55
  57
  76
  78
  57
  45
  43
  78
  43
  76
  43
  78
  57
  45
  57
  76
  43
  43
  76
    """.stripIndent.trim

  test("part 1 example"):
    assertEquals(Day01.part1(example), 186276L)

  test("part 2 example"):
    assertEquals(Day01.part2(example), 193050L)
