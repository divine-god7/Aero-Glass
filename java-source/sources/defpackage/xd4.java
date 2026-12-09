package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class xd4 {
    public final String a;
    public final String b;
    public final ArrayList c;

    public xd4(String str, String str2, ArrayList arrayList) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xd4)) {
            return false;
        }
        xd4 xd4Var = (xd4) obj;
        return x92.j(this.a, xd4Var.a) && this.b.equals(xd4Var.b) && this.c.equals(xd4Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + nt4.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder t = ru3.t("SettingsPage(id=", this.a, ", title=", this.b, ", keywords=");
        t.append(this.c);
        t.append(")");
        return t.toString();
    }
}
