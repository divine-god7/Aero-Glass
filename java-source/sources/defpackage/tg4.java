package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class tg4 implements vg4 {
    public final String a;
    public final String b;
    public final long c;
    public final String d;
    public final String e;

    public tg4(long j, String str, String str2, String str3, String str4) {
        str.getClass();
        str2.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = str3;
        this.e = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tg4)) {
            return false;
        }
        tg4 tg4Var = (tg4) obj;
        return x92.j(this.a, tg4Var.a) && x92.j(this.b, tg4Var.b) && this.c == tg4Var.c && x92.j(this.d, tg4Var.d) && x92.j(this.e, tg4Var.e);
    }

    public final int hashCode() {
        int b = yk2.b(nt4.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        String str = this.d;
        return this.e.hashCode() + ((b + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder t = ru3.t("App(packageName=", this.a, ", activityName=", this.b, ", profileId=");
        t.append(this.c);
        t.append(", shortcutId=");
        t.append(this.d);
        return yk2.f(t, ", label=", this.e, ")");
    }
}
