package org.example

class Solution {
    fun isPalindrome(x: Int): Boolean {
        var reversedNumber = 0
        var number = x
        while (number > 0) {
            val digit = number % 10
            reversedNumber = reversedNumber * 10 + digit
            number = number / 10
        }
        return reversedNumber == x
    }
}