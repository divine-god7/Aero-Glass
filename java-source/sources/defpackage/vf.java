package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class vf extends td2 implements qg1 {
    public final /* synthetic */ bg1 p;
    public final /* synthetic */ a25 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vf(bg1 bg1Var, a25 a25Var) {
        super(3);
        this.p = bg1Var;
        this.q = a25Var;
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        long j;
        k33 k33Var = (k33) obj;
        ar3 e = ((d33) obj2).e(((od0) obj3).a);
        if (k33Var.v()) {
            if (!((Boolean) this.p.k(this.q.d.getValue())).booleanValue()) {
                j = 0;
                return k33Var.z0((int) (j >> 32), (int) (4294967295L & j), t31.o, new uf(e, (byte) 0));
            }
        }
        j = (e.o << 32) | (e.p & 4294967295L);
        return k33Var.z0((int) (j >> 32), (int) (4294967295L & j), t31.o, new uf(e, (byte) 0));
    }
}
