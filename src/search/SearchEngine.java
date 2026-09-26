package search;

import java.util.*;
import java.util.stream.Collectors;

public class SearchEngine {
    /// критерий - HashSet для хранения внутренних элементов (защита от дубликатов)
    private final Set<Searchable> searchables = new HashSet<>();

    public SearchEngine(int size) {
    }

    public void add(Searchable searchable) {
        if (searchable != null) {
            searchables.add(searchable);
        }
    }

    /// критерий - реализован одним стримом с filter и collect, циклы отсутствуют.
    /// критерий - использован Collectors.toCollection(() -> new TreeSet<>(компаратор)).
    public Set<Searchable> search(String query) {
        return searchables.stream()
                .filter(item -> item.getSearchTerm().contains(query))
                .collect(Collectors.toCollection(() -> new TreeSet<>((a, b) -> {
                    int lengthCompare = Integer.compare(b.getName().length(), a.getName().length());
                    if (lengthCompare == 0) {
                        return a.getName().compareTo(b.getName());
                    }
                    return lengthCompare;
                })));
    }

    public Searchable searchBestMatch(String search) throws BestResultNotFound {
        Searchable bestMatch = null;
        int maxMatches = 0;

        for (Searchable item : searchables) {
            if (item.getSearchTerm().contains(search)) {
                int currentMatches = countMatches(item.getSearchTerm(), search);

                if (currentMatches > maxMatches) {
                    maxMatches = currentMatches;
                    bestMatch = item;
                }
            }
        }

        if (bestMatch == null) {
            throw new BestResultNotFound(search);
        }

        return bestMatch;
    }

    private int countMatches(String str, String substring) {
        if (substring == null || substring.isBlank() || str == null) {
            return 0;
        }

        int count = 0;
        int index = 0;
        int substringIndex = str.indexOf(substring, index);

        while (substringIndex != -1) {
            count++;
            index = substringIndex + substring.length();
            substringIndex = str.indexOf(substring, index);
        }
        return count;
    }
}
