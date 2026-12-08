class Solution {
    public boolean checkPerfectNumber(int num) {
        if(num <= 1){
            return false;
        }
        // int sum = 1;
        // for(int i = 2; i*i <= num; i++){
        //     if(num % i == 0){
        //         int firstFactor = i;
        //         int secondFactor = num / i;
        //         if(firstFactor != secondFactor){
        //             sum = sum + firstFactor + secondFactor;
        //         }
                // if both factor are same
        //         else{
        //             sum += firstFactor;
        //         }
        //     }
        // }
        // return sum == num;
        int i = 1;
        int sum = 0;
        while(i < num){
            if(num % i == 0){
                sum = sum + i;
            }
            i++;
        }
        return sum == num;
    }
}