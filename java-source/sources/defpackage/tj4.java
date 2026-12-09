package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class tj4 extends sn4 {
    public vo3 c;
    public int d;

    public tj4(long j, vo3 vo3Var) {
        super(j);
        this.c = vo3Var;
    }

    @Override // defpackage.sn4
    public final void a(sn4 sn4Var) {
        sn4Var.getClass();
        tj4 tj4Var = (tj4) sn4Var;
        synchronized (tf6.a) {
            this.c = tj4Var.c;
            this.d = tj4Var.d;
        }
    }

    @Override // defpackage.sn4
    public final sn4 b(long j) {
        return new tj4(j, this.c);
    }
}
