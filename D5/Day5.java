package D5;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.LongUnaryOperator;
import utils.Utils;

public class Day5 {

  public static long part1() {
    return solve(3, Long.MAX_VALUE);
  }

  public static long part2() {
    return solve(Integer.MAX_VALUE, 10_000);
  }

  private static long solve(int maxPresses, long digitLimit) {
    List<LongUnaryOperator> buttons =
        Arrays.stream(Utils.getInput("D5/input.txt").getFirst().trim().split(" "))
            .map(Day5::parse)
            .toList();

    Set<Long> seen = new HashSet<>(Set.of(0L));
    List<Long> numbersSoFar = List.of(0L);

    for (int press = 0; press < maxPresses && !numbersSoFar.isEmpty(); press++) {
      List<Long> next = new ArrayList<>();
      for (long value : numbersSoFar) {
        for (LongUnaryOperator button : buttons) {
          long result = button.applyAsLong(value);
          if (result >= digitLimit) result = value;
          if (seen.add(result)) next.add(result);
        }
      }
      numbersSoFar = next;
    }

    return seen.stream().mapToLong(Long::longValue).sum();
  }

  private static LongUnaryOperator parse(String label) {
    String b = label.substring(1, label.length() - 1);

    if (b.equals("oct")) return n -> Long.parseLong(Long.toOctalString(n));
    if (b.equals("bksp")) return n -> n / 10;

    if (b.startsWith("*")) {
      long a = Long.parseLong(b.substring(1));
      return n -> n * a;
    }
    if (b.startsWith("/")) {
      long a = Long.parseLong(b.substring(1));
      return n -> n / a;
    }
    if (b.contains("->")) {
      String[] ab = b.split("->");
      return n -> Long.parseLong(String.valueOf(n).replace(ab[0], ab[1]));
    }

    // [A]: append A, so replace it
    return n -> Long.parseLong(n == 0 ? b : n + b);
  }
}
