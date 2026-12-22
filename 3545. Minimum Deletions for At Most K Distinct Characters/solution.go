func minDeletion(s string, k int) int {
    freq := make([]int, 26)

    for i := 0; i < len(s); i++ {
        freq[s[i]-'a']++
    }

    sort.Ints(freq)

    deletions := 0
    distinct := 0

    for i := 25; i >= 0; i-- {
        if freq[i] == 0 {
            continue
        }

        distinct++
        if distinct > k {
            deletions += freq[i]
        }
    }

    return deletions
}
