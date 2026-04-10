package search_engine;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

/**
 * Maksym Nikulin
 * 
 * The Search_Engine class is responsible for loading song data,
 * computing inverse document frequency (IDF), and performing
 * search queries using the TF-IDF retrieval model.
 * 
 * Since I have faced memory issues, this class Reads the dataset once to compute IDF values
 * and it Scans the dataset again for each query instead of storing all data in memory
 */

public class Search_Engine {

	//file path to the data
    private String fileName;
    
    //Map for document frequencies
    private Map<String, Integer> documentFrequency;
    
    //Map for inverse document frequencies
    private Map<String, Double> idf;
    
    //Total Number of documents (songs)
    private int totalDocuments;

    
    
    public Search_Engine() {
        documentFrequency = new HashMap<>();
        idf = new HashMap<>();
        totalDocuments = 0;
    }

    public int getTotalDocuments() {
        return totalDocuments;
    }

    public Map<String, Double> getIdf() {
        return idf;
    }

    
    
    /**
     * Loads the dataset and computes document frequency and IDF values.
     * 
     * @param fileName - the path to the TSV file containing song data
     * @throws IOException - if the file cannot be read
     */
    public void loadAndBuildIdf(String fileName) throws IOException {
        this.fileName = fileName;

        BufferedReader reader = new BufferedReader(new FileReader(fileName));
        String line;

        // skip header
        reader.readLine();

        while ((line = reader.readLine()) != null) {
            String[] parts = line.split("\t", 6);

            if (parts.length < 6) {
                continue;
            }

            String title = parts[0].trim();
            String lyrics = parts[5].trim();

            HashSet<String> uniqueTerms = new HashSet<>();

            addUniqueTerms(title, uniqueTerms);
            addUniqueTerms(lyrics, uniqueTerms);

            for (String term : uniqueTerms) {
                documentFrequency.put(term, documentFrequency.getOrDefault(term, 0) + 1);
            }

            totalDocuments++;
        }

        reader.close();
        buildIdf();
    }

    
    /**
     * Computes IDF values for all terms using the formula:
     * IDF(term) = totalDocuments / number of documents with term
     */
    private void buildIdf() {
        idf.clear();

        for (String term : documentFrequency.keySet()) {
            int docsContainingTerm = documentFrequency.get(term);
            if (docsContainingTerm > 0) {
                double value = (double) totalDocuments / docsContainingTerm;
                idf.put(term, value);
            }
        }
    }

    
    /**
     * @param text - the input text (title or lyrics)
     * @param uniqueTerms -  stores unique terms
     */
    private void addUniqueTerms(String text, Set<String> uniqueTerms) {
        if (text == null || text.isEmpty()) {
            return;
        }

        text = normalize(text);
        String[] parts = text.split("\\s+");

        for (String part : parts) {
            if (!part.isEmpty()) {
                uniqueTerms.add(part);
            }
        }
    }

    /**
     * Normalizes text by converting to lowercase and removing punctuation.
     *
     * @param text the input text
     * @return cleaned and normalized text
     */
    private String normalize(String text) {
        text = text.toLowerCase();
        text = text.replaceAll("[^a-z0-9 ]", " ");
        return text;
    }

    
    public ArrayList<Search_Results> search(String query) throws IOException {
        return searchTop(query, 5);
    }

    
    
    /**
     * @param query - the search query entered by a user
     * @param topN - number of results to return
     * @return - list of top searches
     * @throws IOException id file can't be read
     */
    public ArrayList<Search_Results> searchTop(String query, int topN) throws IOException {
        ArrayList<String> queryTerms = tokenize(query);

        if (queryTerms.isEmpty()) {
            return new ArrayList<>();
        }

        Set<String> querySet = new HashSet<>(queryTerms);

        PriorityQueue<Search_Results> topResults = new PriorityQueue<>();

        BufferedReader reader = new BufferedReader(new FileReader(fileName));
        String line;

        // skip header
        reader.readLine();

        int songId = 0;

        while ((line = reader.readLine()) != null) {
            String[] parts = line.split("\t", 6);

            if (parts.length < 6) {
                continue;
            }

            String title = parts[0].trim();
            String tag = parts[1].trim();
            String artist = parts[2].trim();

            int year = 0;
            long views = 0;

            try {
                year = Integer.parseInt(parts[3].trim());
            } catch (NumberFormatException e) {
                year = 0;
            }

            try {
                views = Long.parseLong(parts[4].trim());
            } catch (NumberFormatException e) {
                views = 0;
            }

            String lyrics = parts[5].trim();

            double score = computeScore(title, lyrics, querySet);

            if (score > 0) {
                Songs song = new Songs(songId, title, tag, artist, year, views, "");
                Search_Results result = new Search_Results(song, score);

                if (topResults.size() < topN) {
                    topResults.offer(result);
                } else if (result.getScore() > topResults.peek().getScore()) {
                    topResults.poll();
                    topResults.offer(result);
                }
            }

            songId++;
        }

        reader.close();

        ArrayList<Search_Results> results = new ArrayList<>(topResults);
        Collections.sort(results, Collections.reverseOrder());
        return results;
    }

    
    /**
     * Computes the TF-IDF score for a song given a query.
     *
     * @param title song title
     * @param lyrics song lyrics
     * @param querySet set of query terms
     * @return computed relevance score
     */
    private double computeScore(String title, String lyrics, Set<String> querySet) {
        Map<String, Integer> titleCounts = countMatchingTerms(title, querySet);
        Map<String, Integer> lyricCounts = countMatchingTerms(lyrics, querySet);

        double score = 0.0;

        for (String term : querySet) {
            int titleTf = titleCounts.getOrDefault(term, 0);
            int lyricTf = lyricCounts.getOrDefault(term, 0);
            double termIdf = idf.getOrDefault(term, 0.0);

            score += (2.5 * titleTf * termIdf);
            score += (1.0 * lyricTf * termIdf);
        }

        return score;
    }

    private Map<String, Integer> countMatchingTerms(String text, Set<String> querySet) {
        Map<String, Integer> counts = new HashMap<>();

        if (text == null || text.isEmpty()) {
            return counts;
        }

        text = normalize(text);
        String[] parts = text.split("\\s+");

        for (String part : parts) {
            if (querySet.contains(part)) {
                counts.put(part, counts.getOrDefault(part, 0) + 1);
            }
        }

        return counts;
    }

    
    /**
     * Counts occurrences of query terms in text.
     *
     * @param text input text
     * @param querySet set of query terms
     * @return map of term counts
     */
    private ArrayList<String> tokenize(String text) {
        ArrayList<String> result = new ArrayList<>();

        if (text == null || text.isEmpty()) {
            return result;
        }

        text = normalize(text);
        String[] parts = text.split("\\s+");

        for (String part : parts) {
            if (!part.isEmpty()) {
                result.add(part);
            }
        }

        return result;
    }
}