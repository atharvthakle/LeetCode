func toggleLightBulbs(bulbs []int) []int {
    on := make([]bool, 101)

    for _, bulb := range bulbs {
        on[bulb] = !on[bulb]
    }

    result := []int{}

    for i := 1; i <= 100; i++ {
        if on[i] {
            result = append(result, i)
        }
    }

    return result
}
