package defpackage;

import com.siddastic.launcher.lab.GlassLabActivity;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class az6 {
    public static final void a(la5 la5Var, gk2 gk2Var, xf2 xf2Var, pd pdVar, zf1 zf1Var, ih1 ih1Var, int i) {
        pd pdVar2;
        Object pVar;
        ih1 ih1Var2;
        el1 el1Var;
        Object obj;
        ih1Var.e0(1846849921);
        int i2 = i | (ih1Var.h(la5Var) ? 4 : 2) | (ih1Var.h(gk2Var) ? 32 : 16) | (ih1Var.h(xf2Var) ? 256 : 128) | (ih1Var.h(pdVar) ? 2048 : 1024) | (ih1Var.h(zf1Var) ? 16384 : 8192);
        if (ih1Var.U(i2 & 1, (i2 & 9363) != 9362)) {
            Object P = ih1Var.P();
            Object obj2 = yb0.a;
            Object obj3 = P;
            if (P == obj2) {
                al1 al1Var = new al1(true);
                jp1 jp1Var = xf2Var.L;
                jp1Var.getClass();
                al1Var.a.i(jp1Var.a * 0.08f);
                al1Var.b.i(b33.y(al1.u + jp1Var.b, 0, w70.G(ui1.a)));
                al1Var.c.i(al1.v * jp1Var.c);
                al1Var.d.i(al1.w * jp1Var.d);
                al1Var.f.i((jp1Var.e * 0.35000002f) + 1.0f);
                al1Var.g.i(jp1Var.f * 0.5f);
                al1Var.h.i(jp1Var.g * 0.5f);
                al1Var.i.i(jp1Var.h * 1.5f);
                al1Var.k.i(al1.x * jp1Var.i);
                al1Var.e.i(jp1Var.j);
                al1Var.j.i(jp1Var.k);
                al1Var.p.i(jp1Var.l);
                al1Var.o.i(jp1Var.m);
                al1Var.n.setValue(jp1Var.n ? dl1.p : dl1.o);
                ih1Var.m0(al1Var);
                obj3 = al1Var;
            }
            al1 al1Var2 = (al1) obj3;
            Object P2 = ih1Var.P();
            if (P2 == obj2) {
                P2 = kp0.y(ih1Var);
                ih1Var.m0(P2);
            }
            ai0 ai0Var = (ai0) P2;
            jp1 c = al1Var2.c();
            boolean h = ih1Var.h(gk2Var) | ih1Var.f(c);
            Object P3 = ih1Var.P();
            ne0 ne0Var = null;
            if (h || P3 == obj2) {
                P3 = new x7(gk2Var, c, ne0Var, (byte) 5);
                ih1Var.m0(P3);
            }
            kp0.n((pg1) P3, ih1Var, c);
            mo1 T = kp0.T(xf2Var.b, xf2Var.a, ih1Var);
            mo1 mo1Var = (mo1) al1Var2.q.getValue();
            if (mo1Var == null) {
                mo1Var = T;
            }
            boolean b = al1Var2.b();
            mo1 mo1Var2 = mo1Var;
            el1 b2 = kl1.b(mo1Var2, b, false, ih1Var, 0, 12);
            Object P4 = ih1Var.P();
            if (P4 == obj2) {
                P4 = new el1();
                ih1Var.m0(P4);
            }
            el1 el1Var2 = (el1) P4;
            Object P5 = ih1Var.P();
            if (P5 == obj2) {
                P5 = new ti1(el1Var2, al1Var2, (byte) 2);
                ih1Var.m0(P5);
            }
            kp0.t((zf1) P5, ih1Var);
            Object P6 = ih1Var.P();
            if (P6 == obj2) {
                P6 = ux5.x(null);
                ih1Var.m0(P6);
            }
            w83 w83Var = (w83) P6;
            Object j = ih1Var.j(rt2.a);
            Object obj4 = j instanceof GlassLabActivity ? (GlassLabActivity) j : null;
            boolean h2 = ih1Var.h(obj4) | ((i2 & 7168) == 2048 || ih1Var.h(pdVar));
            Object P7 = ih1Var.P();
            if (h2 || P7 == obj2) {
                ih1Var2 = ih1Var;
                el1Var = el1Var2;
                obj = obj4;
                pVar = new p(obj, (Object) pdVar, (Object) w83Var, ne0Var, (byte) 9);
                pdVar2 = pdVar;
                ih1Var2.m0(pVar);
            } else {
                pdVar2 = pdVar;
                pVar = P7;
                ih1Var2 = ih1Var;
                el1Var = el1Var2;
                obj = obj4;
            }
            kp0.o(pdVar2, obj, (pg1) pVar, ih1Var2);
            if (!al1Var2.b()) {
                b2 = el1Var;
            }
            kl1.a(mo1Var2, b2, 0.0f, a27.b(xf2Var), c, d7.I(298344692, new uj1(la5Var, al1Var2, T, xf2Var, ai0Var, gk2Var, zf1Var, w83Var), ih1Var2), ih1Var2, 196608, 4);
        } else {
            pdVar2 = pdVar;
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new nl(la5Var, gk2Var, xf2Var, pdVar2, zf1Var, i, (byte) 5);
        }
    }
}
