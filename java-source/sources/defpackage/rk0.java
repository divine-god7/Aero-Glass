package defpackage;

import java.util.Locale;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class rk0 {
    public static final iz3 a = new iz3("[A-Z]{3}");
    public static final iz3 b = new iz3("([^\\d\\s.,]{1,3}\\.?)?\\s*(\\d[\\d,. ]*\\d|\\d)\\s*((?!(?:to|in|into|as|en|em|para|ke|sang|в)(?:\\s|$))[\\p{L}$€£¥₹₩₺₫₽฿₱₦.]+(?: (?!(?:to|in|into|as|en|em|para|ke|sang|в)(?:\\s|$))\\p{L}+)?)?(?:(?:\\s+(?:to|in|into|as|en|em|para|ke|sang|в)\\s+|\\s*(?:=|→|->)\\s*)([\\p{L}$€£¥₹₩₺₫₽฿₱₦.]+(?: \\p{L}+)?))?");
    public static final s13 c;

    static {
        s13 s13Var = new s13();
        a(s13Var, "USD", "$", "us$", "usd", "dollar", "dollars", "dólar", "dólares", "dolar", "dolares", "доллар", "доллара", "долларов", "دولار", "ドル", "đô la", "đô");
        a(s13Var, "EUR", "€", "eur", "euro", "euros", "евро", "يورو", "ユーロ", "avro");
        a(s13Var, "INR", "₹", "rs", "inr", "rupee", "rupees", "rupia", "rupias", "roupie", "roupies", "рупия", "рупий", "рупии", "روبية", "ルピー", "rupi");
        a(s13Var, "GBP", "£", "gbp", "pound", "pounds", "libra", "libras", "livre", "livres", "фунт", "фунтов", "جنيه", "ポンド", "sterlin");
        a(s13Var, "JPY", "¥", "jpy", "yen", "円", "иена", "иен", "ين");
        a(s13Var, "CNY", "cny", "yuan", "rmb", "元", "юань", "юаней");
        a(s13Var, "BRL", "r$", "brl", "real", "reais");
        a(s13Var, "IDR", "rp", "idr", "rupiah");
        a(s13Var, "TRY", "₺", "tl", "try", "lira", "liras", "lirası", "türk lirası");
        a(s13Var, "KRW", "₩", "krw", "won");
        a(s13Var, "THB", "฿", "thb", "baht");
        a(s13Var, "PHP", "₱", "php", "peso filipino");
        a(s13Var, "MYR", "myr", "ringgit");
        a(s13Var, "CHF", "chf", "franc", "francs", "franco", "francos");
        a(s13Var, "MXN", "mxn", "peso mexicano", "pesos mexicanos");
        a(s13Var, "CAD", "cad", "c$");
        a(s13Var, "AUD", "aud", "a$");
        c = s13Var.b();
    }

    public static final void a(s13 s13Var, String str, String... strArr) {
        for (String str2 : strArr) {
            s13Var.put(str2, str);
        }
    }

    public static String b(String str) {
        str.getClass();
        String H = ko4.H(ko4.S(str).toString(), ".");
        if (H.length() == 0) {
            return null;
        }
        String str2 = (String) c.get(H);
        if (str2 != null) {
            return str2;
        }
        String upperCase = H.toUpperCase(Locale.ROOT);
        upperCase.getClass();
        if (a.a(upperCase)) {
            return upperCase;
        }
        return null;
    }

    public static l33 c(String str, l51 l51Var) {
        double doubleValue;
        if (str.equals("EUR")) {
            doubleValue = 1.0d;
        } else {
            Double d = (Double) l51Var.b.get(str);
            if (d == null) {
                return null;
            }
            doubleValue = d.doubleValue();
        }
        if (doubleValue <= 0.0d) {
            return null;
        }
        return new l33(str, hw0.x, 1.0d / doubleValue, 0.0d);
    }
}
