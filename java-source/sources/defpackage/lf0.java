package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class lf0 implements qg1 {
    public final /* synthetic */ byte o = 0;
    public final /* synthetic */ long p;
    public final /* synthetic */ float q;

    public /* synthetic */ lf0(float f, long j) {
        this.q = f;
        this.p = j;
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        byte b = this.o;
        float f = this.q;
        switch (b) {
            case u42.s /* 0 */:
                d52 d52Var = (d52) obj;
                ih1 ih1Var = (ih1) obj2;
                int intValue = ((Integer) obj3).intValue();
                d52Var.getClass();
                if ((intValue & 6) == 0) {
                    intValue |= ih1Var.f(d52Var) ? 4 : 2;
                }
                if (ih1Var.U(intValue & 1, (intValue & 19) != 18)) {
                    r32.a(d52Var, null, th4.k(d53.a, f * 0.4f), this.p, ih1Var, (intValue & 14) | 48, 0);
                } else {
                    ih1Var.X();
                }
                return t45.a;
            default:
                k33 k33Var = (k33) obj;
                d33 d33Var = (d33) obj2;
                k33Var.getClass();
                d33Var.getClass();
                long j = this.p;
                int d0 = k33Var.d0(iy0.b(j));
                int d02 = k33Var.d0(iy0.a(j));
                if (!((d0 >= 0) & (d02 >= 0))) {
                    j72.a("width and height must be >= 0");
                }
                return k33Var.z0(b33.W(r8.o * f), b33.W(r8.p * f), t31.o, new lu0(d33Var.e(pd0.h(d0, d0, d02, d02)), f, (byte) 2));
        }
    }

    public /* synthetic */ lf0(long j, float f) {
        this.p = j;
        this.q = f;
    }
}
