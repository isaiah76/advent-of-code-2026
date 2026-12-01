void main() throws IOException {
  var input = Files.readAllLines(Path.of("input.txt"));

  var counts = new HashMap<Long, Integer>();
  for (String line : input) {
    if (line.isBlank())
      continue;

    long id = Long.parseLong(line.trim());
    int curCnt = counts.getOrDefault(id, 0);
    counts.put(id, curCnt + 1);
  }

  var sortedIds = new ArrayList<>(counts.entrySet());
  sortedIds.sort((a, b) -> a.getValue().compareTo(b.getValue()));

  long result = 1;
  for (int i = 0; i < 3; i++) {
    long id = sortedIds.get(i).getKey();
    result *= id;
  }

  IO.println(result);
}
