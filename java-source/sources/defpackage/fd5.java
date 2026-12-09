package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class fd5 {
    public final String a;
    public final String b;
    public final long c;

    public fd5(long j, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    public final String a() {
        return this.b;
    }

    public final String b() {
        return this.a;
    }

    public final long c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fd5)) {
            return false;
        }
        fd5 fd5Var = (fd5) obj;
        return x92.j(this.a, fd5Var.a) && x92.j(this.b, fd5Var.b) && this.c == fd5Var.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + nt4.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder t = ru3.t("WidgetProvider(packageName=", this.a, ", className=", this.b, ", profileId=");
        t.append(this.c);
        t.append(")");
        return t.toString();
    }
}
