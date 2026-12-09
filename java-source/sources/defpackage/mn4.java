package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class mn4 extends sn4 {
    public v0 c;
    public int d;
    public int e;

    public mn4(long j, v0 v0Var) {
        super(j);
        this.c = v0Var;
    }

    @Override // defpackage.sn4
    public final void a(sn4 sn4Var) {
        synchronized (n63.f) {
            sn4Var.getClass();
            this.c = ((mn4) sn4Var).c;
            this.d = ((mn4) sn4Var).d;
            this.e = ((mn4) sn4Var).e;
        }
    }

    @Override // defpackage.sn4
    public final sn4 b(long j) {
        return new mn4(j, this.c);
    }
}
