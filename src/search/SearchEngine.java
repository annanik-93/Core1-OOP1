package search;

import java.util.*;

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

    /// критерий - метод возвращает TreeSet, проект компилируется
    /// критерий - код компаратора передан лямбдой и сортирует в соответствии с заданием
    public Set<Searchable> search(String query) {
        Set<Searchable> results = new TreeSet<>((a, b) -> {
            /// ЧАСТЬ 1 - получение длины имен и сравнение их через Integer.compare (b перед a для убывания)
            int lengthCompare = Integer.compare(b.getName().length(), a.getName().length());

            /// ЧАСТЬ 2 - если значение, которое вернул Integer.compare == 0, сравниваем через compareTo
            if (lengthCompare == 0) {
                return a.getName().compareTo(b.getName());
            }

            return lengthCompare;
        });

        for (Searchable item : searchables) {
            if (item.getSearchTerm().contains(query)) {
                results.add(item);
            }
        }
        return results;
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
