package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class mc5 implements qg1 {
    public final /* synthetic */ byte o = 0;
    public final /* synthetic */ cu1 p;
    public final /* synthetic */ ArrayList q;
    public final /* synthetic */ r40 r;
    public final /* synthetic */ si1 s;
    public final /* synthetic */ bg1 t;
    public final /* synthetic */ s32 u;
    public final /* synthetic */ k44 v;
    public final /* synthetic */ bg1 w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;

    public /* synthetic */ mc5(cu1 cu1Var, bp2 bp2Var, ArrayList arrayList, r40 r40Var, si1 si1Var, bg1 bg1Var, ad5 ad5Var, s32 s32Var, k44 k44Var, bg1 bg1Var2) {
        this.p = cu1Var;
        this.x = bp2Var;
        this.q = arrayList;
        this.r = r40Var;
        this.s = si1Var;
        this.t = bg1Var;
        this.y = ad5Var;
        this.u = s32Var;
        this.v = k44Var;
        this.w = bg1Var2;
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        byte b = this.o;
        t45 t45Var = t45.a;
        Object obj4 = this.y;
        Object obj5 = this.x;
        switch (b) {
            case u42.s /* 0 */:
                bd5 bd5Var = (bd5) obj5;
                bg1 bg1Var = (bg1) obj4;
                ih1 ih1Var = (ih1) obj2;
                int intValue = ((Integer) obj3).intValue();
                ((z80) obj).getClass();
                if (!ih1Var.U(intValue & 1, (intValue & 17) != 16)) {
                    ih1Var.X();
                    break;
                } else {
                    g53 n = th4.n(th4.r(th4.c, 3), 0.0f, 720.0f, 1);
                    y80 a = w80.a(new np(12.0f, true, new kp((byte) 0)), g70.B, ih1Var, 6);
                    int hashCode = Long.hashCode(ih1Var.T);
                    to3 l = ih1Var.l();
                    g53 U = w70.U(ih1Var, n);
                    sb0.d.getClass();
                    ih1Var.g0();
                    boolean z = ih1Var.S;
                    sf2 sf2Var = gl2.g0;
                    if (z) {
                        ih1Var.k(sf2Var);
                    } else {
                        ih1Var.p0();
                    }
                    eb0 eb0Var = c53.t;
                    lo4.d(eb0Var, ih1Var, a);
                    eb0 eb0Var2 = c53.s;
                    lo4.d(eb0Var2, ih1Var, l);
                    Integer valueOf = Integer.valueOf(hashCode);
                    eb0 eb0Var3 = c53.u;
                    lo4.d(eb0Var3, ih1Var, valueOf);
                    lo4.c(ih1Var);
                    eb0 eb0Var4 = c53.r;
                    lo4.d(eb0Var4, ih1Var, U);
                    boolean z2 = bd5Var instanceof ad5;
                    ad5 ad5Var = z2 ? (ad5) bd5Var : null;
                    String str = ad5Var != null ? ad5Var.a : null;
                    if (str == null) {
                        str = "";
                    }
                    String str2 = str;
                    String d = ho4.d(2131756091, ih1Var);
                    String d2 = ho4.d(2131756083, ih1Var);
                    g53 V = kp0.V(d53.a, "widgetSearch");
                    bg1 bg1Var2 = this.t;
                    si1 si1Var = this.s;
                    dz6.a(str2, bg1Var2, d, d2, si1Var, null, V, null, true, null, false, false, ih1Var, 102236160, 3744);
                    g53 d3 = th4.d(new wl2(1.0f, true), 1.0f);
                    i33 c = wz.c(g70.p, false);
                    int hashCode2 = Long.hashCode(ih1Var.T);
                    to3 l2 = ih1Var.l();
                    g53 U2 = w70.U(ih1Var, d3);
                    ih1Var.g0();
                    if (ih1Var.S) {
                        ih1Var.k(sf2Var);
                    } else {
                        ih1Var.p0();
                    }
                    lo4.d(eb0Var, ih1Var, c);
                    lo4.d(eb0Var2, ih1Var, l2);
                    ru3.u(hashCode2, ih1Var, eb0Var3, ih1Var);
                    lo4.d(eb0Var4, ih1Var, U2);
                    if (z2) {
                        ad5 ad5Var2 = (ad5) bd5Var;
                        boolean isEmpty = ad5Var2.b.isEmpty();
                        ArrayList arrayList = this.q;
                        if (isEmpty && arrayList.isEmpty()) {
                            ih1Var.d0(-487292459);
                            xc5.e(ho4.d(2131756086, ih1Var), ih1Var, 0);
                            ih1Var.q(false);
                        } else {
                            ih1Var.d0(-487287466);
                            xc5.c(ad5Var2, arrayList, si1Var, this.u, this.v, this.w, bg1Var, this.p, this.r, ih1Var, 0);
                            ih1Var.q(false);
                        }
                    } else {
                        ih1Var.d0(-487296575);
                        xc5.e(ho4.d(2131756085, ih1Var), ih1Var, 0);
                        ih1Var.q(false);
                    }
                    ih1Var.q(true);
                    ih1Var.q(true);
                    break;
                }
                break;
            default:
                bp2 bp2Var = (bp2) obj5;
                final ad5 ad5Var3 = (ad5) obj4;
                e00 e00Var = (e00) obj;
                ih1 ih1Var2 = (ih1) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                e00Var.getClass();
                if ((intValue2 & 6) == 0) {
                    intValue2 |= ih1Var2.f(e00Var) ? 4 : 2;
                }
                if (!ih1Var2.U(intValue2 & 1, (intValue2 & 19) != 18)) {
                    ih1Var2.X();
                    break;
                } else {
                    float c2 = e00Var.c();
                    final cu1 cu1Var = this.p;
                    final float f = (c2 - (12.0f * (r11 - 1))) / cu1Var.a;
                    g53 V2 = kp0.V(th4.c, "widgetList");
                    gk3 c3 = u42.c(0.0f, 24.0f, 7);
                    np npVar = new np(24.0f, true, new kp((byte) 0));
                    final ArrayList arrayList2 = this.q;
                    boolean h = ih1Var2.h(arrayList2) | ih1Var2.c(f);
                    final r40 r40Var = this.r;
                    boolean f2 = h | ih1Var2.f(r40Var);
                    final si1 si1Var2 = this.s;
                    boolean f3 = f2 | ih1Var2.f(si1Var2);
                    final bg1 bg1Var3 = this.t;
                    boolean f4 = ih1Var2.f(null) | f3 | ih1Var2.f(bg1Var3) | ih1Var2.f(null) | ih1Var2.f(ad5Var3);
                    final s32 s32Var = this.u;
                    boolean f5 = f4 | ih1Var2.f(s32Var) | ih1Var2.f(cu1Var);
                    final k44 k44Var = this.v;
                    boolean h2 = f5 | ih1Var2.h(k44Var);
                    final bg1 bg1Var4 = this.w;
                    boolean f6 = h2 | ih1Var2.f(bg1Var4);
                    Object P = ih1Var2.P();
                    if (f6 || P == yb0.a) {
                        P = new bg1() { // from class: rc5
                            @Override // defpackage.bg1
                            public final Object k(Object obj6) {
                                ro2 ro2Var = (ro2) obj6;
                                ro2Var.getClass();
                                ArrayList arrayList3 = arrayList2;
                                boolean isEmpty2 = arrayList3.isEmpty();
                                float f7 = f;
                                r40 r40Var2 = r40Var;
                                si1 si1Var3 = si1Var2;
                                if (!isEmpty2) {
                                    ro2.c0(ro2Var, "liquid-glass", new ab0(-775928090, true, new sc5(arrayList3, f7, r40Var2, si1Var3, bg1Var3, (byte) 0)), 2);
                                }
                                s52 s52Var = ad5Var3.b;
                                tc5 tc5Var = tc5.v;
                                ro2Var.d0(s52Var.size(), new jj(s52Var), new jj(s52Var, (byte) 10), new ab0(802480018, true, new vc5(s52Var, s32Var, r40Var2, cu1Var, f7, si1Var3, k44Var, bg1Var4)));
                                return t45.a;
                            }
                        };
                        ih1Var2.m0(P);
                    }
                    f27.a(24966, 488, npVar, null, null, (bg1) P, ih1Var2, bp2Var, V2, null, c3, false);
                    break;
                }
                break;
        }
        return t45Var;
    }

    public /* synthetic */ mc5(bd5 bd5Var, bg1 bg1Var, si1 si1Var, ArrayList arrayList, s32 s32Var, k44 k44Var, bg1 bg1Var2, bg1 bg1Var3, cu1 cu1Var, r40 r40Var) {
        this.x = bd5Var;
        this.t = bg1Var;
        this.s = si1Var;
        this.q = arrayList;
        this.u = s32Var;
        this.v = k44Var;
        this.w = bg1Var2;
        this.y = bg1Var3;
        this.p = cu1Var;
        this.r = r40Var;
    }
}
