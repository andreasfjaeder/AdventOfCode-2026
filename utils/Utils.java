package utils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public final class Utils {
  private Utils() {}

  public static List<String> getInput(String filePath) {
    try {
      return Files.readAllLines(Path.of(filePath));
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
  }
}
