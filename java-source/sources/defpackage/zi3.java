package defpackage;

import com.siddastic.launcher.overlay.OverlayService;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class zi3 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ ab0 p;
    public final /* synthetic */ xf2 q;

    public /* synthetic */ zi3(ab0 ab0Var, xf2 xf2Var, byte b) {
        this.o = b;
        this.p = ab0Var;
        this.q = xf2Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        xf2 xf2Var = this.q;
        ab0 ab0Var = this.p;
        byte b2 = 1;
        switch (b) {
            case u42.s /* 0 */:
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                aj3 aj3Var = OverlayService.R;
                if (!ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    ih1Var.X();
                    break;
                } else {
                    Object P = ih1Var.P();
                    if (P == yb0.a) {
                        P = new el1();
                        ih1Var.m0(P);
                    }
                    kl1.a(mo1.o, (el1) P, 0.0f, null, null, d7.I(-1445224533, new zi3(ab0Var, xf2Var, b2), ih1Var), ih1Var, 196662, 28);
                    break;
                }
            default:
                ih1 ih1Var2 = (ih1) obj;
                int intValue2 = ((Integer) obj2).intValue();
                aj3 aj3Var2 = OverlayService.R;
                if (!ih1Var2.U(1 & intValue2, (intValue2 & 3) != 2)) {
                    ih1Var2.X();
                    break;
                } else {
                    ab0Var.e(xf2Var, ih1Var2, 0);
                    break;
                }
        }
        return t45Var;
    }
}
