package defpackage;

import java.time.ZonedDateTime;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class dk implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ boolean p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;

    public /* synthetic */ dk(int i, zf1 zf1Var, g53 g53Var, boolean z) {
        this.o = (byte) 0;
        this.p = z;
        this.r = zf1Var;
        this.q = g53Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        sf2 sf2Var = gl2.g0;
        t45 t45Var = t45.a;
        boolean z = this.p;
        Object obj3 = this.q;
        Object obj4 = this.r;
        switch (b) {
            case u42.s /* 0 */:
                ((Integer) obj2).getClass();
                ik.c(e44.Z(1), (zf1) obj4, (ih1) obj, (g53) obj3, z);
                break;
            case 1:
                ((Integer) obj2).getClass();
                cg0.p((lg0) obj4, z, (g53) obj3, (ih1) obj, e44.Z(1));
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                q1 q1Var = (q1) obj4;
                b80 b80Var = (b80) obj3;
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                if (!ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    ih1Var.X();
                    break;
                } else {
                    rl0.k(w70.t(q1Var, z, b80Var), q1Var == q1.w, ih1Var, 0);
                    break;
                }
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ((Integer) obj2).getClass();
                wm0.a((String) obj4, z, (g53) obj3, (ih1) obj, e44.Z(385));
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                g53 g53Var = (g53) obj3;
                s52 s52Var = (s52) obj4;
                ih1 ih1Var2 = (ih1) obj;
                int intValue2 = ((Integer) obj2).intValue();
                if (!ih1Var2.U(intValue2 & 1, (intValue2 & 3) != 2)) {
                    ih1Var2.X();
                    break;
                } else {
                    g53 E = u42.E(g53Var, 0.0f, fm1.c, 1);
                    y80 a = w80.a(x92.b, g70.B, ih1Var2, 0);
                    int hashCode = Long.hashCode(ih1Var2.T);
                    to3 l = ih1Var2.l();
                    g53 U = w70.U(ih1Var2, E);
                    sb0.d.getClass();
                    ih1Var2.g0();
                    if (ih1Var2.S) {
                        ih1Var2.k(sf2Var);
                    } else {
                        ih1Var2.p0();
                    }
                    lo4.d(c53.t, ih1Var2, a);
                    lo4.d(c53.s, ih1Var2, l);
                    lo4.d(c53.u, ih1Var2, Integer.valueOf(hashCode));
                    lo4.c(ih1Var2);
                    lo4.d(c53.r, ih1Var2, U);
                    ih1Var2.d0(-20031226);
                    Iterator<E> it = s52Var.iterator();
                    while (it.hasNext()) {
                        fm1.d((c43) it.next(), z, ih1Var2, 0);
                    }
                    ih1Var2.q(false);
                    ih1Var2.q(true);
                    break;
                }
            case 5:
                g53 g53Var2 = (g53) obj3;
                ab0 ab0Var = (ab0) obj4;
                ih1 ih1Var3 = (ih1) obj;
                int intValue3 = ((Integer) obj2).intValue();
                if (!ih1Var3.U(intValue3 & 1, (intValue3 & 3) != 2)) {
                    ih1Var3.X();
                    break;
                } else {
                    g53 E2 = u42.E(th4.b(d53.a, 1.0f).f(g53Var2), z ? 16.0f : 0.0f, 0.0f, 2);
                    u44 a2 = t44.a(z ? new np(rm1.g, true, new jp((byte) 1)) : rx0.p, g70.z, ih1Var3, 48);
                    int hashCode2 = Long.hashCode(ih1Var3.T);
                    to3 l2 = ih1Var3.l();
                    g53 U2 = w70.U(ih1Var3, E2);
                    sb0.d.getClass();
                    ih1Var3.g0();
                    if (ih1Var3.S) {
                        ih1Var3.k(sf2Var);
                    } else {
                        ih1Var3.p0();
                    }
                    lo4.d(c53.t, ih1Var3, a2);
                    lo4.d(c53.s, ih1Var3, l2);
                    lo4.d(c53.u, ih1Var3, Integer.valueOf(hashCode2));
                    lo4.c(ih1Var3);
                    lo4.d(c53.r, ih1Var3, U2);
                    ab0Var.e(x44.a, ih1Var3, 6);
                    ih1Var3.q(true);
                    break;
                }
            case 6:
                ((Integer) obj2).getClass();
                ps1.g(e44.Z(1), (ih1) obj, (ZonedDateTime) obj4, (List) obj3, z);
                break;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                ((Integer) obj2).getClass();
                ps1.d((ay) obj4, (List) obj3, z, (ih1) obj, e44.Z(1));
                break;
            default:
                ((Integer) obj2).getClass();
                yb5.f((pb5) obj4, (ve1) obj3, z, (ih1) obj, e44.Z(385));
                break;
        }
        return t45Var;
    }

    public /* synthetic */ dk(q1 q1Var, boolean z, b80 b80Var) {
        this.o = (byte) 2;
        this.r = q1Var;
        this.p = z;
        this.q = b80Var;
    }

    public /* synthetic */ dk(g53 g53Var, s52 s52Var, boolean z) {
        this.o = (byte) 4;
        this.q = g53Var;
        this.r = s52Var;
        this.p = z;
    }

    public /* synthetic */ dk(g53 g53Var, boolean z, ab0 ab0Var) {
        this.o = (byte) 5;
        this.q = g53Var;
        this.p = z;
        this.r = ab0Var;
    }

    public /* synthetic */ dk(Object obj, Object obj2, boolean z, int i, byte b) {
        this.o = b;
        this.r = obj;
        this.q = obj2;
        this.p = z;
    }

    public /* synthetic */ dk(Object obj, boolean z, g53 g53Var, int i, byte b) {
        this.o = b;
        this.r = obj;
        this.p = z;
        this.q = g53Var;
    }
}
