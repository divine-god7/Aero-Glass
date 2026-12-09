package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ce4 implements rg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ si1 p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ w83 r;
    public final /* synthetic */ Object s;

    public /* synthetic */ ce4(si1 si1Var, Object obj, Object obj2, w83 w83Var, byte b) {
        this.o = b;
        this.p = si1Var;
        this.s = obj;
        this.q = obj2;
        this.r = w83Var;
    }

    @Override // defpackage.rg1
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        int i2;
        int i3;
        byte b = this.o;
        t45 t45Var = t45.a;
        Object obj5 = yb0.a;
        Object obj6 = this.q;
        Object obj7 = this.s;
        switch (b) {
            case u42.s /* 0 */:
                int i4 = 2;
                Object obj8 = (pg1) obj7;
                Object obj9 = (y4) obj6;
                yf yfVar = (yf) obj;
                z61 z61Var = (z61) obj2;
                ih1 ih1Var = (ih1) obj3;
                int intValue = ((Integer) obj4).intValue();
                yfVar.getClass();
                z61Var.getClass();
                if ((intValue & 6) == 0) {
                    if ((intValue & 8) == 0 ? ih1Var.f(yfVar) : ih1Var.h(yfVar)) {
                        i4 = 4;
                    }
                    i = intValue | i4;
                } else {
                    i = intValue;
                }
                if ((intValue & 48) == 0) {
                    i |= ih1Var.d(z61Var.ordinal()) ? 32 : 16;
                }
                int i5 = i;
                if (!ih1Var.U(i5 & 1, (i5 & 147) != 146)) {
                    ih1Var.X();
                    break;
                } else {
                    boolean h = ih1Var.h(obj9) | ((i5 & 112) == 32);
                    w83 w83Var = this.r;
                    boolean f = h | ih1Var.f(w83Var) | ih1Var.f(obj8);
                    Object P = ih1Var.P();
                    if (f || P == obj5) {
                        Object neVar = new ne(obj9, z61Var, obj8, w83Var, (byte) 16);
                        ih1Var.m0(neVar);
                        P = neVar;
                    }
                    bg1 bg1Var = (bg1) P;
                    boolean f2 = ih1Var.f(w83Var);
                    Object P2 = ih1Var.P();
                    if (f2 || P2 == obj5) {
                        P2 = new by1(w83Var, (byte) 25);
                        ih1Var.m0(P2);
                    }
                    k16.a(z61Var, this.p, bg1Var, (zf1) P2, null, yfVar, ih1Var, ((i5 >> 3) & 14) | ((i5 << 15) & 458752));
                    break;
                }
            case 1:
                jk5 jk5Var = (jk5) obj7;
                y4 y4Var = (y4) obj6;
                yf yfVar2 = (yf) obj;
                int i6 = 2;
                p12 p12Var = (p12) obj2;
                ih1 ih1Var2 = (ih1) obj3;
                int intValue2 = ((Integer) obj4).intValue();
                yfVar2.getClass();
                p12Var.getClass();
                if ((intValue2 & 6) == 0) {
                    if ((intValue2 & 8) == 0 ? ih1Var2.f(yfVar2) : ih1Var2.h(yfVar2)) {
                        i6 = 4;
                    }
                    i2 = intValue2 | i6;
                } else {
                    i2 = intValue2;
                }
                if ((intValue2 & 48) == 0) {
                    i2 |= ih1Var2.f(p12Var) ? 32 : 16;
                }
                int i7 = i2;
                if (!ih1Var2.U(i7 & 1, (i7 & 147) != 146)) {
                    ih1Var2.X();
                    break;
                } else {
                    String d = lw6.d(p12Var, ih1Var2);
                    boolean h2 = ih1Var2.h(y4Var) | ((i7 & 112) == 32) | ih1Var2.h(jk5Var);
                    Object P3 = ih1Var2.P();
                    w83 w83Var2 = this.r;
                    if (h2 || P3 == obj5) {
                        Object j5Var = new j5(y4Var, p12Var, jk5Var, w83Var2, (byte) 20);
                        ih1Var2.m0(j5Var);
                        P3 = j5Var;
                    }
                    zf1 zf1Var = (zf1) P3;
                    Object P4 = ih1Var2.P();
                    if (P4 == obj5) {
                        P4 = new n95(w83Var2, (byte) 23);
                        ih1Var2.m0(P4);
                    }
                    lw6.a(d, this.p, zf1Var, (zf1) P4, yfVar2, ih1Var2, ((i7 << 12) & 57344) | 3072);
                    break;
                }
            default:
                jk5 jk5Var2 = (jk5) obj7;
                bg1 bg1Var2 = (bg1) obj6;
                yf yfVar3 = (yf) obj;
                vq1 vq1Var = (vq1) obj2;
                ih1 ih1Var3 = (ih1) obj3;
                int intValue3 = ((Integer) obj4).intValue();
                yfVar3.getClass();
                vq1Var.getClass();
                if ((intValue3 & 6) == 0) {
                    i3 = ((intValue3 & 8) == 0 ? ih1Var3.f(yfVar3) : ih1Var3.h(yfVar3) ? 4 : 2) | intValue3;
                } else {
                    i3 = intValue3;
                }
                if ((intValue3 & 48) == 0) {
                    i3 |= ih1Var3.f(vq1Var) ? 32 : 16;
                }
                if (!ih1Var3.U(i3 & 1, (i3 & 147) != 146)) {
                    ih1Var3.X();
                    break;
                } else {
                    boolean h3 = ih1Var3.h(jk5Var2) | ((i3 & 112) == 32);
                    Object P5 = ih1Var3.P();
                    w83 w83Var3 = this.r;
                    if (h3 || P5 == obj5) {
                        P5 = new cy2(jk5Var2, vq1Var, w83Var3, (byte) 23);
                        ih1Var3.m0(P5);
                    }
                    bg1 bg1Var3 = (bg1) P5;
                    Object P6 = ih1Var3.P();
                    if (P6 == obj5) {
                        P6 = new n95(w83Var3, (byte) 21);
                        ih1Var3.m0(P6);
                    }
                    sq1.b(vq1Var, this.p, bg1Var3, (zf1) P6, bg1Var2, null, jk5Var2.w, yfVar3, null, ih1Var3, ((i3 >> 3) & 14) | 3072 | ((i3 << 21) & 29360128));
                    break;
                }
        }
        return t45Var;
    }
}
