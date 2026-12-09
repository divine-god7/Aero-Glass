package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class rr0 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ sr0 p;

    public /* synthetic */ rr0(sr0 sr0Var, byte b) {
        this.o = b;
        this.p = sr0Var;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        sr0 sr0Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                n34 n34Var = (n34) x92.s(sr0Var, q34.a);
                gb gbVar = sr0Var.I;
                if (n34Var == null) {
                    if (gbVar != null) {
                        sr0Var.f1(gbVar);
                    }
                    sr0Var.I = null;
                } else if (gbVar == null) {
                    qs1 qs1Var = new qs1(sr0Var);
                    rr0 rr0Var = new rr0(sr0Var, (byte) 1);
                    u73 u73Var = sr0Var.E;
                    boolean z = sr0Var.F;
                    float f = sr0Var.G;
                    m35 m35Var = r34.a;
                    gb gbVar2 = new gb(u73Var, z, f, qs1Var, rr0Var);
                    sr0Var.e1(gbVar2);
                    sr0Var.I = gbVar2;
                }
                return t45.a;
            default:
                return y56.a;
        }
    }
}
