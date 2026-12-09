package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class qj1 implements qg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ boolean p;
    public final /* synthetic */ String q;

    public /* synthetic */ qj1(String str, boolean z) {
        this.o = (byte) 2;
        this.q = str;
        this.p = z;
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        byte b = this.o;
        d53 d53Var = d53.a;
        t45 t45Var = t45.a;
        boolean z = this.p;
        switch (b) {
            case u42.s /* 0 */:
                ih1 ih1Var = (ih1) obj2;
                int intValue = ((Integer) obj3).intValue();
                ((a00) obj).getClass();
                if (!ih1Var.U(intValue & 1, (intValue & 17) != 16)) {
                    ih1Var.X();
                    break;
                } else {
                    float f = ip1.a;
                    g53 D = u42.D(d53Var, 20.0f, rj1.c);
                    u44 a = t44.a(new np(8.0f, true, new kp((byte) 0)), g70.z, ih1Var, 54);
                    int hashCode = Long.hashCode(ih1Var.T);
                    to3 l = ih1Var.l();
                    g53 U = w70.U(ih1Var, D);
                    sb0.d.getClass();
                    ih1Var.g0();
                    if (ih1Var.S) {
                        ih1Var.k(gl2.g0);
                    } else {
                        ih1Var.p0();
                    }
                    lo4.d(c53.t, ih1Var, a);
                    lo4.d(c53.s, ih1Var, l);
                    lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
                    lo4.c(ih1Var);
                    lo4.d(c53.r, ih1Var, U);
                    r32.a(z ? uf2.f() : uf2.e(), null, th4.k(d53Var, rj1.d), 0L, ih1Var, 432, 8);
                    nv4.b(this.q, null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, uo.i, ih1Var, 0, 0, 131070);
                    ih1Var.q(true);
                    break;
                }
            case 1:
                ih1 ih1Var2 = (ih1) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                ((w44) obj).getClass();
                if (!ih1Var2.U(intValue2 & 1, (intValue2 & 17) != 16)) {
                    ih1Var2.X();
                    break;
                } else {
                    if (z) {
                        ih1Var2.d0(-1708775169);
                        r32.a(uf2.e(), null, null, 0L, ih1Var2, 48, 12);
                    } else {
                        ih1Var2.d0(-1432372713);
                    }
                    ih1Var2.q(false);
                    nv4.b(this.q, null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, null, ih1Var2, 0, 0, 262142);
                    break;
                }
            default:
                w44 w44Var = (w44) obj;
                ih1 ih1Var3 = (ih1) obj2;
                int intValue3 = ((Integer) obj3).intValue();
                w44Var.getClass();
                if ((intValue3 & 6) == 0) {
                    intValue3 |= ih1Var3.f(w44Var) ? 4 : 2;
                }
                if (!ih1Var3.U(1 & intValue3, (intValue3 & 19) != 18)) {
                    ih1Var3.X();
                    break;
                } else {
                    nv4.b(this.q, w44Var.a(d53Var), 0L, 0L, 0L, null, 0L, 2, false, 2, 0, uo.f, ih1Var3, 0, 24960, 110588);
                    gz6.a(48, ih1Var3, null, z);
                    break;
                }
        }
        return t45Var;
    }

    public /* synthetic */ qj1(byte b, String str, boolean z) {
        this.o = b;
        this.p = z;
        this.q = str;
    }
}
