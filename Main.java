import java.io.*;
import java.math.BigInteger;
import java.util.*;

public class Main {

    static class Point {
        BigInteger x;
        BigInteger y;

        Point(BigInteger x, BigInteger y) {
            this.x = x;
            this.y = y;
        }
    }

    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(new FileReader("input.json"));
        String line;

        int k = 0;
        ArrayList<Point> points = new ArrayList<>();

        while ((line = br.readLine()) != null) {
            line = line.trim();

            if (line.contains("\"k\"")) {
                k = Integer.parseInt(line.split(":")[1].replace(",", "").trim());
            }

            if (line.matches("\"\\d+\"\\s*:\\s*\\{")) {

                String key = line.split("\"")[1];
                BigInteger x = new BigInteger(key);

                line = br.readLine().trim();
                int base = Integer.parseInt(line.split(":")[1]
                        .replace("\"", "")
                        .replace(",", "")
                        .trim());

                line = br.readLine().trim();
                String value = line.split(":")[1]
                        .replace("\"", "")
                        .replace(",", "")
                        .trim();

                BigInteger y = new BigInteger(value, base);

                points.add(new Point(x, y));

                if (points.size() == k)
                    break;
            }
        }

        br.close();

        BigInteger constant = lagrangeAtZero(points);
        System.out.println("Constant term: " + constant);
    }

    static BigInteger lagrangeAtZero(ArrayList<Point> points) {

        BigInteger result = BigInteger.ZERO;
        int k = points.size();

        for (int i = 0; i < k; i++) {

            BigInteger numerator = BigInteger.ONE;
            BigInteger denominator = BigInteger.ONE;

            for (int j = 0; j < k; j++) {
                if (i == j) continue;

                numerator = numerator.multiply(points.get(j).x.negate());
                denominator = denominator.multiply(
                        points.get(i).x.subtract(points.get(j).x));
            }

            BigInteger term = points.get(i).y
                    .multiply(numerator)
                    .divide(denominator);

            result = result.add(term);
        }

        return result;
    }
}