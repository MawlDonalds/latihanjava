package com.example.demo;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class basiclogic {

    @GetMapping("/check-even")
    public String checkEven(@RequestParam int number) {
        if (number % 2 == 0) {
            return "genap";
        } else {
            return "ganjil";
        }
    }

    @GetMapping("/fizzbuzz")
    public String fizzbuzz(@RequestParam int number) {
        if (number % 3 == 0 && number % 5 == 0) {
            return "FizzBuzz";
        }
        if (number % 3 == 0) {
            return "Fizz";
        }
        if (number % 5 == 0) {
            return "Buzz";
        }
        return String.valueOf(number);
    }

    @GetMapping("/fizzbuzz/range")
    public List<String> lfizzbuzz(@RequestParam int n) {
        List<String> result = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                result.add("Fizzbuzz");
            } else if (i % 3 == 0) {
                result.add("Fizz");
            } else if (i % 5 == 0) {
                result.add("Buzz");
            } else {
                result.add(String.valueOf(i));
            }
        }
        return result;
    }

    @GetMapping("/prima")
    public String cekPrima(@RequestParam int n) {
        if (n <= 1) {
            return "bukan prima";
        }
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                return "bukan prima";
            }
        }
        return "prima";
    }

    @GetMapping("/prima/range")
    public List<String> rangePrima(@RequestParam int n) {
        List<String> result = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            if (i <= 1) {
                result.add(i + "- bukan Prima");
            } else {
                boolean isPrime = true;
                for (int a = 2; a * a <= i; a++) {
                    if (i % a == 0) {
                        isPrime = false;
                        break;
                    }
                }
                if (isPrime) {
                    result.add(i + "- Prima");
                } else {
                    result.add(i + "- bukan Prima");
                }
            }
        }
        return result;
    }

    @GetMapping("/prima/list")
    public List<Integer> primaRange(@RequestParam int n) {
        List<Integer> result = new ArrayList<>();

        for (int i = 2; i <= n; i++) {
            boolean isPrime = true;
            for (int a = 2; a * a <= i; a++) {
                if (i % a == 0) {
                    isPrime = false;
                    break;
                }
            }
            if (isPrime) {
                result.add(i);
            }
        }
        return result;
    }

    @GetMapping("/reverse")
    public String reverseText(@RequestParam String text) {
        if (text == null || text.isBlank()) {
            return "Text tidak boleh kosong";
        }
        String reverse = new StringBuilder(text.trim()).reverse().toString();
        return reverse;
    }

    @GetMapping("/palidrome")
    public String palidromeText(@RequestParam String text) {
        if (text == null || text.isBlank()) {
            return "Text tidak boleh kosong";
        }
        String clean = text.trim().toLowerCase();
        String reverse = new StringBuilder(clean).reverse().toString();
        if (clean.equals(reverse)) {
            return text + " Palidrome";
        } else {
            return text + " Bukan Palidrome";
        }
    }

    @GetMapping("/gg")
    public List<String> countGanjilGenap(@RequestParam int n) {
        List<String> result = new ArrayList<>();
        int countGenap = 0;
        int countGanjil = 0;

        for (int i = 1; i <= n; i++) {
            if (i % 2 == 0) {
                result.add(i + " genap");
                countGenap++;
            } else {
                result.add(i + " ganjil");
                countGanjil++;
            }
        }
        result.add(
                "jumlah bilangan Genap dari " + n + " adalah " + countGenap + " dan jumlah bilangan ganjil dari " + n
                        + "adalah " + countGanjil);
        return result;
    }
}
