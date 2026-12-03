package D3;

import java.util.List;
import utils.Utils;

public class Day3 {
  private static final char TREE = '#';

  @FunctionalInterface
  interface TreeSearch {
    int count(char[][] grid, int r, int c);
  }

  public static long part1() {
    return solve(Day3::findTreesFromPoint);
  }

  public static long part2() {
    return solve(Day3::findRotatingTreesFromPoint);
  }

  private static long solve(TreeSearch treeSearch) {
    char[][] grid = buildGrid(Utils.getInput("D3/input.txt"));

    int counter = 0;
    for (int r = 0; r < grid.length; r++) {
      for (int c = 0; c < grid[r].length; c++) {
        counter += treeSearch.count(grid, r, c);
      }
    }

    return counter;
  }

  private static int findTreesFromPoint(char[][] grid, int r1, int c1) {
    if (!isTree(grid, r1, c1)) return 0;

    int count = 0;
    for (int c2 = c1 + 1; c2 < grid[r1].length; c2++) {
      if (!isTree(grid, r1, c2)) continue;

      int dist = c2 - c1;
      int r2 = r1 + dist;
      if (isTree(grid, r2, c1) && isTree(grid, r2, c2)) {
        count++;
      }
    }

    return count;
  }

  private static int findRotatingTreesFromPoint(char[][] grid, int r1, int c1) {
    if (!isTree(grid, r1, c1)) return 0;

    int count = 0;
    for (int r2 = r1; r2 < grid.length; r2++) {
      for (int c2 = c1 + 1; c2 < grid[r2].length; c2++) {
        if (!isTree(grid, r2, c2)) continue;

        int dr = r2 - r1;
        int dc = c2 - c1;
        if (isTree(grid, r1 + dc, c1 - dr) && isTree(grid, r2 + dc, c2 - dr)) {
          count++;
        }
      }
    }

    return count;
  }

  private static boolean isTree(char[][] grid, int r, int c) {
    return isWithinGrid(grid, r, c) && grid[r][c] == TREE;
  }

  private static boolean isWithinGrid(char[][] grid, int r, int c) {
    return r >= 0 && r < grid.length && c >= 0 && c < grid[r].length;
  }

  private static char[][] buildGrid(List<String> rawInput) {
    return rawInput.stream().map(String::toCharArray).toArray(char[][]::new);
  }
}
