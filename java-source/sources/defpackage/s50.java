package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class s50 implements rg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;

    public /* synthetic */ s50(si1 si1Var, Object obj, byte b) {
        this.o = b;
        this.q = si1Var;
        this.p = obj;
    }

    @Override // defpackage.rg1
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        int i2;
        int i3;
        int i4;
        byte b = this.o;
        g70 g70Var = yb0.a;
        d53 d53Var = d53.a;
        t45 t45Var = t45.a;
        Object obj5 = this.p;
        Object obj6 = this.q;
        switch (b) {
            case u42.s /* 0 */:
                o50 o50Var = (o50) obj5;
                si1 si1Var = (si1) obj6;
                yf yfVar = (yf) obj;
                int intValue = ((Integer) obj2).intValue();
                ih1 ih1Var = (ih1) obj3;
                int intValue2 = ((Integer) obj4).intValue();
                yfVar.getClass();
                if ((intValue2 & 6) == 0) {
                    i = intValue2 | ((intValue2 & 8) == 0 ? ih1Var.f(yfVar) : ih1Var.h(yfVar) ? 4 : 2);
                } else {
                    i = intValue2;
                }
                if ((intValue2 & 48) == 0) {
                    i |= ih1Var.d(intValue) ? 32 : 16;
                }
                if (ih1Var.U(i & 1, (i & 147) != 146)) {
                    c81 c81Var = th4.c;
                    i33 c = wz.c(g70.t, false);
                    int hashCode = Long.hashCode(ih1Var.T);
                    to3 l = ih1Var.l();
                    g53 U = w70.U(ih1Var, c81Var);
                    sb0.d.getClass();
                    ih1Var.g0();
                    if (ih1Var.S) {
                        ih1Var.k(gl2.g0);
                    } else {
                        ih1Var.p0();
                    }
                    lo4.d(c53.t, ih1Var, c);
                    lo4.d(c53.s, ih1Var, l);
                    lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
                    lo4.c(ih1Var);
                    lo4.d(c53.r, ih1Var, U);
                    y50.d(o50Var, intValue, si1Var, yfVar, null, ih1Var, (i & 112) | ((i << 9) & 7168), 16);
                    ih1Var.q(true);
                } else {
                    ih1Var.X();
                }
                return t45Var;
            case 1:
                u32 u32Var = (u32) obj5;
                s32 s32Var = (s32) obj6;
                bk bkVar = (bk) obj;
                ey0 ey0Var = (ey0) obj2;
                ih1 ih1Var2 = (ih1) obj3;
                int intValue3 = ((Integer) obj4).intValue();
                bkVar.getClass();
                if ((intValue3 & 6) == 0) {
                    i2 = intValue3 | (ih1Var2.f(bkVar) ? 4 : 2);
                } else {
                    i2 = intValue3;
                }
                if ((intValue3 & 48) == 0) {
                    i2 |= ih1Var2.c(ey0Var.o) ? 32 : 16;
                }
                if (ih1Var2.U(i2 & 1, (i2 & 147) != 146)) {
                    rk.d(u32Var.a, bkVar, s32Var, null, ey0Var.o, ih1Var2, ((i2 << 3) & 112) | ((i2 << 9) & 57344));
                } else {
                    ih1Var2.X();
                }
                return t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                si1 si1Var2 = (si1) obj6;
                w83 w83Var = (w83) obj5;
                yf yfVar2 = (yf) obj;
                i60 i60Var = (i60) obj2;
                ih1 ih1Var3 = (ih1) obj3;
                int intValue4 = ((Integer) obj4).intValue();
                yfVar2.getClass();
                i60Var.getClass();
                if ((intValue4 & 6) == 0) {
                    i3 = intValue4 | ((intValue4 & 8) == 0 ? ih1Var3.f(yfVar2) : ih1Var3.h(yfVar2) ? 4 : 2);
                } else {
                    i3 = intValue4;
                }
                if ((intValue4 & 48) == 0) {
                    i3 |= (intValue4 & 64) == 0 ? ih1Var3.f(i60Var) : ih1Var3.h(i60Var) ? 32 : 16;
                }
                if (ih1Var3.U(i3 & 1, (i3 & 147) != 146)) {
                    vy3 vy3Var = i60Var.a;
                    ih1Var3.d0(219384426);
                    ArrayList arrayList = i60Var.b;
                    ArrayList arrayList2 = new ArrayList(w70.s(arrayList, 10));
                    int size = arrayList.size();
                    int i5 = 0;
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj7 = arrayList.get(i6);
                        i6++;
                        int i7 = i5 + 1;
                        if (i5 < 0) {
                            w70.g0();
                            throw null;
                        }
                        String str = (String) obj7;
                        d52 e = i5 == i60Var.c ? uf2.e() : null;
                        vy3 vy3Var2 = vy3Var;
                        boolean d = ((i3 & 112) == 32 || ((i3 & 64) != 0 && ih1Var3.h(i60Var))) | ih1Var3.d(i5);
                        Object P = ih1Var3.P();
                        if (d || P == g70Var) {
                            P = new oq1(i60Var, i5, w83Var, (byte) 4);
                            ih1Var3.m0(P);
                        }
                        arrayList2.add(new c43(str, null, e, null, (zf1) P, 26));
                        vy3Var = vy3Var2;
                        i5 = i7;
                    }
                    vy3 vy3Var3 = vy3Var;
                    ih1Var3.q(false);
                    s52 Y = o35.Y(arrayList2);
                    g53 V = kp0.V(d53Var, "gestureMenu");
                    Object P2 = ih1Var3.P();
                    if (P2 == g70Var) {
                        P2 = new by1(w83Var, (byte) 24);
                        ih1Var3.m0(P2);
                    }
                    fm1.c(vy3Var3, Y, si1Var2, (zf1) P2, null, V, 0.0f, yfVar2, false, false, ih1Var3, ((i3 << 21) & 29360128) | 199680, 848);
                } else {
                    ih1Var3.X();
                }
                return t45Var;
            default:
                si1 si1Var3 = (si1) obj6;
                bg1 bg1Var = (bg1) obj5;
                yf yfVar3 = (yf) obj;
                vy3 vy3Var4 = (vy3) obj2;
                ih1 ih1Var4 = (ih1) obj3;
                int intValue5 = ((Integer) obj4).intValue();
                yfVar3.getClass();
                vy3Var4.getClass();
                if ((intValue5 & 6) == 0) {
                    i4 = ((intValue5 & 8) == 0 ? ih1Var4.f(yfVar3) : ih1Var4.h(yfVar3) ? 4 : 2) | intValue5;
                } else {
                    i4 = intValue5;
                }
                if ((intValue5 & 48) == 0) {
                    i4 |= ih1Var4.f(vy3Var4) ? 32 : 16;
                }
                if (ih1Var4.U(i4 & 1, (i4 & 147) != 146)) {
                    String d2 = ho4.d(2131755406, ih1Var4);
                    String d3 = ho4.d(2131755405, ih1Var4);
                    d52 d52Var = (d52) uf2.z.getValue();
                    String d4 = ho4.d(2131755428, ih1Var4);
                    g53 V2 = kp0.V(d53Var, "homeEditMenuTip");
                    boolean f = ih1Var4.f(bg1Var);
                    Object P3 = ih1Var4.P();
                    if (f || P3 == g70Var) {
                        P3 = new hi(bg1Var, (byte) 18);
                        ih1Var4.m0(P3);
                    }
                    ym1.c(vy3Var4, d2, d3, d52Var, d4, si1Var3, (zf1) P3, V2, yfVar3, ih1Var4, ((i4 >> 3) & 14) | 12582912 | ((i4 << 24) & 234881024));
                } else {
                    ih1Var4.X();
                }
                return t45Var;
        }
    }

    public /* synthetic */ s50(Object obj, Object obj2, byte b) {
        this.o = b;
        this.p = obj;
        this.q = obj2;
    }
}
