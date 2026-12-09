package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class lu0 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ ar3 p;
    public final /* synthetic */ float q;

    public /* synthetic */ lu0(ar3 ar3Var, float f, byte b) {
        this.o = b;
        this.p = ar3Var;
        this.q = f;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        t45 t45Var = t45.a;
        float f = this.q;
        switch (b) {
            case u42.s /* 0 */:
                zq3 zq3Var = (zq3) obj;
                zq3Var.getClass();
                zq3.p(zq3Var, this.p, 0, 0, new gl(f, (byte) 4), 4);
                break;
            case 1:
                zq3 zq3Var2 = (zq3) obj;
                zq3Var2.getClass();
                zq3.i(zq3Var2, this.p, 0, b33.W(f));
                break;
            default:
                zq3 zq3Var3 = (zq3) obj;
                zq3Var3.getClass();
                zq3.p(zq3Var3, this.p, 0, 0, new gl(f, (byte) 9), 4);
                break;
        }
        return t45Var;
    }
}
