package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class u45 {
    public static final iz3 a = new iz3("([+-]?[\\d,]*\\.?\\d+)\\s*([a-z°µ²³' \"/.]+?)(?:\\s+(?:to|in|into|as)\\s+|\\s*(?:=|→|->)\\s*)([a-z°µ²³' \"/.]+)");
    public static final s13 b;

    static {
        s13 s13Var = new s13();
        hw0 hw0Var = hw0.o;
        a(s13Var, "mm", hw0Var, 0.001d, new String[]{"millimeter", "millimeters", "millimetre", "millimetres"}, 0.0d);
        a(s13Var, "cm", hw0Var, 0.01d, new String[]{"centimeter", "centimeters", "centimetre", "centimetres"}, 0.0d);
        a(s13Var, "m", hw0Var, 1.0d, new String[]{"meter", "meters", "metre", "metres"}, 0.0d);
        a(s13Var, "km", hw0Var, 1000.0d, new String[]{"kilometer", "kilometers", "kilometre", "kilometres", "kms"}, 0.0d);
        a(s13Var, "in", hw0Var, 0.0254d, new String[]{"inch", "inches", "\""}, 0.0d);
        a(s13Var, "ft", hw0Var, 0.3048d, new String[]{"foot", "feet", "'"}, 0.0d);
        a(s13Var, "yd", hw0Var, 0.9144d, new String[]{"yard", "yards"}, 0.0d);
        a(s13Var, "mi", hw0Var, 1609.344d, new String[]{"mile", "miles"}, 0.0d);
        a(s13Var, "nmi", hw0Var, 1852.0d, new String[]{"nautical mile", "nautical miles"}, 0.0d);
        hw0 hw0Var2 = hw0.p;
        a(s13Var, "mg", hw0Var2, 1.0E-6d, new String[]{"milligram", "milligrams"}, 0.0d);
        a(s13Var, "g", hw0Var2, 0.001d, new String[]{"gram", "grams", "gm"}, 0.0d);
        a(s13Var, "kg", hw0Var2, 1.0d, new String[]{"kilogram", "kilograms", "kilo", "kilos", "kgs"}, 0.0d);
        a(s13Var, "t", hw0Var2, 1000.0d, new String[]{"tonne", "tonnes", "metric ton", "metric tons"}, 0.0d);
        a(s13Var, "oz", hw0Var2, 0.028349523125d, new String[]{"ounce", "ounces"}, 0.0d);
        a(s13Var, "lb", hw0Var2, 0.45359237d, new String[]{"lbs", "pound", "pounds"}, 0.0d);
        a(s13Var, "st", hw0Var2, 6.35029318d, new String[]{"stone", "stones"}, 0.0d);
        hw0 hw0Var3 = hw0.q;
        a(s13Var, "ml", hw0Var3, 0.001d, new String[]{"milliliter", "milliliters", "millilitre", "millilitres"}, 0.0d);
        a(s13Var, "l", hw0Var3, 1.0d, new String[]{"liter", "liters", "litre", "litres"}, 0.0d);
        a(s13Var, "tsp", hw0Var3, 0.00492892159375d, new String[]{"teaspoon", "teaspoons"}, 0.0d);
        a(s13Var, "tbsp", hw0Var3, 0.01478676478125d, new String[]{"tablespoon", "tablespoons"}, 0.0d);
        a(s13Var, "cup", hw0Var3, 0.2365882365d, new String[]{"cups"}, 0.0d);
        a(s13Var, "fl oz", hw0Var3, 0.0295735295625d, new String[]{"floz", "fluid ounce", "fluid ounces"}, 0.0d);
        a(s13Var, "pt", hw0Var3, 0.473176473d, new String[]{"pint", "pints"}, 0.0d);
        a(s13Var, "qt", hw0Var3, 0.946352946d, new String[]{"quart", "quarts"}, 0.0d);
        a(s13Var, "gal", hw0Var3, 3.785411784d, new String[]{"gallon", "gallons"}, 0.0d);
        hw0 hw0Var4 = hw0.r;
        a(s13Var, "°C", hw0Var4, 1.0d, new String[]{"c", "celsius", "°c", "degrees c", "centigrade"}, 273.15d);
        a(s13Var, "°F", hw0Var4, 0.5555555555555556d, new String[]{"f", "fahrenheit", "°f", "degrees f"}, 255.3722222222222d);
        a(s13Var, "K", hw0Var4, 1.0d, new String[]{"kelvin"}, 0.0d);
        hw0 hw0Var5 = hw0.s;
        a(s13Var, "m/s", hw0Var5, 1.0d, new String[]{"mps", "meters per second", "metres per second"}, 0.0d);
        a(s13Var, "km/h", hw0Var5, 0.2777777777777778d, new String[]{"kmh", "kph", "kmph", "kilometers per hour", "kilometres per hour"}, 0.0d);
        a(s13Var, "mph", hw0Var5, 0.44704d, new String[]{"mi/h", "miles per hour"}, 0.0d);
        a(s13Var, "kn", hw0Var5, 0.5144444444444445d, new String[]{"knot", "knots", "kt"}, 0.0d);
        hw0 hw0Var6 = hw0.t;
        a(s13Var, "m²", hw0Var6, 1.0d, new String[]{"m2", "sq m", "square meter", "square meters", "square metre", "square metres"}, 0.0d);
        a(s13Var, "km²", hw0Var6, 1000000.0d, new String[]{"km2", "sq km", "square kilometer", "square kilometers", "square kilometre"}, 0.0d);
        a(s13Var, "ft²", hw0Var6, 0.09290304d, new String[]{"ft2", "sq ft", "square foot", "square feet"}, 0.0d);
        a(s13Var, "ac", hw0Var6, 4046.8564224d, new String[]{"acre", "acres"}, 0.0d);
        a(s13Var, "ha", hw0Var6, 10000.0d, new String[]{"hectare", "hectares"}, 0.0d);
        hw0 hw0Var7 = hw0.u;
        a(s13Var, "B", hw0Var7, 1.0d, new String[]{"byte", "bytes"}, 0.0d);
        a(s13Var, "KB", hw0Var7, 1000.0d, new String[]{"kilobyte", "kilobytes"}, 0.0d);
        a(s13Var, "MB", hw0Var7, 1000000.0d, new String[]{"megabyte", "megabytes"}, 0.0d);
        a(s13Var, "GB", hw0Var7, 1.0E9d, new String[]{"gigabyte", "gigabytes"}, 0.0d);
        a(s13Var, "TB", hw0Var7, 1.0E12d, new String[]{"terabyte", "terabytes"}, 0.0d);
        a(s13Var, "KiB", hw0Var7, 1024.0d, new String[]{"kibibyte", "kibibytes"}, 0.0d);
        a(s13Var, "MiB", hw0Var7, 1048576.0d, new String[]{"mebibyte", "mebibytes"}, 0.0d);
        a(s13Var, "GiB", hw0Var7, 1.073741824E9d, new String[]{"gibibyte", "gibibytes"}, 0.0d);
        hw0 hw0Var8 = hw0.v;
        a(s13Var, "ms", hw0Var8, 0.001d, new String[]{"millisecond", "milliseconds"}, 0.0d);
        a(s13Var, "s", hw0Var8, 1.0d, new String[]{"sec", "secs", "second", "seconds"}, 0.0d);
        a(s13Var, "min", hw0Var8, 60.0d, new String[]{"mins", "minute", "minutes"}, 0.0d);
        a(s13Var, "h", hw0Var8, 3600.0d, new String[]{"hr", "hrs", "hour", "hours"}, 0.0d);
        a(s13Var, "d", hw0Var8, 86400.0d, new String[]{"day", "days"}, 0.0d);
        a(s13Var, "wk", hw0Var8, 604800.0d, new String[]{"week", "weeks"}, 0.0d);
        hw0 hw0Var9 = hw0.w;
        a(s13Var, "J", hw0Var9, 1.0d, new String[]{"joule", "joules"}, 0.0d);
        a(s13Var, "kJ", hw0Var9, 1000.0d, new String[]{"kilojoule", "kilojoules"}, 0.0d);
        a(s13Var, "cal", hw0Var9, 4.184d, new String[]{"calorie", "calories"}, 0.0d);
        a(s13Var, "kcal", hw0Var9, 4184.0d, new String[]{"kilocalorie", "kilocalories", "kcals"}, 0.0d);
        a(s13Var, "kWh", hw0Var9, 3600000.0d, new String[]{"kilowatt hour", "kilowatt hours"}, 0.0d);
        b = s13Var.b();
    }

    public static final void a(s13 s13Var, String str, hw0 hw0Var, double d, String[] strArr, double d2) {
        l33 l33Var = new l33(str, hw0Var, d, d2);
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        List Q = w70.Q(lowerCase);
        ArrayList arrayList = new ArrayList(Q.size() + strArr.length);
        arrayList.addAll(Q);
        List asList = Arrays.asList(strArr);
        asList.getClass();
        arrayList.addAll(asList);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            s13Var.put((String) obj, l33Var);
        }
    }
}
