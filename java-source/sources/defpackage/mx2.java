package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class mx2 implements pg1 {
    public final /* synthetic */ byte o = 1;
    public final /* synthetic */ String p;
    public final /* synthetic */ zf1 q;
    public final /* synthetic */ boolean r;

    public /* synthetic */ mx2(String str, zf1 zf1Var, boolean z, int i) {
        this.p = str;
        this.q = zf1Var;
        this.r = z;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        boolean z = this.r;
        zf1 zf1Var = this.q;
        String str = this.p;
        ih1 ih1Var = (ih1) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case u42.s /* 0 */:
                sx2.c(e44.Z(1), zf1Var, ih1Var, str, z);
                break;
            default:
                rf3.q(e44.Z(1), zf1Var, ih1Var, str, z);
                break;
        }
        return t45Var;
    }

    public /* synthetic */ mx2(String str, boolean z, zf1 zf1Var, int i) {
        this.p = str;
        this.r = z;
        this.q = zf1Var;
    }
}
