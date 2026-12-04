package D4;

import java.util.List;
import utils.Utils;

public class Day4 {
  private static final char WILDCARD = '?';

  public static long part1() {
    return readBarcodes().stream().mapToLong(Day4::findShortestRepeatingPeriod).sum();
  }

  public static long part2() {
    return findShortestRepeatingPeriod(String.join("", readBarcodes()));
  }

  private static List<String> readBarcodes() {
    return Utils.getInput("D4/input.txt").stream().map(String::trim).toList();
  }

  private static long findShortestRepeatingPeriod(String barcode) {
    for (int length = 1; length < barcode.length(); length++) {
      if (isRepeating(barcode, length)) return length;
    }

    // Some entries are not repeating within the string, so its entire length counts as the
    // repeating sequence.
    return barcode.length();
  }

  private static boolean isRepeating(String barcode, int length) {
    /*
     * Attempts to find a repeating sequence by constructing the barcode string as a "length" number of columns.
     * For example: "?bca??a?c" with a length of 3 will become:
     *
     * [?, b, c]
     * [a, ?, ?]
     * [a, ?, c]
     *
     * As long as all letters in the same column lines up (wildcard '?' is also accepted), we have a repeating pattern.
     * */

    for (int column = 0; column < length; column++) {
      char letter = WILDCARD; // It means that no letter is found yet.

      for (int i = column; i < barcode.length(); i += length) {
        char current = barcode.charAt(i);
        if (current == WILDCARD) continue;

        if (letter == WILDCARD) {
          letter = current;
        } else if (letter != current) {
          return false;
        }
      }
    }

    return true;
  }
}
