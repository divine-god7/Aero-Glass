package defpackage;

import com.siddastic.launcher.lab.GlassLabActivity;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class sj1 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ GlassLabActivity p;
    public final /* synthetic */ xf2 q;

    public /* synthetic */ sj1(GlassLabActivity glassLabActivity, xf2 xf2Var, byte b) {
        this.o = b;
        this.p = glassLabActivity;
        this.q = xf2Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        xf2 xf2Var = this.q;
        byte b2 = 1;
        switch (b) {
            case u42.s /* 0 */:
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                List list = GlassLabActivity.S;
                if (ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    tw4.a(false, null, false, null, null, d7.I(-567828825, new sj1(this.p, xf2Var, b2), ih1Var), ih1Var, 196608, 31);
                } else {
                    ih1Var.X();
                }
                return t45Var;
            default:
                ih1 ih1Var2 = (ih1) obj;
                int intValue2 = ((Integer) obj2).intValue();
                List list2 = GlassLabActivity.S;
                if (ih1Var2.U(intValue2 & 1, (intValue2 & 3) != 2)) {
                    GlassLabActivity glassLabActivity = this.p;
                    gk2 gk2Var = glassLabActivity.N;
                    if (gk2Var == null) {
                        x92.g0("settings");
                        throw null;
                    }
                    w83 l = u42.l(gk2Var.c, ih1Var2, 0, 7);
                    la5 la5Var = glassLabActivity.M;
                    if (la5Var == null) {
                        x92.g0("wallpapers");
                        throw null;
                    }
                    gk2 gk2Var2 = glassLabActivity.N;
                    if (gk2Var2 == null) {
                        x92.g0("settings");
                        throw null;
                    }
                    xf2 xf2Var2 = (xf2) l.getValue();
                    xf2 xf2Var3 = xf2Var2 == null ? xf2Var : xf2Var2;
                    pd pdVar = glassLabActivity.O;
                    boolean h = ih1Var2.h(glassLabActivity);
                    Object P = ih1Var2.P();
                    if (h || P == yb0.a) {
                        je jeVar = new je(0, glassLabActivity, GlassLabActivity.class, "finish", "finish()V", 0, (byte) 12);
                        ih1Var2.m0(jeVar);
                        P = jeVar;
                    }
                    az6.a(la5Var, gk2Var2, xf2Var3, pdVar, (zf1) ((ah1) P), ih1Var2, 4104);
                } else {
                    ih1Var2.X();
                }
                return t45Var;
        }
    }
}
