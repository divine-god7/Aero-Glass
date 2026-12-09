package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class sd3 extends f53 implements n33 {
    public bg1 C;
    public long D;

    @Override // defpackage.f53
    public final boolean T0() {
        return true;
    }

    @Override // defpackage.n33
    public final void c(long j) {
        if (b92.a(this.D, j)) {
            return;
        }
        this.C.k(new b92(j));
        this.D = j;
    }
}
