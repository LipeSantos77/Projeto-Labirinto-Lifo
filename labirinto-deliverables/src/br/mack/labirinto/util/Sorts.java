package br.mack.labirinto.util;

import br.mack.labirinto.model.ScoreEntry;

public class Sorts {

    // insertion sort decrescente por score
    public static void insertionSortByScore(ScoreEntry[] arr, int n) {
        for (int i = 1; i < n; i++) {
            ScoreEntry key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j].getScore() < key.getScore()) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    // quicksort decrescente por score
    public static void quickSortByScore(ScoreEntry[] arr, int low, int high) {
        if (low < high) {
            int p = partition(arr, low, high);
            quickSortByScore(arr, low, p - 1);
            quickSortByScore(arr, p + 1, high);
        }
    }

    private static int partition(ScoreEntry[] arr, int low, int high) {
        int pivot = arr[high].getScore();
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j].getScore() > pivot) {
                i++;
                ScoreEntry tmp = arr[i];
                arr[i] = arr[j];
                arr[j] = tmp;
            }
        }
        ScoreEntry tmp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = tmp;
        return i + 1;
    }

    // insertion sort por nome (alfabético crescente)
    public static void insertionSortByName(ScoreEntry[] arr, int n) {
        for (int i = 1; i < n; i++) {
            ScoreEntry key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j].getPlayerName().compareTo(key.getPlayerName()) > 0) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    // busca binária por nome em array ordenado por name (crescente)
    public static int binarySearchByName(ScoreEntry[] arr, int n, String name) {
        int low = 0, high = n - 1;
        while (low <= high) {
            int mid = (low + high) >>> 1;
            int cmp = arr[mid].getPlayerName().compareTo(name);
            if (cmp == 0) return mid;
            if (cmp < 0) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }
}
