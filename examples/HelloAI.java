/**
 * HelloAI.java
 * A simple introduction to AI concepts in Java
 * 第一個AI程式範例
 */
public class HelloAI {
    public static void main(String[] args) {
        System.out.println("Welcome to AI with Java!");
        System.out.println("歡迎來到Java AI學習！");
        
        // Example: Simple decision making
        int temperature = 25;
        String decision = makeDecision(temperature);
        System.out.println("AI Decision: " + decision);
    }
    
    /**
     * Simple AI decision-making example
     * 簡單的AI決策範例
     */
    public static String makeDecision(int temp) {
        if (temp > 30) {
            return "It's hot! Turn on AC. 天氣熱！開冷氣。";
        } else if (temp < 15) {
            return "It's cold! Turn on heater. 天氣冷！開暖氣。";
        } else {
            return "Temperature is comfortable. 溫度舒適。";
        }
    }
}
