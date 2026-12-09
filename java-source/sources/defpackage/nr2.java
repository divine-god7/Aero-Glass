package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class nr2 {
    public final qg1 a;
    public long b = 9205357640488583168L;
    public long c = 9205357640488583168L;
    public float d = Float.NaN;
    public w00 e;

    public nr2(qg1 qg1Var) {
        this.a = qg1Var;
    }

    public final w00 a(long j, long j2, float f) {
        w00 w00Var = this.e;
        if (w00Var != null && qc3.c(j, this.b) && qc3.c(j2, this.c) && f == this.d) {
            return w00Var;
        }
        w00 w00Var2 = (w00) this.a.e(new qc3(j), new qc3(j2), Float.valueOf(f));
        this.b = j;
        this.c = j2;
        this.d = f;
        this.e = w00Var2;
        return w00Var2;
    }
}
