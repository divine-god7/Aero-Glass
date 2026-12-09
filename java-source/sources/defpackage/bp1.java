package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class bp1 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ bp2 p;

    public /* synthetic */ bp1(bp2 bp2Var, byte b) {
        this.o = b;
        this.p = bp2Var;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        bp2 bp2Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                return Boolean.valueOf(bp2Var.j.b());
            case 1:
                return Integer.valueOf(bp2Var.h().o);
            default:
                return Integer.valueOf(((vo2) bp2Var.f.getValue()).k);
        }
    }
}
