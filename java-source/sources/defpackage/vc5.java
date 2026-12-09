package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class vc5 implements rg1 {
    public final /* synthetic */ List o;
    public final /* synthetic */ s32 p;
    public final /* synthetic */ r40 q;
    public final /* synthetic */ cu1 r;
    public final /* synthetic */ float s;
    public final /* synthetic */ si1 t;
    public final /* synthetic */ k44 u;
    public final /* synthetic */ bg1 v;

    public vc5(List list, s32 s32Var, r40 r40Var, cu1 cu1Var, float f, si1 si1Var, k44 k44Var, bg1 bg1Var) {
        this.o = list;
        this.p = s32Var;
        this.q = r40Var;
        this.r = cu1Var;
        this.s = f;
        this.t = si1Var;
        this.u = k44Var;
        this.v = bg1Var;
    }

    @Override // defpackage.rg1
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        cn2 cn2Var = (cn2) obj;
        int intValue = ((Number) obj2).intValue();
        ih1 ih1Var = (ih1) obj3;
        int intValue2 = ((Number) obj4).intValue();
        if ((intValue2 & 6) == 0) {
            i = (ih1Var.f(cn2Var) ? 4 : 2) | intValue2;
        } else {
            i = intValue2;
        }
        if ((intValue2 & 48) == 0) {
            i |= ih1Var.d(intValue) ? 32 : 16;
        }
        if (ih1Var.U(i & 1, (i & 147) != 146)) {
            fc5 fc5Var = (fc5) this.o.get(intValue);
            ih1Var.d0(-1016640803);
            y80 a = w80.a(new np(12.0f, true, new kp((byte) 0)), g70.B, ih1Var, 6);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l = ih1Var.l();
            g53 U = w70.U(ih1Var, d53.a);
            sb0.d.getClass();
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(gl2.g0);
            } else {
                ih1Var.p0();
            }
            lo4.d(c53.t, ih1Var, a);
            lo4.d(c53.s, ih1Var, l);
            lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
            lo4.c(ih1Var);
            lo4.d(c53.r, ih1Var, U);
            xc5.b(fc5Var, this.p, ih1Var, 0);
            bx6.a(null, new np(12.0f, true, new kp((byte) 0)), new np(16.0f, true, new kp((byte) 0)), null, 0, 0, d7.I(67460881, new uc5(fc5Var, this.q, this.r, this.s, this.t, this.p, this.u, this.v), ih1Var), ih1Var, 1573296, 57);
            ih1Var.q(true);
            ih1Var.q(false);
        } else {
            ih1Var.X();
        }
        return t45.a;
    }
}
