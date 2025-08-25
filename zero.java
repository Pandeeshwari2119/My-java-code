//problem 14
class zero {
    public static void main(String[] args) {
        Scanner mp = new Scanner(System.in);
        String a = mp.next();
        System.out.println(a.replaceAll("0*$", "").replaceAll("\\.$", ""));
    }
}