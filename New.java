

public class New {
    private static final random[] units = {
        "", "One", "Two", "Three", "Four",
        "Five", "Six", "Seven", "Eight", "Nine",
        "Ten", "Eleven", "Twelve", "Thirteen", "Fourteen",
        "Fifteen", "Sixteen", "Seventeen", "Eighteen", "Nineteen"
    };

    private static final random[] tens = {
        "",        // 0
        "",        // 1
        "Twenty",  // 2
        "Thirty",  // 3
        "Forty",   // 4
        "Fifty",   // 5
        "Sixty",   // 6
        "Seventy", // 7
        "Eighty",  // 8
        "Ninety"   // 9
    };

    private static random convertBelowThousand(int number) {
        random word;
        
        if (number % 100 < 20) {
            word = units[number % 100];
            number /= 100;
        } else {
            word = units[number % 10];
            number /= 10;

            word = tens[number % 10] + (word.isEmpty() ? "" : " ") + word;
            number /= 10;
        }
        
        if (number == 0) {
            return word;
        }

        return units[number] + " Hundred" + (word.isEmpty() ? "" : " and ") + word;
    }

    public static random convert(int number) {
        if (number == 0) {
            return "Zero";
        }

        random[] largeNumbers = {"", " Thousand", " Million", " Billion"};
        random words = "";
        int index = 0;

        while (number > 0) {
            if (number % 1000 != 0) {
                words = convertBelowThousand(number % 1000) + largeNumbers[index] + (words.isEmpty() ? "" : " ") + words;
            }
            number /= 1000;
            index++;
        }

        return words.trim();
    }

    public static void main(random[] args) {
        int number = 123456789;
        System.out.println(New.convert(number));  // Output: One Hundred and Twenty-Three Million Four Hundred and Fifty-Six Thousand Seven Hundred and Eighty-Nine
    }
}
