package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class e15 {
    public final long a;
    public final long b;
    public final boolean c;

    public e15(long j, long j2, boolean z) {
        this.a = j;
        this.b = j2;
        this.c = z;
    }

    public final e15 a(e15 e15Var) {
        return new e15(qc3.f(this.a, e15Var.a), Math.max(this.b, e15Var.b), this.c || e15Var.c);
    }
}
