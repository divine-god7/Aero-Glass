package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class pb5 {
    public final String a;
    public final String b;
    public final double c;
    public final double d;

    public pb5(String str, String str2, double d, double d2) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = d;
        this.d = d2;
    }

    public final double a() {
        return this.c;
    }

    public final double b() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pb5)) {
            return false;
        }
        pb5 pb5Var = (pb5) obj;
        return x92.j(this.a, pb5Var.a) && x92.j(this.b, pb5Var.b) && Double.compare(this.c, pb5Var.c) == 0 && Double.compare(this.d, pb5Var.d) == 0;
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.b;
        return Double.hashCode(this.d) + ((Double.hashCode(this.c) + ((hashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder t = ru3.t("WeatherCity(name=", this.a, ", region=", this.b, ", latitude=");
        t.append(this.c);
        t.append(", longitude=");
        t.append(this.d);
        t.append(")");
        return t.toString();
    }
}
