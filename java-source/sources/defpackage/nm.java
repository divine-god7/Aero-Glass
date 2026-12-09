package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class nm implements rg1 {
    public final /* synthetic */ List o;
    public final /* synthetic */ float p;
    public final /* synthetic */ float q;
    public final /* synthetic */ pg1 r;
    public final /* synthetic */ long s;
    public final /* synthetic */ s32 t;

    public nm(List list, float f, float f2, pg1 pg1Var, long j, s32 s32Var) {
        this.o = list;
        this.p = f;
        this.q = f2;
        this.r = pg1Var;
        this.s = j;
        this.t = s32Var;
    }

    @Override // defpackage.rg1
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        boolean z;
        Object obj5 = (cn2) obj;
        int intValue = ((Number) obj2).intValue();
        ih1 ih1Var = (ih1) obj3;
        int intValue2 = ((Number) obj4).intValue();
        if ((intValue2 & 6) == 0) {
            i = (ih1Var.f(obj5) ? 4 : 2) | intValue2;
        } else {
            i = intValue2;
        }
        if ((intValue2 & 48) == 0) {
            i |= ih1Var.d(intValue) ? 32 : 16;
        }
        if (ih1Var.U(i & 1, (i & 147) != 146)) {
            bk bkVar = (bk) this.o.get(intValue);
            ih1Var.d0(-1155419471);
            Object P = ih1Var.P();
            Object obj6 = yb0.a;
            if (P == obj6) {
                P = ux5.x(vy3.e);
                ih1Var.m0(P);
            }
            w83 w83Var = (w83) P;
            Object P2 = ih1Var.P();
            if (P2 == obj6) {
                P2 = ru3.e(ih1Var);
            }
            u73 u73Var = (u73) P2;
            d53 d53Var = d53.a;
            g53 d = th4.d(d53Var, 1.0f);
            float[] fArr = qm.a;
            g53 e = th4.e(d, 72.0f);
            float f = this.p;
            boolean c = ih1Var.c(f);
            float f2 = this.q;
            boolean c2 = c | ih1Var.c(f2);
            Object P3 = ih1Var.P();
            if (c2 || P3 == obj6) {
                P3 = new km(f, f2, this.s);
                ih1Var.m0(P3);
            }
            g53 p = d7.p(e, (bg1) P3);
            t34 t34Var = new t34(0);
            Object obj7 = this.r;
            boolean f3 = ih1Var.f(obj7) | ih1Var.f(bkVar);
            Object P4 = ih1Var.P();
            if (f3 || P4 == obj6) {
                P4 = new lm(obj7, bkVar, w83Var, (byte) 0);
                ih1Var.m0(P4);
            }
            g53 o = e44.o(p, u73Var, false, t34Var, (zf1) P4, 12);
            Object P5 = ih1Var.P();
            if (P5 == obj6) {
                P5 = xa.q;
                ih1Var.m0(P5);
            }
            g53 b = va4.b(o, true, (bg1) P5);
            u44 a = t44.a(new np(17.0f, true, new kp((byte) 0)), g70.z, ih1Var, 54);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l = ih1Var.l();
            g53 U = w70.U(ih1Var, b);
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
            Object P6 = ih1Var.P();
            if (P6 == obj6) {
                z = true;
                P6 = new ya(w83Var, (byte) 1);
                ih1Var.m0(P6);
            } else {
                z = true;
            }
            rk.a(bkVar, this.t, o35.O(d7.F(d53Var, (bg1) P6), u73Var), 48.0f, false, ih1Var, 3072, 16);
            nv4.b(bkVar.b, null, 0L, 0L, 0L, null, 0L, 2, false, 1, 0, iw4.a(uo.f, 0L, 0L, null, null, 0L, li5.s, 0L, null, 0, 16769023), ih1Var, 0, 24960, 110590);
            ih1Var.q(z);
            ih1Var.q(false);
        } else {
            ih1Var.X();
        }
        return t45.a;
    }
}
