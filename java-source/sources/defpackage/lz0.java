package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class lz0 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ pg1 p;

    public /* synthetic */ lz0(pg1 pg1Var, byte b) {
        this.o = b;
        this.p = pg1Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        t45 t45Var = t45.a;
        pg1 pg1Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                xs3 xs3Var = (xs3) obj;
                pg1Var.f(xs3Var, Float.valueOf(Float.intBitsToFloat((int) (ky5.i(xs3Var, false) >> 32))));
                xs3Var.a();
                break;
            case 1:
                xs3 xs3Var2 = (xs3) obj;
                pg1Var.f(xs3Var2, Float.valueOf(Float.intBitsToFloat((int) (ky5.i(xs3Var2, false) & 4294967295L))));
                xs3Var2.a();
                break;
            default:
                eg egVar = (eg) obj;
                pg1Var.f(egVar.e.getValue(), w70.f.b.k(egVar.f));
                break;
        }
        return t45Var;
    }
}
