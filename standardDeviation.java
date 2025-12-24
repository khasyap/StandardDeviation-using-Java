 public static double standardDeviation(List<Integer> arr) { 
        int N = arr.size(); 
        double average = 0; 

        for (int i = 0; i < N; ++i) { 
            average += arr.get(i); 
        } 
        average /= N; 

        double sumOfSquares = 0; 
        for (int i = 0; i < N; ++i) { 
            sumOfSquares += Math.pow(arr.get(i) - average, 2); 
        } 

        double variance = sumOfSquares / N; 
        return Math.sqrt(variance); 
    }
