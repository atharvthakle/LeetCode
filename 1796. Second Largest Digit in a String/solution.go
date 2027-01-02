func secondHighest(s string) int {
    largest, second := -1, -1

    for i := 0; i < len(s); i++ {
        if s[i] < '0' || s[i] > '9' {
            continue
        }

        digit := int(s[i] - '0')

        if digit > largest {
            second = largest
            largest = digit
        } else if digit < largest && digit > second {
            second = digit
        }
    }

    return second
}
