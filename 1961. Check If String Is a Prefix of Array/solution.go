func isPrefixString(s string, words []string) bool {
    var prefix string

    for _, word := range words {
        prefix += word

        if prefix == s {
            return true
        }

        if len(prefix) >= len(s) {
            return false
        }
    }

    return false
}
