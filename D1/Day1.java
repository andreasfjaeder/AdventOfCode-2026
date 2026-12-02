package D1;

import static java.util.stream.Collectors.counting;
import static java.util.stream.Collectors.groupingBy;

import java.util.*;
import utils.Utils;

public class Day1 {

  public static long part1() {
    return solve(Map.Entry.comparingByValue(Comparator.reverseOrder()));
  }

  public static long part2() {
    return solve(Map.Entry.comparingByValue());
  }

  private static long solve(Comparator<Map.Entry<Long, Long>> comparator) {

    return Utils.getInput("D1/input.txt").stream()
        .map(Long::parseLong)
        .collect(groupingBy(n -> n, counting()))
        .entrySet()
        .stream()
        .sorted(comparator)
        .limit(3)
        .mapToLong(Map.Entry::getKey)
        .reduce(1, (a, b) -> a * b);
  }
}
