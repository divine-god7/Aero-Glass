package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class uk {
    public final String a;
    public final String b;
    public final long c;

    public uk(long j, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uk)) {
            return false;
        }
        uk ukVar = (uk) obj;
        return x92.j(this.a, ukVar.a) && x92.j(this.b, ukVar.b) && this.c == ukVar.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + nt4.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder t = ru3.t("AppKey(packageName=", this.a, ", activityName=", this.b, ", profileId=");
        t.append(this.c);
        t.append(")");
        return t.toString();
    }
}
