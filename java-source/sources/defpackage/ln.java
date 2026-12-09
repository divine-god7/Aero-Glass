package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ln {
    public final String a;
    public final String b;
    public final long c;
    public final String d;
    public final boolean e;
    public final String f;

    public ln(String str, String str2, long j, String str3, boolean z, String str4) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = str3;
        this.e = z;
        this.f = str4;
    }

    public final String a() {
        return this.b;
    }

    public final boolean b() {
        return this.e;
    }

    public final String c() {
        return this.f;
    }

    public final String d() {
        return this.d;
    }

    public final String e() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ln)) {
            return false;
        }
        ln lnVar = (ln) obj;
        return x92.j(this.a, lnVar.a) && x92.j(this.b, lnVar.b) && this.c == lnVar.c && x92.j(this.d, lnVar.d) && this.e == lnVar.e && x92.j(this.f, lnVar.f);
    }

    public final long f() {
        return this.c;
    }

    public final int hashCode() {
        int b = yk2.b(nt4.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        String str = this.d;
        int c = yk2.c((b + (str == null ? 0 : str.hashCode())) * 31, 31, this.e);
        String str2 = this.f;
        return c + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder t = ru3.t("AppOverrideEntity(packageName=", this.a, ", activityName=", this.b, ", profileId=");
        t.append(this.c);
        t.append(", label=");
        t.append(this.d);
        t.append(", hidden=");
        t.append(this.e);
        t.append(", icon=");
        t.append(this.f);
        t.append(")");
        return t.toString();
    }
}
