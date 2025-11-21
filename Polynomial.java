import org.json.JSONObject;

public class BaseConverter {
    public static void main(String[] args) {

        // JSON Input (put your full JSON string here)
        String jsonString = """
        {
          "keys": {
              "n": 10,
              "k": 7
          },
          "1": {
              "base": "6",
              "value": "13444211440455345511"
          },
          "2": {
              "base": "15",
              "value": "aed7015a346d635"
          },
          "3": {
              "base": "15",
              "value": "6aeeb69631c227c"
          },
          "4": {
              "base": "16",
              "value": "e1b5e05623d881f"
          },
          "5": {
              "base": "8",
              "value": "316034514573652620673"
          },
          "6": {
              "base": "3",
              "value": "2122212201122002221120200210011020220200"
          },
          "7": {
              "base": "3",
              "value": "20120221122211000100210021102001201112121"
          },
          "8": {
              "base": "6",
              "value": "20220554335330240002224253"
          },
          "9": {
              "base": "12",
              "value": "45153788322a1255483"
          },
          "10": {
              "base": "7",
              "value": "1101613130313526312514143"
          }
        }
        """;

        JSONObject jsonObj = new JSONObject(jsonString);

        int n = jsonObj.getJSONObject("keys").getInt("n");
        int k = jsonObj.getJSONObject("keys").getInt("k");

        System.out.println("n = " + n + ", k = " + k);
        System.out.println("Converted Values:");

        for (int i = 1; i <= n; i++) {
            JSONObject entry = jsonObj.getJSONObject(String.valueOf(i));
            int base = Integer.parseInt(entry.getString("base"));
            String value = entry.getString("value");

            // Convert using BigInteger (supports very large numbers)
            java.math.BigInteger decimalValue = new java.math.BigInteger(value, base);

            System.out.println(i + ": Base " + base + " → Decimal = " + decimalValue);
        }
    }
}