package D2;

import utils.Utils;

public class Day2 {
  private static final String WAYPOINTS = "roygbv";
  private static final String REVERSE_WAYPOINTS = "rvbgyo";

  public static long part1() {
    return solve(getInput().toCharArray());
  }

  public static long part2() {
    return solve(rearrangeProgram(getInput()));
  }

  private static String getInput() {
    return Utils.getInput("D2/input.txt").getFirst().trim();
  }

  private static long solve(char[] steps) {
    long stepCount = 0;
    int current = 0;
    for (char next : steps) {
      int target = WAYPOINTS.indexOf(next);
      if (target < 0) throw new IllegalArgumentException("Unknown waypoint: " + next);
      stepCount += stepsBetween(current, target);
      current = target;
    }

    return stepCount;
  }

  private static int stepsBetween(int from, int to) {
    return Math.floorMod(to - from - 1, WAYPOINTS.length()) + 1;
  }

  private static char[] rearrangeProgram(String input) {
    int[] counts = new int[128];
    for (char c : input.toCharArray()) counts[c]++;

    int globalIndex = 0;
    char[] rearranged = new char[input.length()];
    for (char c : REVERSE_WAYPOINTS.toCharArray()) {
      for (int i = 0; i < counts[c]; i++) {
        rearranged[globalIndex++] = c;
      }
    }

    return rearranged;
  }
}
