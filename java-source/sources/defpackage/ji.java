package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ji implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object t;
    public final /* synthetic */ lg1 u;
    public final /* synthetic */ boolean v;

    public /* synthetic */ ji(bg1 bg1Var, bg1 bg1Var2, si1 si1Var, al1 al1Var, wl1 wl1Var, mo1 mo1Var, boolean z) {
        this.o = (byte) 2;
        this.p = al1Var;
        this.q = wl1Var;
        this.r = bg1Var;
        this.s = si1Var;
        this.t = mo1Var;
        this.v = z;
        this.u = bg1Var2;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        byte b2 = 11;
        t45 t45Var = t45.a;
        lg1 lg1Var = this.u;
        Object obj2 = this.t;
        Object obj3 = this.s;
        Object obj4 = this.r;
        Object obj5 = this.q;
        Object obj6 = this.p;
        byte b3 = 2;
        byte b4 = 1;
        switch (b) {
            case u42.s /* 0 */:
                final s52 s52Var = (s52) obj6;
                s52 s52Var2 = (s52) obj5;
                final rp3 rp3Var = (rp3) obj4;
                final s32 s32Var = (s32) obj3;
                final pg1 pg1Var = (pg1) obj2;
                final pg1 pg1Var2 = (pg1) lg1Var;
                ro2 ro2Var = (ro2) obj;
                ro2Var.getClass();
                if (!s52Var.isEmpty()) {
                    ro2.c0(ro2Var, "suggestionsTitle", as5.a, 2);
                    final byte b5 = 1;
                    ro2.c0(ro2Var, "suggestionsRow", new ab0(-132275651, true, new qg1() { // from class: oi
                        @Override // defpackage.qg1
                        public final Object e(Object obj7, Object obj8, Object obj9) {
                            byte b6 = b5;
                            t45 t45Var2 = t45.a;
                            switch (b6) {
                                case u42.s /* 0 */:
                                    ih1 ih1Var = (ih1) obj8;
                                    int intValue = ((Integer) obj9).intValue();
                                    ((jm2) obj7).getClass();
                                    if (!ih1Var.U(intValue & 1, (intValue & 17) != 16)) {
                                        ih1Var.X();
                                        break;
                                    } else {
                                        mj.h(s52Var, rp3Var, s32Var, pg1Var, pg1Var2, false, ih1Var, 196608);
                                        break;
                                    }
                                default:
                                    ih1 ih1Var2 = (ih1) obj8;
                                    int intValue2 = ((Integer) obj9).intValue();
                                    ((cn2) obj7).getClass();
                                    if (!ih1Var2.U(intValue2 & 1, (intValue2 & 17) != 16)) {
                                        ih1Var2.X();
                                        break;
                                    } else {
                                        mj.h(s52Var, rp3Var, s32Var, pg1Var, pg1Var2, true, ih1Var2, 196608);
                                        break;
                                    }
                            }
                            return t45Var2;
                        }
                    }), 2);
                }
                w5 w5Var = new w5((byte) 14);
                ro2Var.d0(s52Var2.size(), new na(w5Var, s52Var2, b3), new jj(s52Var2, (byte) 0), new ab0(802480018, true, new kj(s52Var2, rp3Var, this.v, s32Var, pg1Var, pg1Var2, (byte) 0)));
                break;
            case 1:
                final s52 s52Var3 = (s52) obj6;
                s52 s52Var4 = (s52) obj5;
                final rp3 rp3Var2 = (rp3) obj4;
                final s32 s32Var2 = (s32) obj3;
                final pg1 pg1Var3 = (pg1) obj2;
                final pg1 pg1Var4 = (pg1) lg1Var;
                gm2 gm2Var = (gm2) obj;
                gm2Var.getClass();
                if (!s52Var3.isEmpty()) {
                    gm2.c0(gm2Var, "suggestionsTitle", new w5((byte) 11), as5.b);
                    final byte b6 = 0;
                    gm2.c0(gm2Var, "suggestionsRow", new w5((byte) 12), new ab0(1679187673, true, new qg1() { // from class: oi
                        @Override // defpackage.qg1
                        public final Object e(Object obj7, Object obj8, Object obj9) {
                            byte b62 = b6;
                            t45 t45Var2 = t45.a;
                            switch (b62) {
                                case u42.s /* 0 */:
                                    ih1 ih1Var = (ih1) obj8;
                                    int intValue = ((Integer) obj9).intValue();
                                    ((jm2) obj7).getClass();
                                    if (!ih1Var.U(intValue & 1, (intValue & 17) != 16)) {
                                        ih1Var.X();
                                        break;
                                    } else {
                                        mj.h(s52Var3, rp3Var2, s32Var2, pg1Var3, pg1Var4, false, ih1Var, 196608);
                                        break;
                                    }
                                default:
                                    ih1 ih1Var2 = (ih1) obj8;
                                    int intValue2 = ((Integer) obj9).intValue();
                                    ((cn2) obj7).getClass();
                                    if (!ih1Var2.U(intValue2 & 1, (intValue2 & 17) != 16)) {
                                        ih1Var2.X();
                                        break;
                                    } else {
                                        mj.h(s52Var3, rp3Var2, s32Var2, pg1Var3, pg1Var4, true, ih1Var2, 196608);
                                        break;
                                    }
                            }
                            return t45Var2;
                        }
                    }));
                }
                w5 w5Var2 = new w5((byte) 13);
                gm2Var.d0(s52Var4.size(), new na(w5Var2, s52Var4, (byte) 3), new jj(s52Var4, (byte) 1), new ab0(-1117249557, true, new kj(s52Var4, rp3Var2, this.v, s32Var2, pg1Var3, pg1Var4, (byte) 1)));
                break;
            default:
                al1 al1Var = (al1) obj6;
                si1 si1Var = (si1) obj3;
                mo1 mo1Var = (mo1) obj2;
                bg1 bg1Var = (bg1) lg1Var;
                ro2 ro2Var2 = (ro2) obj;
                ro2Var2.getClass();
                ro2.c0(ro2Var2, "material", new ab0(-1340228251, true, new my2((wl1) obj5, (bg1) obj4, (byte) 10)), 2);
                zk1.k(ro2Var2, "lens", 2131756134, 2131756133, new ab0(-262521605, true, new yj1(al1Var, si1Var)));
                zk1.l(ro2Var2, "height", 2131756147, new jk1(al1Var, al1.class, "refractionHeight", "getRefractionHeight()F", 0, (byte) 11), new j70(0.0f, 40.0f), wk1.v);
                zk1.l(ro2Var2, "amount", 2131756146, new jk1(al1Var, al1.class, "refractionAmount", "getRefractionAmount()F", 0, (byte) 12), new j70(0.0f, 40.0f), xk1.v);
                zk1.l(ro2Var2, "magnify", 2131756140, new jk1(al1Var, al1.class, "magnification", "getMagnification()F", 0, (byte) 13), new j70(1.0f, 1.5f), yk1.v);
                zk1.l(ro2Var2, "dispersion", 2131756126, new jk1(al1Var, al1.class, "dispersion", "getDispersion()F", 0, (byte) 14), new j70(0.0f, 1.0f), ik1.v);
                zk1.k(ro2Var2, "lighting", 2131756137, 2131756136, new ab0(177301618, true, new yj1(si1Var, al1Var, b4)));
                zk1.l(ro2Var2, "rim", 2131756149, new jk1(al1Var, al1.class, "rimAlpha", "getRimAlpha()F", 0, (byte) 0), new j70(0.0f, 1.0f), kk1.v);
                zk1.l(ro2Var2, "edgeLight", 2131756127, new jk1(al1Var, al1.class, "edgeLight", "getEdgeLight()F", 0, (byte) 1), new j70(0.0f, 1.5f), lk1.v);
                zk1.l(ro2Var2, "specular", 2131756155, new jk1(al1Var, al1.class, "specular", "getSpecular()F", 0, (byte) 2), new j70(0.0f, 1.5f), mk1.v);
                zk1.l(ro2Var2, "falloff", 2131756128, new jk1(al1Var, al1.class, "specularFalloff", "getSpecularFalloff()F", 0, (byte) 3), new j70(1.0f, 20.0f), nk1.v);
                zk1.l(ro2Var2, "depth", 2131756123, new jk1(al1Var, al1.class, "depth", "getDepth()F", 0, (byte) 4), new j70(0.0f, 1.0f), ok1.v);
                if (!al1Var.b()) {
                    zk1.l(ro2Var2, "light", 2131756135, new jk1(al1Var, al1.class, "lightAngle", "getLightAngle()F", 0, (byte) 5), new j70(0.0f, 360.0f), pk1.v);
                }
                ab0 ab0Var = qx5.f;
                zk1.k(ro2Var2, "body", 2131756120, 2131756119, ab0Var);
                ro2.c0(ro2Var2, "frost", new ab0(-411666852, true, new fr1(al1Var, (byte) 6)), 2);
                zk1.l(ro2Var2, "tint", 2131756158, new jk1(al1Var, al1.class, "tintStrength", "getTintStrength()F", 0, (byte) 6), new j70(0.0f, 0.9f), rk1.v);
                zk1.l(ro2Var2, "vibrancy", 2131756160, new jk1(al1Var, al1.class, "vibrancy", "getVibrancy()F", 0, (byte) 7), new j70(0.5f, 2.0f), sk1.v);
                zk1.l(ro2Var2, "shadow", 2131756151, new jk1(al1Var, al1.class, "shadow", "getShadow()F", 0, (byte) 8), new j70(0.0f, 24.0f), tk1.v);
                zk1.k(ro2Var2, "shape", 2131756153, 2131756152, new ab0(-1173108492, true, new yj1(si1Var, al1Var, b3)));
                zk1.l(ro2Var2, "corner", 2131756122, new jk1(al1Var, al1.class, "cornerRadius", "getCornerRadius()F", 0, (byte) 9), new j70(0.0f, 60.0f), uk1.v);
                zk1.l(ro2Var2, "smoothing", 2131756154, new jk1(al1Var, al1.class, "smoothing", "getSmoothing()F", 0, (byte) 10), new j70(0.0f, 1.0f), vk1.v);
                zk1.k(ro2Var2, "device", 2131756125, 2131756124, ab0Var);
                ro2.c0(ro2Var2, "tier", new ab0(1060611741, true, new hk1(mo1Var, si1Var, al1Var, (byte) 5)), 2);
                ro2.c0(ro2Var2, "reduce", new ab0(-1762076962, true, new lk5(si1Var, this.v, bg1Var)), 2);
                ro2.c0(ro2Var2, "reset", new ab0(-289798369, true, new my2(al1Var, si1Var, b2)), 2);
                break;
        }
        return t45Var;
    }

    public /* synthetic */ ji(s52 s52Var, s52 s52Var2, rp3 rp3Var, s32 s32Var, pg1 pg1Var, pg1 pg1Var2, boolean z, byte b) {
        this.o = b;
        this.p = s52Var;
        this.q = s52Var2;
        this.r = rp3Var;
        this.s = s32Var;
        this.t = pg1Var;
        this.u = pg1Var2;
        this.v = z;
    }
}
