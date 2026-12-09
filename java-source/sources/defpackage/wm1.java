package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class wm1 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ ar3 p;
    public final /* synthetic */ int q;
    public final /* synthetic */ int r;

    public /* synthetic */ wm1(ar3 ar3Var, int i, int i2, byte b) {
        this.o = b;
        this.p = ar3Var;
        this.q = i;
        this.r = i2;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        t45 t45Var = t45.a;
        int i = this.r;
        int i2 = this.q;
        ar3 ar3Var = this.p;
        zq3 zq3Var = (zq3) obj;
        switch (b) {
            case u42.s /* 0 */:
                zq3Var.getClass();
                zq3.j(zq3Var, ar3Var, (i2 << 32) | (i & 4294967295L));
                break;
            default:
                zq3.i(zq3Var, ar3Var, i2, i);
                break;
        }
        return t45Var;
    }
}
