package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class x20 {
    public int a;
    public final String b;

    public x20(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public double a() {
        double d = d();
        int i = this.a;
        String str = this.b;
        if (i == str.length()) {
            return d;
        }
        throw new IllegalArgumentException(("Unexpected '" + str.charAt(this.a) + "'").toString());
    }

    public double b() {
        Double valueOf;
        Object obj;
        double doubleValue;
        if (e('(')) {
            doubleValue = d();
            if (!e(')')) {
                kp.q("Missing ')'");
                return 0.0d;
            }
        } else {
            iz3 iz3Var = y20.d;
            int i = this.a;
            iz3Var.getClass();
            Pattern pattern = iz3Var.o;
            String str = this.b;
            Matcher region = pattern.matcher(str).useAnchoringBounds(false).useTransparentBounds(true).region(i, str.length());
            Object obj2 = null;
            x23 x23Var = region.lookingAt() ? new x23(region, str) : null;
            if (x23Var == null) {
                valueOf = null;
            } else {
                this.a = x23Var.b().p + 1;
                String group = x23Var.a.group();
                group.getClass();
                valueOf = Double.valueOf(Double.parseDouble(group));
            }
            if (valueOf != null) {
                doubleValue = valueOf.doubleValue();
            } else {
                Iterator it = y20.a.entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    String str2 = (String) ((Map.Entry) obj).getKey();
                    int i2 = this.a;
                    str2.getClass();
                    if (str.startsWith(str2, i2)) {
                        break;
                    }
                }
                Map.Entry entry = (Map.Entry) obj;
                if (entry != null) {
                    String str3 = (String) entry.getKey();
                    bg1 bg1Var = (bg1) entry.getValue();
                    this.a = str3.length() + this.a;
                    doubleValue = ((Number) bg1Var.k(Double.valueOf(b()))).doubleValue();
                } else {
                    Set entrySet = y20.b.entrySet();
                    entrySet.getClass();
                    Iterator it2 = entrySet.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next = it2.next();
                        Map.Entry entry2 = (Map.Entry) next;
                        entry2.getClass();
                        Object key = entry2.getKey();
                        key.getClass();
                        if (str.startsWith((String) key, this.a)) {
                            obj2 = next;
                            break;
                        }
                    }
                    Map.Entry entry3 = (Map.Entry) obj2;
                    if (entry3 == null) {
                        kp.q(ru3.j(this.a, "Expected a number at "));
                        return 0.0d;
                    }
                    Object key2 = entry3.getKey();
                    key2.getClass();
                    Object value = entry3.getValue();
                    value.getClass();
                    this.a = ((String) key2).length() + this.a;
                    doubleValue = ((Double) value).doubleValue();
                }
            }
        }
        while (true) {
            if (e('%')) {
                doubleValue /= 100.0d;
            } else {
                if (!e('!')) {
                    return doubleValue;
                }
                if (doubleValue < 0.0d || doubleValue != Math.floor(doubleValue) || doubleValue > 170.0d) {
                    break;
                }
                Iterator it3 = new w82(1, (int) doubleValue, 1).iterator();
                while (true) {
                    doubleValue = ((v82) it3).q ? doubleValue * r6.nextInt() : 1.0d;
                }
            }
        }
        throw new IllegalArgumentException(("No factorial of " + doubleValue).toString());
    }

    public double c() {
        double f;
        double f2 = f();
        loop0: while (true) {
            if (e('*')) {
                f = f();
            } else if (!e('/')) {
                int i = this.a;
                String str = this.b;
                if (i >= str.length()) {
                    break;
                }
                char charAt = str.charAt(this.a);
                if (charAt != '(' && !Character.isDigit(charAt) && charAt != '.') {
                    Set<String> keySet = y20.a.keySet();
                    if (!(keySet instanceof Collection) || !keySet.isEmpty()) {
                        for (String str2 : keySet) {
                            int i2 = this.a;
                            str2.getClass();
                            if (str.startsWith(str2, i2)) {
                                break;
                            }
                        }
                    }
                    Set keySet2 = y20.b.keySet();
                    keySet2.getClass();
                    Set<String> set = keySet2;
                    if (!(set instanceof Collection) || !set.isEmpty()) {
                        for (String str3 : set) {
                            str3.getClass();
                            if (str.startsWith(str3, this.a)) {
                            }
                        }
                        break loop0;
                    }
                    break;
                }
                f = f();
            } else {
                double f3 = f();
                if (f3 == 0.0d) {
                    throw new ArithmeticException("Division by zero");
                }
                f2 /= f3;
            }
            f2 = f * f2;
        }
        return f2;
    }

    public double d() {
        double c = c();
        while (true) {
            if (e('+')) {
                c = c() + c;
            } else {
                if (!e('-')) {
                    return c;
                }
                c -= c();
            }
        }
    }

    public boolean e(char c) {
        int i = this.a;
        String str = this.b;
        if (i >= str.length() || str.charAt(this.a) != c) {
            return false;
        }
        this.a++;
        return true;
    }

    public double f() {
        if (e('-')) {
            return -f();
        }
        if (e('+')) {
            return f();
        }
        double b = b();
        return e('^') ? Math.pow(b, f()) : b;
    }

    public x20(String str) {
        this.b = str;
    }
}
