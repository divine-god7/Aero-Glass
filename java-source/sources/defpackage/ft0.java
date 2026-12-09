package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ft0 implements qg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ zf1 p;

    public /* synthetic */ ft0(zf1 zf1Var, byte b) {
        this.o = b;
        this.p = zf1Var;
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        byte b = this.o;
        zf1 zf1Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                ih1 ih1Var = (ih1) obj2;
                int intValue = ((Integer) obj3).intValue();
                ((a00) obj).getClass();
                if (ih1Var.U(intValue & 1, (intValue & 17) != 16)) {
                    c81 c81Var = th4.c;
                    boolean f = ih1Var.f(zf1Var) | ih1Var.d(2);
                    Object P = ih1Var.P();
                    if (f || P == yb0.a) {
                        P = new al(zf1Var, (byte) 11);
                        ih1Var.m0(P);
                    }
                    ik4.a(ih1Var, d7.p(c81Var, (bg1) P));
                } else {
                    ih1Var.X();
                }
                return t45.a;
            default:
                k33 k33Var = (k33) obj;
                d33 d33Var = (d33) obj2;
                od0 od0Var = (od0) obj3;
                k33Var.getClass();
                d33Var.getClass();
                int intValue2 = ((Number) zf1Var.a()).intValue();
                if (intValue2 < 0) {
                    intValue2 = 0;
                }
                long j = od0Var.a;
                boolean c = od0.c(j);
                t31 t31Var = t31.o;
                if (!c || intValue2 == 0) {
                    ar3 e = d33Var.e(j);
                    return k33Var.z0(e.o, e.p, t31Var, new eq(e, (byte) 2));
                }
                int g = od0.g(j) + intValue2;
                int h = od0.h(j);
                if (!((g >= 0) & (h >= 0))) {
                    j72.a("width and height must be >= 0");
                }
                return k33Var.z0(od0.h(j), od0.g(j), t31Var, new hk(d33Var.e(pd0.h(h, h, g, g)), intValue2, (byte) 2));
        }
    }
}
