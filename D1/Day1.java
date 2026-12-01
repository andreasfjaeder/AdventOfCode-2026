package D1;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

import static java.util.stream.Collectors.counting;
import static java.util.stream.Collectors.groupingBy;

public class Day1 {

  public static long part1() {
    return solve(Map.Entry.comparingByValue(Comparator.reverseOrder()));
  }

  public static long part2() {
    return solve(Map.Entry.comparingByValue());
  }

  private static long solve(Comparator<Map.Entry<Long, Long>> comparator) {

    return getInput().stream()
        .map(Long::parseLong)
        .collect(groupingBy(n -> n, counting()))
        .entrySet()
        .stream()
        .sorted(comparator)
        .limit(3)
        .mapToLong(Map.Entry::getKey)
        .reduce(1, (a, b) -> a * b);
  }

  private static List<String> getInput() {
    try {
      return Files.readAllLines(Path.of("D1/input.txt"));
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
  }
}
