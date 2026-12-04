/*
 * Scanner:
 * Best for simple text and parsing lines, words, or numbers.
 *
 * BufferedReader:
 * Best for large text files; it is faster, uses a memory buffer,
 * and reads complete lines with readLine().
 *
 * FileInputStream:
 * Best for binary files such as images, PDFs, and audio.
 */
public class ReadingComparison {
  public static void main(String[] args) {
    System.out.println("Scanner: simple text and parsing");
    System.out.println("BufferedReader: large text files");
    System.out.println("FileInputStream: binary files");
  }
}
