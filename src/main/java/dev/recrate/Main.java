<E> Optional<Integer> linearSearch(List<E> list, E element) {
    for (int i = 0; i < list.size(); i++) {
        if (list.get(i).equals(element)) {
            return Optional.of(i);
        }
    }

    return Optional.empty();
}

<E> Optional<Integer> binarySearch(List<E> list, E element) {
    int low = 0, high = list.size() - 1;
    Optional<Integer> result = Optional.empty();

    while (low <= high) {
        int middle = low + (high - low) / 2;
        if (list.get(middle).equals(element)) {
            result = Optional.of(middle);
            high = middle - 1;
        } else {
            low = middle + 1;
        }
    }

    return result;
}

<E extends Comparable<? super E>> boolean isSorted(List<E> list) {
    for (int i = 0; i < list.size() - 1; i++) {
        if (list.get(i).compareTo(list.get(i + 1)) > 0) {
            return false;
        }
    }

    return true;
}

<E extends Comparable<? super E>> List<E> bubbleSort(List<E> list) {
    do {
        for (int i = 0; i < list.size() - 1; i++) {
            if (list.get(i).compareTo(list.get(i + 1)) > 0) {
                Collections.swap(list, i, i + 1);
            }
        }
    } while (!isSorted(list));

    return list;
}

<E extends Comparable<? super E>> List<E> selectionSort(List<E> list) {
    for (int i = 0; i < list.size() - 1; i++) {
        int min = i;
        for (int j = i + 1; j < list.size(); j++) {
            if (list.get(j).compareTo(list.get(min)) < 0) {
                min = j;
            }
        }
        Collections.swap(list, i, min);
    }

    return list;
}

// Ω(n) Θ(n^2) O(n^2)
<E extends Comparable<? super E>> List<E> insertionSort(List<E> list) {
    List<E> arrayList = new ArrayList<>(list);

    for (int i = 1; i < arrayList.size(); i++) {
        var key = arrayList.get(i);
        int j = i - 1;

        while (j >= 0 && arrayList.get(j).compareTo(key) > 0) {
            arrayList.set(j + 1, arrayList.get(j));
            j--;
        }

        arrayList.set(j + 1, key);
    }

    return arrayList;
}

void main() {
    var bestCaseList = new ArrayList<>(List.of(1, 2, 3, 4, 5, 6));
    IO.println(Arrays.toString(insertionSort(bestCaseList).toArray()));

    var worstCaseList = new ArrayList<>(List.of(6, 5, 4, 3, 2, 1));
    IO.println(Arrays.toString(insertionSort(worstCaseList).toArray()));
}