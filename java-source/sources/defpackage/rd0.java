package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class rd0 {
    public final int a;
    public final long b;
    public final sd0 c;
    public final qs1 d;

    public rd0(int i, long j, sd0 sd0Var, qs1 qs1Var) {
        this.a = i;
        this.b = j;
        this.c = sd0Var;
        this.d = qs1Var;
    }

    public final int a() {
        return this.a;
    }

    public final qs1 b() {
        return this.d;
    }

    public final sd0 c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rd0)) {
            return false;
        }
        rd0 rd0Var = (rd0) obj;
        return this.a == rd0Var.a && this.b == rd0Var.b && this.c == rd0Var.c && x92.j(this.d, rd0Var.d);
    }

    public final int hashCode() {
        int hashCode = (this.c.hashCode() + yk2.b(Integer.hashCode(this.a) * 31, 31, this.b)) * 31;
        qs1 qs1Var = this.d;
        return hashCode + (qs1Var == null ? 0 : qs1Var.hashCode());
    }

    public final String toString() {
        return "ContentCaptureEvent(id=" + this.a + ", timestamp=" + this.b + ", type=" + this.c + ", structureCompat=" + this.d + ")";
    }
}
