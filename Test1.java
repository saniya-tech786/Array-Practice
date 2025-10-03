class Test1 {
    public static void main(String[] args) {
        int[] arr={10,15,18,20};
        System.out.println("The number of length: "+arr.length);
        for(int i=0;i<arr.length;i++) {
            System.out.println("Number of Department "+ (i+1) + ":"+arr[i]);
        }
    }
}