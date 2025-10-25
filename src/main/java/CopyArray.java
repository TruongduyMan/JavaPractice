public class CopyArray {
    public static void arraycopy(Object src, int srcPos, Object des, int desPos, int length){}

    public static void main(String[] args) {
        char[] copyFrom = {'F', 'P', 'T', 's', 'o', 'f', 't', 'w', 'a', 'r', 'e',
                'A', 'c', 'a', 'd', 'e', 'm', 'y'};

        char[] arrCopy = new char[10];

        System.arraycopy(copyFrom, 3, arrCopy, 0, 8);
        System.out.println(String.valueOf(arrCopy));
    }
}
