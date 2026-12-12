
public class Main {
    public static void main(String[] args) {
        SmartHomeManager manager = new SmartHomeManager();
        manager.start();
    }
}

// שאלות חזרה למבחן:
//1. לא מתקמפל כי המחלקה device היא abstract
//2. מתקמפל
// 3. לא מתקמפל כי לdevice אין את הפעולה setBrightness
//4. לא מתקמפל כי לSmartLight אין את הפעולה setColor במחלקה
//5. לא מתקמפל כי smartLock היא final
//6. לא מתקמפל כי turnOn היא final
//7. בשביל לא להפר את הרשאות הגישה עושים את זה בעזרת setBrightness
//8. הפעולה setBrightness מחזירה טיפוס מסוג SmartLight ולכן זה יתקע את המשך השרשור כי הפעולה setColor לא נמצאת במחלקה SmartColor
