package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class lk5 implements qg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ boolean p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;

    public /* synthetic */ lk5(si1 si1Var, boolean z, bg1 bg1Var) {
        this.o = (byte) 2;
        this.q = si1Var;
        this.p = z;
        this.r = bg1Var;
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        boolean z;
        ih1 ih1Var;
        byte b = this.o;
        d53 d53Var = d53.a;
        t45 t45Var = t45.a;
        Object obj4 = this.r;
        Object obj5 = this.q;
        switch (b) {
            case u42.s /* 0 */:
                vd5 vd5Var = (vd5) obj5;
                gc5 gc5Var = (gc5) obj4;
                ih1 ih1Var2 = (ih1) obj2;
                int intValue = ((Integer) obj3).intValue();
                ((a00) obj).getClass();
                if (!ih1Var2.U(intValue & 1, (intValue & 17) != 16)) {
                    ih1Var2.X();
                    break;
                } else {
                    fl5.c(vd5Var.b, gc5Var, this.p, th4.c, ih1Var2, 3072);
                    break;
                }
            case 1:
                gr4 gr4Var = uf2.a;
                zb3 zb3Var = (zb3) obj5;
                te0 te0Var = (te0) obj4;
                e00 e00Var = (e00) obj;
                ih1 ih1Var3 = (ih1) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                e00Var.getClass();
                if ((intValue2 & 6) == 0) {
                    intValue2 |= ih1Var3.f(e00Var) ? 4 : 2;
                }
                if (!ih1Var3.U(intValue2 & 1, (intValue2 & 19) != 18)) {
                    ih1Var3.X();
                    break;
                } else {
                    boolean z2 = ey0.a(e00Var.c(), cg0.K) >= 0;
                    g53 d = th4.d(d53Var, 1.0f);
                    u44 a = t44.a(z2 ? x92.f : x92.d, g70.z, ih1Var3, 48);
                    int hashCode = Long.hashCode(ih1Var3.T);
                    to3 l = ih1Var3.l();
                    g53 U = w70.U(ih1Var3, d);
                    sb0.d.getClass();
                    ih1Var3.g0();
                    if (ih1Var3.S) {
                        ih1Var3.k(gl2.g0);
                    } else {
                        ih1Var3.p0();
                    }
                    lo4.d(c53.t, ih1Var3, a);
                    lo4.d(c53.s, ih1Var3, l);
                    lo4.d(c53.u, ih1Var3, Integer.valueOf(hashCode));
                    lo4.c(ih1Var3);
                    lo4.d(c53.r, ih1Var3, U);
                    boolean z3 = zb3Var != null;
                    boolean z4 = this.p;
                    if (z2) {
                        ih1Var3.d0(1404942232);
                        z = z4;
                        cg0.r((d52) uf2.K.getValue(), ho4.d(2131755375, ih1Var3), z3, te0Var.g, false, z, ih1Var3, 0, 16);
                        ih1Var = ih1Var3;
                        ih1Var.q(false);
                    } else {
                        z = z4;
                        ih1Var = ih1Var3;
                        ih1Var.d0(1405308373);
                        ih1Var.q(false);
                    }
                    cg0.r((zb3Var == null || !zb3Var.d) ? (d52) uf2.H.getValue() : (d52) uf2.I.getValue(), ho4.d((zb3Var == null || !zb3Var.d) ? 2131755226 : 2131755224, ih1Var), z3, te0Var.e, true, z, ih1Var, 24576, 0);
                    if (z2) {
                        ih1Var.d0(1405877409);
                        cg0.r(uf2.h(), ho4.d(2131755368, ih1Var), z3, te0Var.f, false, z, ih1Var, 0, 16);
                        ih1Var.q(false);
                    } else {
                        ih1Var.d0(1406234901);
                        ih1Var.q(false);
                    }
                    ih1Var.q(true);
                    break;
                }
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                si1 si1Var = (si1) obj5;
                bg1 bg1Var = (bg1) obj4;
                ih1 ih1Var4 = (ih1) obj2;
                int intValue3 = ((Integer) obj3).intValue();
                ((cn2) obj).getClass();
                if (!ih1Var4.U(intValue3 & 1, (intValue3 & 17) != 16)) {
                    ih1Var4.X();
                    break;
                } else {
                    String d2 = ho4.d(2131756145, ih1Var4);
                    boolean f = ih1Var4.f(bg1Var);
                    boolean z5 = this.p;
                    boolean g = ih1Var4.g(z5) | f;
                    Object P = ih1Var4.P();
                    if (g || P == yb0.a) {
                        P = new nf0((byte) 1, bg1Var, z5);
                        ih1Var4.m0(P);
                    }
                    zk1.f(si1Var, d2, z5, (zf1) P, ih1Var4, 0);
                    break;
                }
                break;
            default:
                ll1 ll1Var = (ll1) obj5;
                String str = (String) obj4;
                w44 w44Var = (w44) obj;
                ih1 ih1Var5 = (ih1) obj2;
                int intValue4 = ((Integer) obj3).intValue();
                w44Var.getClass();
                if ((intValue4 & 6) == 0) {
                    intValue4 |= ih1Var5.f(w44Var) ? 4 : 2;
                }
                if (!ih1Var5.U(intValue4 & 1, (intValue4 & 19) != 18)) {
                    ih1Var5.X();
                    break;
                } else {
                    nv4.b(str, w44Var.a(d53Var), this.p ? ll1Var.f : ll1Var.e, 0L, 0L, null, 0L, 0, false, 0, 0, uo.f, ih1Var5, 0, 0, 131064);
                    break;
                }
        }
        return t45Var;
    }

    public /* synthetic */ lk5(Object obj, Object obj2, boolean z, byte b) {
        this.o = b;
        this.q = obj;
        this.r = obj2;
        this.p = z;
    }

    public /* synthetic */ lk5(boolean z, ll1 ll1Var, String str) {
        this.o = (byte) 3;
        this.p = z;
        this.q = ll1Var;
        this.r = str;
    }
}
