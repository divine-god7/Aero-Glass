package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class nu0 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ float s;
    public final /* synthetic */ float t;
    public final /* synthetic */ Object u;

    public /* synthetic */ nu0(bz3 bz3Var, bz3 bz3Var2, gd5 gd5Var, float f, float f2, w83 w83Var) {
        this.o = (byte) 2;
        this.p = bz3Var;
        this.q = bz3Var2;
        this.r = gd5Var;
        this.s = f;
        this.t = f2;
        this.u = w83Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        Object obj3 = this.u;
        Object obj4 = this.r;
        Object obj5 = this.q;
        Object obj6 = this.p;
        switch (b) {
            case u42.s /* 0 */:
                ((Integer) obj2).getClass();
                ou0.b((gu0) obj6, (ru0) obj5, (zf1) obj4, this.s, this.t, (ab0) obj3, (ih1) obj, e44.Z(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                ou0.e((gu0) obj6, (ru0) obj5, (zf1) obj4, this.s, this.t, (ab0) obj3, (ih1) obj, e44.Z(1));
                break;
            default:
                bz3 bz3Var = (bz3) obj6;
                bz3 bz3Var2 = (bz3) obj5;
                gd5 gd5Var = (gd5) obj4;
                w83 w83Var = (w83) obj3;
                xs3 xs3Var = (xs3) obj;
                qc3 qc3Var = (qc3) obj2;
                xs3Var.getClass();
                xs3Var.a();
                bz3Var.o = Float.intBitsToFloat((int) (qc3Var.a >> 32)) + bz3Var.o;
                bz3Var2.o = Float.intBitsToFloat((int) (qc3Var.a & 4294967295L)) + bz3Var2.o;
                jk4 jk4Var = gd5Var.b;
                int W = b33.W(bz3Var.o / this.s) + jk4Var.a;
                if (W < 1) {
                    W = 1;
                }
                int W2 = b33.W(bz3Var2.o / this.t) + jk4Var.b;
                jk4 a = gd5Var.a.a(new jk4(W, W2 >= 1 ? W2 : 1));
                t11 t11Var = fl5.a;
                w83Var.setValue(a);
                break;
        }
        return t45Var;
    }

    public /* synthetic */ nu0(gu0 gu0Var, ru0 ru0Var, zf1 zf1Var, float f, float f2, ab0 ab0Var, int i, byte b) {
        this.o = b;
        this.p = gu0Var;
        this.q = ru0Var;
        this.r = zf1Var;
        this.s = f;
        this.t = f2;
        this.u = ab0Var;
    }
}
