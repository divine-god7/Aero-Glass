package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class nx implements rt4 {
    public final ab0 a;
    public final i93 b = new i93();
    public final tm3 c = ux5.x(null);

    public nx(ab0 ab0Var) {
        this.a = ab0Var;
    }

    @Override // defpackage.rt4
    public final Object a(ht4 ht4Var, rq4 rq4Var) {
        ne0 ne0Var = null;
        Object o = n63.o(new g93(this.b, new qc(this, new mx(ht4Var), ne0Var, (byte) 1), ne0Var, (byte) 0), rq4Var);
        return o == bi0.o ? o : t45.a;
    }

    public final void b(final zf1 zf1Var, ih1 ih1Var, final int i) {
        final zf1 zf1Var2;
        ih1 ih1Var2;
        ih1Var.e0(723898654);
        int i2 = (ih1Var.f(this) ? 32 : 16) | i;
        final byte b = 0;
        final byte b2 = 1;
        if (ih1Var.U(i2 & 1, (i2 & 19) != 18)) {
            mx mxVar = (mx) this.c.getValue();
            if (mxVar == null) {
                ey3 u = ih1Var.u();
                if (u != null) {
                    u.d = new pg1(this, zf1Var, i, b) { // from class: lx
                        public final /* synthetic */ byte o;
                        public final /* synthetic */ nx p;
                        public final /* synthetic */ zf1 q;

                        {
                            this.o = b;
                            this.p = this;
                        }

                        @Override // defpackage.pg1
                        public final Object f(Object obj, Object obj2) {
                            byte b3 = this.o;
                            t45 t45Var = t45.a;
                            zf1 zf1Var3 = this.q;
                            nx nxVar = this.p;
                            ih1 ih1Var3 = (ih1) obj;
                            ((Integer) obj2).getClass();
                            switch (b3) {
                                case u42.s /* 0 */:
                                    nxVar.b(zf1Var3, ih1Var3, e44.Z(7));
                                    break;
                                default:
                                    nxVar.b(zf1Var3, ih1Var3, e44.Z(7));
                                    break;
                            }
                            return t45Var;
                        }
                    };
                    return;
                }
                return;
            }
            zf1Var2 = zf1Var;
            ih1Var2 = ih1Var;
            this.a.l(mxVar, mxVar.a, zf1Var2, ih1Var2, 384);
        } else {
            zf1Var2 = zf1Var;
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new pg1(this, zf1Var2, i, b2) { // from class: lx
                public final /* synthetic */ byte o;
                public final /* synthetic */ nx p;
                public final /* synthetic */ zf1 q;

                {
                    this.o = b2;
                    this.p = this;
                }

                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    byte b3 = this.o;
                    t45 t45Var = t45.a;
                    zf1 zf1Var3 = this.q;
                    nx nxVar = this.p;
                    ih1 ih1Var3 = (ih1) obj;
                    ((Integer) obj2).getClass();
                    switch (b3) {
                        case u42.s /* 0 */:
                            nxVar.b(zf1Var3, ih1Var3, e44.Z(7));
                            break;
                        default:
                            nxVar.b(zf1Var3, ih1Var3, e44.Z(7));
                            break;
                    }
                    return t45Var;
                }
            };
        }
    }
}
