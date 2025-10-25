class Demo{
    public static void main(String[] args) {
        String str = "Hello World";
        StringBuffer sb = new StringBuffer(str);
        System.out.println("Original String: " + str);
        System.out.println("StringBuffer: " + sb);

        // Append
        sb.append("!");
        System.out.println("After Append: " + sb);

        // Insert
        sb.insert(5, ",");
        System.out.println("After Insert: " + sb);

        // Delete
        sb.delete(5, 6);
        System.out.println("After Delete: " + sb);

        // Reverse
        sb.reverse();
        System.out.println("After Reverse: " + sb);
    }
}