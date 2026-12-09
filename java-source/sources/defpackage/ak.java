package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ak {
    public final String a;
    public final String b;
    public final long c;
    public final String d;
    public final String e;
    public final float f;
    public final long g;
    public final String h;
    public final long i;

    public ak(String str, String str2, long j, String str3, String str4, float f, long j2, String str5, long j3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = str3;
        this.e = str4;
        this.f = f;
        this.g = j2;
        this.h = str5;
        this.i = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ak)) {
            return false;
        }
        ak akVar = (ak) obj;
        return x92.j(this.a, akVar.a) && x92.j(this.b, akVar.b) && this.c == akVar.c && x92.j(this.d, akVar.d) && x92.j(this.e, akVar.e) && Float.compare(this.f, akVar.f) == 0 && this.g == akVar.g && x92.j(this.h, akVar.h) && this.i == akVar.i;
    }

    public final int hashCode() {
        int b = yk2.b(ge.c(this.f, nt4.a(nt4.a(yk2.b(nt4.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31), 31, this.g);
        String str = this.h;
        return Long.hashCode(this.i) + ((b + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder t = ru3.t("AppEntity(packageName=", this.a, ", activityName=", this.b, ", profileId=");
        t.append(this.c);
        t.append(", label=");
        t.append(this.d);
        t.append(", state=");
        t.append(this.e);
        t.append(", loadingProgress=");
        t.append(this.f);
        t.append(", lastUpdated=");
        t.append(this.g);
        t.append(", category=");
        t.append(this.h);
        t.append(", installed=");
        t.append(this.i);
        t.append(")");
        return t.toString();
    }
}
