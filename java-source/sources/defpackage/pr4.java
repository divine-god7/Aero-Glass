package defpackage;

import java.util.Locale;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class pr4 {
    public final String a;
    public final String b;
    public final boolean c;
    public final int d;
    public final String e;
    public final byte f;
    public final int g;

    /* JADX WARN: Multi-variable type inference failed */
    public pr4(String str, String str2, boolean z, int i, String str3, int i2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = i;
        this.e = str3;
        this.f = i2;
        String upperCase = str2.toUpperCase(Locale.ROOT);
        upperCase.getClass();
        this.g = ko4.t(upperCase, "INT", false) ? 3 : (ko4.t(upperCase, "CHAR", false) || ko4.t(upperCase, "CLOB", false) || ko4.t(upperCase, "TEXT", false)) ? 2 : ko4.t(upperCase, "BLOB", false) ? 5 : (ko4.t(upperCase, "REAL", false) || ko4.t(upperCase, "FLOA", false) || ko4.t(upperCase, "DOUB", false)) ? 4 : 1;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof pr4) {
                boolean z = this.d > 0;
                pr4 pr4Var = (pr4) obj;
                byte b = pr4Var.f;
                if (z == (pr4Var.d > 0) && x92.j(this.a, pr4Var.a) && this.c == pr4Var.c) {
                    String str = pr4Var.e;
                    byte b2 = this.f;
                    String str2 = this.e;
                    if ((b2 != 1 || b != 2 || str2 == null || ug6.a(str2, str)) && ((b2 != 2 || b != 1 || str == null || ug6.a(str, str2)) && ((b2 == 0 || b2 != b || (str2 == null ? str == null : ug6.a(str2, str))) && this.g == pr4Var.g))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return (((((this.a.hashCode() * 31) + this.g) * 31) + (this.c ? 1231 : 1237)) * 31) + this.d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("\n            |Column {\n            |   name = '");
        sb.append(this.a);
        sb.append("',\n            |   type = '");
        sb.append(this.b);
        sb.append("',\n            |   affinity = '");
        sb.append(this.g);
        sb.append("',\n            |   notNull = '");
        sb.append(this.c);
        sb.append("',\n            |   primaryKeyPosition = '");
        sb.append(this.d);
        sb.append("',\n            |   defaultValue = '");
        String str = this.e;
        if (str == null) {
            str = "undefined";
        }
        sb.append(str);
        sb.append("'\n            |}\n        ");
        return mo4.g(mo4.i(sb.toString()));
    }
}
