from collections import deque

class Solution:
    def sortItems(self, n: int, m: int, group: list[int], beforeItems: list[list[int]]) -> list[int]:
        for i in range(n):
            if group[i] == -1:
                group[i] = m
                m += 1

        groupGraph = [[] for _ in range(m)]
        itemGraph = [[] for _ in range(n)]

        groupIndegree = [0] * m
        itemIndegree = [0] * n

        for i in range(n):
            for prev in beforeItems[i]:
                if group[prev] == group[i]:
                    itemGraph[prev].append(i)
                    itemIndegree[i] += 1
                else:
                    groupGraph[group[prev]].append(group[i])
                    groupIndegree[group[i]] += 1

        def topoSort(graph, indegree, size):
            queue = deque(i for i in range(size) if indegree[i] == 0)
            order = []

            while queue:
                node = queue.popleft()
                order.append(node)

                for nei in graph[node]:
                    indegree[nei] -= 1
                    if indegree[nei] == 0:
                        queue.append(nei)

            return order if len(order) == size else []

        groupOrder = topoSort(groupGraph, groupIndegree, m)
        if not groupOrder:
            return []

        itemOrder = topoSort(itemGraph, itemIndegree, n)
        if not itemOrder:
            return []

        groupedItems = [[] for _ in range(m)]

        for item in itemOrder:
            groupedItems[group[item]].append(item)

        result = []

        for g in groupOrder:
            result.extend(groupedItems[g])

        return result
