package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ij4 extends sn4 {
    public long c;

    public ij4(long j, long j2) {
        super(j);
        this.c = j2;
    }

    @Override // defpackage.sn4
    public final void a(sn4 sn4Var) {
        sn4Var.getClass();
        this.c = ((ij4) sn4Var).c;
    }

    @Override // defpackage.sn4
    public final sn4 b(long j) {
        return new ij4(j, this.c);
    }
}
