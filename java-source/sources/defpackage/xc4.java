package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class xc4 {
    public final String a;
    public final String b;
    public final int c;
    public final long d;
    public final xn0 e;
    public final String f;
    public final String g;

    public xc4(String str, String str2, int i, long j, xn0 xn0Var, String str3, String str4) {
        str.getClass();
        str2.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = j;
        this.e = xn0Var;
        this.f = str3;
        this.g = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xc4)) {
            return false;
        }
        xc4 xc4Var = (xc4) obj;
        return x92.j(this.a, xc4Var.a) && x92.j(this.b, xc4Var.b) && this.c == xc4Var.c && this.d == xc4Var.d && this.e.equals(xc4Var.e) && this.f.equals(xc4Var.f) && x92.j(this.g, xc4Var.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + nt4.a((this.e.hashCode() + yk2.b(ru3.c(this.c, nt4.a(this.a.hashCode() * 31, 31, this.b), 31), 31, this.d)) * 31, 31, this.f);
    }

    public final String toString() {
        return "SessionInfo(sessionId=" + this.a + ", firstSessionId=" + this.b + ", sessionIndex=" + this.c + ", eventTimestampUs=" + this.d + ", dataCollectionStatus=" + this.e + ", firebaseInstallationId=" + this.f + ", firebaseAuthenticationToken=" + this.g + ')';
    }
}
