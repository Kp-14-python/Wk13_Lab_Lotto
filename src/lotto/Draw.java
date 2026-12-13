package lotto;

import java.security.SecureRandom;
import java.util.TreeSet;
import java.util.stream.Collectors;

record Draw(int minimum, int maximum, int quantity) {
    Draw {
        if (minimum < 0 || maximum < 0 || minimum > 100 || maximum > 100)
            throw new IllegalArgumentException("Minimum and maximum must be between 0 and 100.");
        if (minimum > maximum)
            throw new IllegalArgumentException("Minimum cannot exceed maximum.");
        if (quantity < 1 || quantity > maximum - minimum + 1)
            throw new IllegalArgumentException("Quantity must be between 1 and " + (maximum - minimum + 1) + ".");
    }

    static Draw parse(String low, String high, String count) {
        try {
            return new Draw(Integer.parseInt(low.trim()), Integer.parseInt(high.trim()), Integer.parseInt(count.trim()));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Enter a whole number in each field.");
        }
    }

    String generate() {
        SecureRandom random = new SecureRandom();
        TreeSet<Integer> numbers = new TreeSet<>();
        while (numbers.size() < quantity)
            numbers.add(minimum + random.nextInt(maximum - minimum + 1));
        return numbers.stream().map(String::valueOf).collect(Collectors.joining(", "));
    }
}
