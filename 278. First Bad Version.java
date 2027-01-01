class VersionControl {

    int bad = 4;

    boolean isBadVersion(int version) {
        return version >= bad;
    }
}

public class Main extends VersionControl {

    public int firstBadVersion(int n) {

        int left = 1;
        int right = n;

        while (left < right) {

            int mid = left + (right - left) / 2;

            if (isBadVersion(mid)) {
                right = mid;
            } 
            else {
                left = mid + 1;
            }
        }

        return left;
    }

    public static void main(String[] args) {

        Main obj = new Main();

        int n = 5;

        System.out.println(obj.firstBadVersion(n));
    }
}
