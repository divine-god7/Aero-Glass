package defpackage;

import java.util.Collection;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class ug6 {
    public static final boolean a(String str, String str2) {
        str.getClass();
        if (str.equals(str2)) {
            return true;
        }
        if (str.length() != 0) {
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i < str.length()) {
                    char charAt = str.charAt(i);
                    int i4 = i3 + 1;
                    if (i3 == 0 && charAt != '(') {
                        break;
                    }
                    if (charAt == '(') {
                        i2++;
                    } else if (charAt == ')' && i2 - 1 == 0 && i3 != str.length() - 1) {
                        break;
                    }
                    i++;
                    i3 = i4;
                } else if (i2 == 0) {
                    return x92.j(ko4.S(str.substring(1, str.length() - 1)).toString(), str2);
                }
            }
        }
        return false;
    }

    public static final String b(Collection collection) {
        return !collection.isEmpty() ? mo4.g(v70.A0(collection, ",\n", "\n", "\n", null, 56)).concat("},") : " }";
    }

    public static final String c(Collection collection) {
        return mo4.g(v70.A0(collection, ",", null, null, null, 62)).concat(mo4.g(" }"));
    }

    public static final String d(Collection collection) {
        return mo4.g(v70.A0(collection, ",", null, null, null, 62)).concat(mo4.g("},"));
    }
}
