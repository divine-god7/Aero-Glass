package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class b82 implements bg1 {
    public final /* synthetic */ byte o = 1;
    public final /* synthetic */ int p;
    public final /* synthetic */ ar3 q;
    public final /* synthetic */ int r;

    public /* synthetic */ b82(int i, ar3 ar3Var, int i2) {
        this.p = i;
        this.q = ar3Var;
        this.r = i2;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        t45 t45Var = t45.a;
        int i = this.r;
        ar3 ar3Var = this.q;
        int i2 = this.p;
        zq3 zq3Var = (zq3) obj;
        switch (b) {
            case u42.s /* 0 */:
                zq3.i(zq3Var, ar3Var, i2, i);
                break;
            default:
                zq3.i(zq3Var, ar3Var, b33.W((i2 - ar3Var.o) / 2.0f), b33.W((i - ar3Var.p) / 2.0f));
                break;
        }
        return t45Var;
    }

    public /* synthetic */ b82(ar3 ar3Var, int i, int i2) {
        this.q = ar3Var;
        this.p = i;
        this.r = i2;
    }
}
