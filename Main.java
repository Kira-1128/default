class Main {
    public static void main(String[] args){
        int n = 0;

        switch (n) {
            case 1:
                System.out.println("大吉です");
                break;
            case 2:
                System.out.println("吉です");
                break;
            // default処理は、どの値もどのcaseにも合致しない場合の処理
            default:
                System.out.println("狂です");
                break;
        }
    }
}