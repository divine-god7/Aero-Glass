package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class yi implements qg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ boolean p;

    public /* synthetic */ yi(byte b, boolean z) {
        this.o = b;
        this.p = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        float f;
        Object m0;
        Object c0;
        Object m02;
        byte b = this.o;
        g70 g70Var = yb0.a;
        d41 d41Var = d41.p;
        t45 t45Var = t45.a;
        boolean z = this.p;
        switch (b) {
            case u42.s /* 0 */:
                e00 e00Var = (e00) obj;
                ih1 ih1Var = (ih1) obj2;
                int intValue = ((Integer) obj3).intValue();
                e00Var.getClass();
                if ((intValue & 6) == 0) {
                    intValue |= ih1Var.f(e00Var) ? 4 : 2;
                }
                if (ih1Var.U(intValue & 1, (intValue & 19) != 18)) {
                    if (z) {
                        f = 0.0f;
                    } else {
                        float c = e00Var.c();
                        int c2 = (int) (e00Var.c() / 80.0f);
                        r13 = c2 >= 1 ? c2 : (byte) 1;
                        n80 n80Var = rk.a;
                        f = ((c / r13) - 56.0f) / 2.0f;
                    }
                    String d = ho4.d(2131755330, ih1Var);
                    iw4 iw4Var = uo.i;
                    g53 G = u42.G(d53.a, ((ey0) b33.v(new ey0(f), new ey0(0.0f))).o, mj.b, 0.0f, mj.c, 4);
                    Object P = ih1Var.P();
                    if (P == g70Var) {
                        P = new w5((byte) 17);
                        ih1Var.m0(P);
                    }
                    nv4.b(d, va4.b(G, false, (bg1) P), 0L, 0L, 0L, null, 0L, 0, false, 0, 0, iw4Var, ih1Var, 0, 0, 131068);
                } else {
                    ih1Var.X();
                }
                return t45Var;
            case 1:
                ih1 ih1Var2 = (ih1) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                ((yf) obj).getClass();
                if (ih1Var2.U(intValue2 & 1, (intValue2 & 17) != 16)) {
                    g53 e = th4.e(or4.e0(b33.p(th4.d(d53.a, 1.0f), z ? ik.q : ik.p, e44.c)), ik.n);
                    boolean g = ih1Var2.g(z);
                    Object P2 = ih1Var2.P();
                    if (g || P2 == g70Var) {
                        P2 = new gi(r13, z);
                        ih1Var2.m0(P2);
                    }
                    wz.a(d7.p(e, (bg1) P2), ih1Var2, 0);
                } else {
                    ih1Var2.X();
                }
                return t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                w15 w15Var = (w15) obj;
                ih1 ih1Var3 = (ih1) obj2;
                ((Integer) obj3).getClass();
                w15Var.getClass();
                ih1Var3.d0(-1075883954);
                if (z) {
                    m0 = w15Var.d() == d41Var ? or4.m0(250, 0, null, 6) : or4.m0(200, 0, null, 6);
                } else if (w15Var.d() == d41Var) {
                    qk0 qk0Var = to.a;
                    m0 = or4.c0(0.74f, 259.0f, null, 4);
                } else {
                    qk0 qk0Var2 = to.a;
                    m0 = or4.c0(0.85f, 317.0f, null, 4);
                }
                ih1Var3.q(false);
                return m0;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                w15 w15Var2 = (w15) obj;
                ih1 ih1Var4 = (ih1) obj2;
                ((Integer) obj3).getClass();
                w15Var2.getClass();
                ih1Var4.d0(-258117812);
                if (z) {
                    c0 = new wi4();
                } else if (w15Var2.d() == d41Var) {
                    qk0 qk0Var3 = to.a;
                    c0 = or4.c0(0.9f, 72.0f, null, 4);
                } else {
                    qk0 qk0Var4 = to.a;
                    c0 = or4.c0(1.0f, 289.0f, null, 4);
                }
                ih1Var4.q(false);
                return c0;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                w15 w15Var3 = (w15) obj;
                ih1 ih1Var5 = (ih1) obj2;
                ((Integer) obj3).getClass();
                w15Var3.getClass();
                ih1Var5.d0(965558752);
                if (z) {
                    m02 = w15Var3.d() == d41Var ? or4.m0(250, 0, null, 6) : or4.m0(200, 0, null, 6);
                } else {
                    qk0 qk0Var5 = to.a;
                    m02 = or4.c0(1.0f, 289.0f, null, 4);
                }
                ih1Var5.q(false);
                return m02;
            default:
                a00 a00Var = (a00) obj;
                ih1 ih1Var6 = (ih1) obj2;
                int intValue3 = ((Integer) obj3).intValue();
                a00Var.getClass();
                if ((intValue3 & 6) == 0) {
                    intValue3 |= ih1Var6.f(a00Var) ? 4 : 2;
                }
                if (ih1Var6.U(intValue3 & 1, (intValue3 & 19) != 18)) {
                    t61.g(a00Var, z, ih1Var6, intValue3 & 14);
                } else {
                    ih1Var6.X();
                }
                return t45Var;
        }
    }
}
