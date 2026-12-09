package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class v32 implements rg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ bg1 p;
    public final /* synthetic */ si1 q;
    public final /* synthetic */ zf1 r;

    public /* synthetic */ v32(bg1 bg1Var, si1 si1Var, zf1 zf1Var, byte b) {
        this.o = b;
        this.p = bg1Var;
        this.q = si1Var;
        this.r = zf1Var;
    }

    @Override // defpackage.rg1
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        byte b = this.o;
        t45 t45Var = t45.a;
        d53 d53Var = d53.a;
        g70 g70Var = yb0.a;
        bg1 bg1Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                yf yfVar = (yf) obj;
                u32 u32Var = (u32) obj2;
                ih1 ih1Var = (ih1) obj3;
                int intValue = ((Integer) obj4).intValue();
                yfVar.getClass();
                u32Var.getClass();
                String str = u32Var.b;
                String e = ho4.e(2131756115, new Object[]{str}, ih1Var);
                String e2 = ho4.e(2131756113, new Object[]{str}, ih1Var);
                String d = ho4.d(2131756116, ih1Var);
                String d2 = ho4.d(2131756114, ih1Var);
                g53 V = kp0.V(d53Var, "iconPackOffer");
                boolean f = ih1Var.f(bg1Var) | ih1Var.h(u32Var);
                Object P = ih1Var.P();
                if (f || P == g70Var) {
                    P = new w32(bg1Var, u32Var, (byte) 0);
                    ih1Var.m0(P);
                }
                si1 si1Var = this.q;
                zf1 zf1Var = this.r;
                rm1.a(e, d, (zf1) P, si1Var, zf1Var, V, e2, d2, zf1Var, yfVar, d7.I(-2124067929, new pw2(u32Var, (byte) 11), ih1Var), ih1Var, ((intValue << 27) & 1879048192) | 196608, 0);
                break;
            default:
                yf yfVar2 = (yf) obj;
                dm3 dm3Var = (dm3) obj2;
                ih1 ih1Var2 = (ih1) obj3;
                int intValue2 = ((Integer) obj4).intValue();
                yfVar2.getClass();
                dm3Var.getClass();
                if ((intValue2 & 6) == 0) {
                    i = ((intValue2 & 8) == 0 ? ih1Var2.f(yfVar2) : ih1Var2.h(yfVar2) ? 4 : 2) | intValue2;
                } else {
                    i = intValue2;
                }
                if ((intValue2 & 48) == 0) {
                    i |= ih1Var2.f(dm3Var) ? 32 : 16;
                }
                if (!ih1Var2.U(i & 1, (i & 147) != 146)) {
                    ih1Var2.X();
                    break;
                } else {
                    af1 af1Var = (af1) dm3Var.o;
                    vy3 vy3Var = (vy3) dm3Var.p;
                    String d3 = ho4.d(2131756081, ih1Var2);
                    d52 d52Var = (d52) uf2.r.getValue();
                    boolean f2 = ih1Var2.f(bg1Var) | ih1Var2.f(af1Var);
                    Object P2 = ih1Var2.P();
                    if (f2 || P2 == g70Var) {
                        P2 = new qq3((Object) bg1Var, (Object) af1Var, (byte) 5);
                        ih1Var2.m0(P2);
                    }
                    fm1.c(vy3Var, o35.Y(w70.Q(new c43(d3, null, d52Var, null, (zf1) P2, 18))), this.q, this.r, null, kp0.V(d53Var, "spotlightPinMenu"), 0.0f, yfVar2, false, false, ih1Var2, ((i << 21) & 29360128) | 196608, 848);
                    break;
                }
        }
        return t45Var;
    }
}
