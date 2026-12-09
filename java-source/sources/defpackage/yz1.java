package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class yz1 implements bg1 {
    public final /* synthetic */ byte o = 1;
    public final /* synthetic */ int p;
    public final /* synthetic */ int q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object t;

    public /* synthetic */ yz1(y02 y02Var, int i, fd5 fd5Var, jk4 jk4Var, int i2) {
        this.r = y02Var;
        this.p = i;
        this.s = fd5Var;
        this.t = jk4Var;
        this.q = i2;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        Object obj2 = this.t;
        int i = this.q;
        Object obj3 = this.s;
        Object obj4 = this.r;
        switch (b) {
            case u42.s /* 0 */:
                jz1 jz1Var = (jz1) obj;
                jz1Var.getClass();
                return ((y02) obj4).i(jz1Var, new jc5(jz1Var.j(), this.p, (fd5) obj3, (jk4) obj2, null), i);
            default:
                zq3.j((zq3) obj, (ar3) obj3, ((t82) ((hl5) obj4).E.f(new b92(((this.p - r3.o) << 32) | ((i - r3.p) & 4294967295L)), ((k33) obj2).getLayoutDirection())).a);
                return t45.a;
        }
    }

    public /* synthetic */ yz1(hl5 hl5Var, int i, ar3 ar3Var, int i2, k33 k33Var) {
        this.r = hl5Var;
        this.p = i;
        this.s = ar3Var;
        this.q = i2;
        this.t = k33Var;
    }
}
