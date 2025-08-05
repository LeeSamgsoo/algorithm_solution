public class NetworkDFSSolution {
    public int solution(int n, int[][] computers) {
        return calc(n, computers);
    }

    public int calc (int n, int[][] computers) {
        int[] visited = new int[n];
        int netCount = 0;
        for (int i = 0; i < n; i++) {
            if (visited[i] == 0) {
                visited[i] = 1;
                calc2(i, computers, visited);
                netCount++;
            }
        }
        return  netCount;
    }

    public void calc2 (int now, int[][] computers, int[] visited) {
        for (int i = 0; i < computers.length; i++) {
            if (now == i) continue;
            if (computers[now][i] == 1 && visited[i] == 0) {
                visited[i] = 1;
                calc2(i, computers, visited);
            }
        }
    }
}
