
package com.shahbazdeedar555.sindhipoetickeyboard;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SmartEnglishPrediction {

    private SmartEnglishPrediction() {
    }

    // =====================================
    // MAIN PREDICTION SYSTEM
    // =====================================

    public static List<String> getSuggestions(String text) {

        List<String> suggestions = new ArrayList<>();

        if (text == null || text.trim().isEmpty()) {
            return suggestions;
        }

        boolean hasTrailingSpace =
                Character.isWhitespace(text.charAt(text.length() - 1));

        String cleaned = text.trim();
        String[] words = cleaned.split("\\s+");

        String current =
                words[words.length - 1].toLowerCase(Locale.ROOT);

        String previous = "";

        if (words.length > 1) {
            previous = words[words.length - 2]
                    .toLowerCase(Locale.ROOT);
        }

        // SUBJECT AND WORD PREDICTIONS

        if (!hasTrailingSpace) {

            switch (current) {

                case "i":
                    add(suggestions, "I'm", "I've", "I'll");
                    break;

                case "you":
                    add(suggestions, "you're", "you've", "you'll");
                    break;

                case "we":
                    add(suggestions, "we're", "we've", "we'll");
                    break;

                case "they":
                    add(suggestions, "they're", "they've", "they'll");
                    break;

                case "he":
                    add(suggestions, "he's", "he'll", "he'd");
                    break;

                case "she":
                    add(suggestions, "she's", "she'll", "she'd");
                    break;

                case "it":
                    add(suggestions, "it's", "it'll", "it is");
                    break;

                default:
                    addContractionSuggestions(suggestions, current);

                    if (suggestions.isEmpty()) {
                        addWordCompletions(suggestions, current);
                    }
                    break;
            }

        }

        // NEXT WORD PREDICTIONS

        else {

            // OBJECT PRONOUN PREDICTION

            if (isObjectTakingVerb(current)) {

                addObjectPronounSuggestions(suggestions);

            }

            // OBJECT PRONOUNS AFTER PREPOSITIONS

            else if (isObjectPreposition(current)) {

                addObjectPronounSuggestions(suggestions);

            }

            else {

                switch (current) {

                    case "i":
                        add(suggestions, "am", "have", "can");
                        break;

                    case "you":
                    case "we":
                    case "they":
                        add(suggestions, "are", "have", "can");
                        break;

                    case "he":
                    case "she":
                    case "it":
                        add(suggestions, "is", "has", "can");
                        break;

                    case "am":
                        add(suggestions, "happy", "fine", "ready");
                        break;

                    case "is":
                        add(suggestions, "good", "beautiful", "ready");
                        break;

                    case "are":
                        add(suggestions, "you", "we", "they");
                        break;

                    case "have":
                        add(suggestions, "a", "to", "been");
                        break;

                    case "has":
                        add(suggestions, "a", "been", "to");
                        break;

                    case "can":
                        add(suggestions, "do", "go", "help");
                        break;

                    case "will":
                        add(suggestions, "be", "go", "do");
                        break;

                    case "do":
                        add(suggestions, "you", "not", "it");
                        break;

                    case "the":
                        add(suggestions, "book", "boy", "girl");
                        break;

                    case "my":
                        add(suggestions, "name", "book", "friend");
                        break;

                    case "good":
                        add(suggestions, "morning", "boy", "girl");
                        break;

                    // AM / HAVE / WILL CONTRACTIONS

                    case "i'm":
                        add(suggestions, "happy", "fine", "ready");
                        break;

                    case "i've":
                    case "we've":
                    case "they've":
                    case "you've":
                        add(suggestions, "been", "got", "seen");
                        break;

                    case "i'll":
                    case "you'll":
                    case "we'll":
                    case "they'll":
                    case "he'll":
                    case "she'll":
                    case "it'll":
                        add(suggestions, "be", "go", "help");
                        break;

                    case "i'd":
                        add(suggestions, "like", "love", "rather");
                        break;

                    case "you'd":
                    case "he'd":
                    case "she'd":
                    case "we'd":
                    case "they'd":
                        add(suggestions, "better", "like", "have");
                        break;

                    // IS / ARE CONTRACTIONS

                    case "you're":
                        add(suggestions, "right", "good", "welcome");
                        break;

                    case "we're":
                    case "they're":
                        add(suggestions, "ready", "happy", "going");
                        break;

                    case "he's":
                    case "she's":
                    case "it's":
                        add(suggestions, "good", "nice", "beautiful");
                        break;

                    // NEGATIVE CONTRACTIONS

                    case "isn't":
                        add(suggestions, "it", "that", "he");
                        break;

                    case "aren't":
                        add(suggestions, "you", "they", "we");
                        break;

                    case "don't":
                        add(suggestions, "know", "worry", "go");
                        break;

                    case "doesn't":
                        add(suggestions, "know", "work", "matter");
                        break;

                    case "didn't":
                        add(suggestions, "know", "go", "see");
                        break;

                    case "can't":
                        add(suggestions, "do", "go", "help");
                        break;

                    case "won't":
                        add(suggestions, "go", "come", "do");
                        break;

                    default:
                        break;
                }
            }
        }

        return suggestions;
    }

    // =====================================
    // OBJECT-TAKING VERBS
    // =====================================

    private static boolean isObjectTakingVerb(String word) {

        switch (word) {

            case "like":
            case "likes":
            case "liked":

            case "love":
            case "loves":
            case "loved":

            case "hate":
            case "hates":
            case "hated":

            case "help":
            case "helps":
            case "helped":

            case "know":
            case "knows":
            case "knew":

            case "see":
            case "sees":
            case "saw":

            case "want":
            case "wants":
            case "wanted":

            case "need":
            case "needs":
            case "needed":

            case "call":
            case "calls":
            case "called":

            case "ask":
            case "asks":
            case "asked":

            case "tell":
            case "tells":
            case "told":

            case "meet":
            case "meets":
            case "met":

            case "thank":
            case "thanks":
            case "thanked":

            case "understand":
            case "understands":
            case "understood":

            case "hear":
            case "hears":
            case "heard":

            case "watch":
            case "watches":
            case "watched":

            case "find":
            case "finds":
            case "found":

            case "teach":
            case "teaches":
            case "taught":

            case "give":
            case "gives":
            case "gave":
            case "given":

            case "show":
            case "shows":
            case "showed":

            case "invite":
            case "invites":
            case "invited":

            case "respect":
            case "respects":
            case "respected":

            case "trust":
            case "trusts":
            case "trusted":

            case "miss":
            case "misses":
            case "missed":

            case "remember":
            case "remembers":
            case "remembered":

            case "forgive":
            case "forgives":
            case "forgave":
            case "forgiven":

            case "support":
            case "supports":
            case "supported":

            case "follow":
            case "follows":
            case "followed":

            case "choose":
            case "chooses":
            case "chose":
            case "chosen":

            case "believe":
            case "believes":
            case "believed":

            case "enjoy":
            case "enjoys":
            case "enjoyed":

            case "admire":
            case "admires":
            case "admired":

            case "prefer":
            case "prefers":
            case "preferred":

            case "visit":
            case "visits":
            case "visited":

                return true;

            default:
                return false;
        }
    }

    // =====================================
    // OBJECT PRONOUNS AFTER PREPOSITIONS
    // =====================================

    private static boolean isObjectPreposition(String word) {

        switch (word) {

            case "to":
            case "for":
            case "with":
            case "from":
            case "about":
            case "between":
            case "beside":
            case "behind":
            case "near":
            case "without":
            case "among":
            case "against":
            case "at":
            case "of":
            case "on":
            case "by":
            case "before":
            case "after":
            case "through":
            case "around":
            case "toward":
            case "inside":
            case "outside":

                return true;

            default:
                return false;
        }
    }

    // =====================================
    // OBJECT PRONOUN SUGGESTIONS
    // =====================================

    private static void addObjectPronounSuggestions(
            List<String> suggestions) {

        add(
                suggestions,
                "you",
                "him",
                "her"
        );

        // The existing suggestion bar displays
        // a maximum of three suggestions.
        // Other object pronouns are:
        // me, it, us, them.
    }

    // =====================================
    // CONTRACTION PREDICTIONS
    // =====================================

    private static void addContractionSuggestions(
            List<String> suggestions,
            String prefix) {

        String[] contractions = {

                "I'm", "I've", "I'll", "I'd",

                "you're", "you've", "you'll", "you'd",

                "we're", "we've", "we'll", "we'd",

                "they're", "they've", "they'll", "they'd",

                "he's", "he'll", "he'd",

                "she's", "she'll", "she'd",

                "it's", "it'll",

                "isn't", "aren't", "wasn't", "weren't",

                "haven't", "hasn't", "hadn't",

                "don't", "doesn't", "didn't",

                "can't", "couldn't", "won't",
                "wouldn't", "shouldn't", "mustn't",

                "that's", "there's", "what's",
                "who's", "where's", "when's", "how's",

                "whoever's", "whichever's"
        };

        for (String contraction : contractions) {

            if (contraction.toLowerCase(Locale.ROOT)
                    .startsWith(prefix)
                    && !contraction.equalsIgnoreCase(prefix)) {

                add(suggestions, contraction);
            }

            if (suggestions.size() >= 3) {
                return;
            }
        }
    }

    // =====================================
    // ADD SUGGESTIONS
    // =====================================

    private static void add(
            List<String> list,
            String... values) {

        for (String value : values) {

            if (!containsIgnoreCase(list, value)
                    && list.size() < 3) {

                list.add(value);
            }
        }
    }

    private static boolean containsIgnoreCase(
            List<String> list,
            String value) {

        for (String item : list) {

            if (item.equalsIgnoreCase(value)) {
                return true;
            }
        }

        return false;
    }

    // =====================================
    // ENGLISH WORD DATABASE
    // =====================================

    private static final String[] COMMON_WORDS = {

        "about", "above", "after", "again", "against",
        "all", "always", "also", "am", "among",
        "an", "and", "another", "any", "are",
        "around", "as", "ask", "at", "away",

        "back", "bad", "beautiful", "beauty",
        "because", "become", "been", "before",
        "begin", "best", "better", "between",
        "big", "book", "boy", "bring", "brother",
        "but", "buy", "by",

        "call", "came", "can", "cannot", "care",
        "carry", "change", "child", "children",
        "class", "clean", "come", "common",
        "could", "country", "correct",

        "day", "did", "different", "do", "does",
        "doing", "done", "down", "during",

        "each", "early", "easy", "eat", "education",
        "end", "enough", "every", "example",
        "excellent", "experience",

        "face", "family", "far", "fast", "father",
        "feel", "few", "find", "fine", "first",
        "follow", "for", "friend", "friends",
        "from", "full",

        "game", "gave", "get", "girl", "give",
        "go", "going", "good", "great", "green",
        "group", "grow",

        "happy", "hard", "has", "have", "he",
        "head", "hear", "help", "her", "here",
        "high", "him", "his", "home", "hope",
        "house", "how",

        "i", "if", "important", "in", "into",
        "is", "it", "its",

        "just", "keep", "kind", "know",

        "large", "last", "learn", "leave", "left",
        "let", "life", "like", "little", "live",
        "long", "look", "love",

        "made", "make", "man", "many", "may",
        "me", "mean", "meet", "might", "more",
        "morning", "most", "mother", "much",
        "must", "my",

        "name", "near", "need", "never", "new",
        "next", "nice", "night", "not", "now",

        "of", "off", "often", "old", "on",
        "once", "one", "only", "open", "or",
        "other", "our", "out", "over",

        "people", "place", "play", "please",
        "point", "put",

        "question", "quick", "quite",

        "read", "really", "right", "run",

        "said", "same", "school", "see", "seem",
        "sentence", "she", "should", "show",
        "small", "so", "some", "something",
        "sometimes", "speak", "start", "still",
        "student", "study", "such",

        "take", "talk", "teacher", "tell", "than",
        "thank", "thanks", "that", "the", "their",
        "them", "then", "there", "these", "they",
        "thing", "think", "this", "those", "three",
        "through", "time", "to", "today", "together",
        "too", "try",

        "under", "understand", "until", "up", "us",
        "use",

        "very", "visit",

        "want", "was", "watch", "way", "we",
        "well", "were", "what", "when", "where",
        "which", "while", "who", "why", "will",
        "with", "without", "word", "work", "world",
        "write",

        "yes", "yet", "you", "young", "your"
    };

    // =====================================
    // WORD COMPLETION + SPELLING CORRECTION
    // =====================================

    private static void addWordCompletions(
            List<String> suggestions,
            String prefix) {

        if (prefix.isEmpty()) {
            return;
        }

        // FIRST: NORMAL WORD COMPLETION

        for (String word : COMMON_WORDS) {

            if (word.startsWith(prefix)
                    && !word.equalsIgnoreCase(prefix)) {

                add(suggestions, word);
            }

            if (suggestions.size() >= 3) {
                return;
            }
        }

        // SECOND: SPELLING CORRECTION

        if (suggestions.isEmpty() && prefix.length() >= 3) {

            addSpellingCorrections(suggestions, prefix);
        }
    }

    // =====================================
    // SPELLING CORRECTION ENGINE
    // =====================================

    private static void addSpellingCorrections(
            List<String> suggestions,
            String typedWord) {

        List<String> candidates = new ArrayList<>();
        List<Integer> distances = new ArrayList<>();

        for (String word : COMMON_WORDS) {

            if (word.equalsIgnoreCase(typedWord)) {
                continue;
            }

            if (Math.abs(word.length() - typedWord.length()) > 2) {
                continue;
            }

            int distance = editDistance(typedWord, word);

            if (distance <= 2) {

                int position = 0;

                while (position < distances.size()
                        && distances.get(position) <= distance) {
                    position++;
                }

                candidates.add(position, word);
                distances.add(position, distance);

                if (candidates.size() > 3) {
                    candidates.remove(3);
                    distances.remove(3);
                }
            }
        }

        for (String candidate : candidates) {
            add(suggestions, candidate);
        }
    }

    // =====================================
    // LEVENSHTEIN EDIT DISTANCE
    // =====================================

    private static int editDistance(
            String first,
            String second) {

        int m = first.length();
        int n = second.length();

        int[][] dp = new int[m + 1][n + 1];

        for (int i = 0; i <= m; i++) {
            dp[i][0] = i;
        }

        for (int j = 0; j <= n; j++) {
            dp[0][j] = j;
        }

        for (int i = 1; i <= m; i++) {

            for (int j = 1; j <= n; j++) {

                int cost = first.charAt(i - 1)
                        == second.charAt(j - 1) ? 0 : 1;

                int deletion = dp[i - 1][j] + 1;
                int insertion = dp[i][j - 1] + 1;
                int substitution = dp[i - 1][j - 1] + cost;

                dp[i][j] = Math.min(
                        Math.min(deletion, insertion),
                        substitution);
            }
        }

        return dp[m][n];
    }

    // =====================================
    // PERSONAL DICTIONARY INTEGRATION
    // =====================================

    public static List<String> getSuggestions(
            String text,
            PersonalDictionary dictionary) {

        List<String> results = new ArrayList<>();

        results.addAll(getSuggestions(text));

        if (text != null && !text.isEmpty()
                && !Character.isWhitespace(
                        text.charAt(text.length() - 1))
                && dictionary != null) {

            String trimmed = text.trim();
            int lastSpace = trimmed.lastIndexOf(' ');

            String prefix = trimmed.substring(lastSpace + 1);

            if (!prefix.isEmpty()) {

                List<String> learned =
                        dictionary.getSuggestions(
                                prefix,
                                PersonalDictionary.ENGLISH,
                                3);

                for (String word : learned) {

                    if (!containsIgnoreCase(results, word)
                            && results.size() < 3) {

                        results.add(word);
                    }
                }
            }
        }

        return results;
    }

    
private static final String[] COMMON_WORDS = {

    // 1. Pronouns (20)
    "i", "you", "he", "she", "it", "we", "they",
    "me", "him", "her", "us", "them", "my", "your",
    "his", "our", "their", "this", "that", "these",

    // 2. Conversation words (20)
    "a", "an", "the", "and", "but", "or", "if",
    "because", "so", "not", "yes", "no", "please",
    "thanks", "sorry", "okay", "what", "who", "where", "when",

    // 3. Helping and modal verbs (20)
    "am", "is", "are", "was", "were", "be", "been",
    "being", "have", "has", "had", "do", "does", "did",
    "can", "could", "will", "would", "should", "must",

    // 4. Everyday action verbs (20)
    "go", "come", "get", "give", "take", "make", "put",
    "keep", "bring", "send", "leave", "stay", "move",
    "walk", "run", "sit", "stand", "wait", "stop", "start",

    // 5. Communication and learning (20)
    "say", "tell", "speak", "talk", "ask", "answer",
    "know", "think", "understand", "learn", "teach",
    "read", "write", "listen", "hear", "see", "look",
    "watch", "show", "explain",

    // 6. Daily activities (20)
    "eat", "drink", "cook", "buy", "sell", "pay", "use",
    "open", "close", "help", "work", "play", "study",
    "try", "find", "need", "want", "like", "love", "feel",

    // 7. Common adjectives (20)
    "good", "bad", "big", "small", "new", "old", "young",
    "beautiful", "happy", "sad", "angry", "tired", "busy",
    "free", "easy", "hard", "fast", "slow", "important", "ready",

    // 8. Time and places (20)
    "time", "day", "night", "morning", "evening", "today",
    "tomorrow", "yesterday", "now", "then", "here", "there",
    "home", "school", "office", "house", "room", "place",
    "people", "family",

    // 9. Common nouns (20)
    "man", "woman", "child", "friend", "teacher", "student",
    "person", "name", "phone", "money", "food", "water",
    "tea", "bread", "book", "pen", "car", "bus", "door", "way",

    // 10. Useful conversational words (20)
    "always", "never", "sometimes", "often", "very", "really",
    "just", "only", "also", "again", "already", "maybe",
    "almost", "more", "most", "much", "many", "some", "any", "all"
};

}
