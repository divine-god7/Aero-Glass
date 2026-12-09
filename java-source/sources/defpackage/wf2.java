package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class wf2 {
    public final sx0 a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final int e;
    public final String f;
    public final long g;
    public final boolean h;
    public final boolean i;
    public final long j;

    public wf2(sx0 sx0Var, boolean z, boolean z2, boolean z3, int i, String str, long j, boolean z4, boolean z5, long j2) {
        this.a = sx0Var;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = i;
        this.f = str;
        this.g = j;
        this.h = z4;
        this.i = z5;
        this.j = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wf2)) {
            return false;
        }
        wf2 wf2Var = (wf2) obj;
        return this.a.equals(wf2Var.a) && this.b == wf2Var.b && this.c == wf2Var.c && this.d == wf2Var.d && this.e == wf2Var.e && x92.j(this.f, wf2Var.f) && this.g == wf2Var.g && this.h == wf2Var.h && this.i == wf2Var.i && this.j == wf2Var.j;
    }

    public final int hashCode() {
        int c = ru3.c(this.e, yk2.c(yk2.c(yk2.c(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31);
        String str = this.f;
        return Long.hashCode(this.j) + yk2.c(yk2.c(yk2.b((c + (str == null ? 0 : str.hashCode())) * 31, 31, this.g), 31, this.h), 31, this.i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LauncherNotification(key=");
        sb.append(this.a);
        sb.append(", groupSummary=");
        sb.append(this.b);
        sb.append(", ongoing=");
        yk2.p(sb, this.c, ", badged=", this.d, ", number=");
        sb.append(this.e);
        sb.append(", category=");
        sb.append(this.f);
        sb.append(", whenMillis=");
        sb.append(this.g);
        sb.append(", chronometer=");
        sb.append(this.h);
        sb.append(", countDown=");
        sb.append(this.i);
        sb.append(", timerEndsAt=");
        sb.append(this.j);
        sb.append(")");
        return sb.toString();
    }
}
