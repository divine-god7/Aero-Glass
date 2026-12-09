package defpackage;

import android.content.Context;
import android.graphics.Typeface;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class rz2 {
    public static final long a = wn4.f(112);
    public static final lm4 b = or4.c0(0.82f, 180.0f, null, 4);
    public static final qk0 c = new qk0(0.3f, 0.0f, 0.6f);
    public static final qk0 d = new qk0(0.15f, 0.25f, 0.4f);

    /* JADX WARN: Removed duplicated region for block: B:100:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(final char r22, final defpackage.mj1 r23, final long r24, final defpackage.si1 r26, final float r27, final defpackage.lo1 r28, final boolean r29, final defpackage.g53 r30, defpackage.ih1 r31, final int r32) {
        /*
            Method dump skipped, instructions count: 691
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rz2.a(char, mj1, long, si1, float, lo1, boolean, g53, ih1, int):void");
    }

    public static final void b(final String str, final cz2 cz2Var, final si1 si1Var, final long j, final boolean z, final g53 g53Var, gv0 gv0Var, long j2, final boolean z2, final boolean z3, ih1 ih1Var, final int i) {
        ih1 ih1Var2;
        gv0 gv0Var2;
        final long j3;
        Typeface create;
        float f;
        boolean z4;
        Float f2;
        cz2Var.getClass();
        float f3 = cz2Var.b;
        pu2 pu2Var = cz2Var.a;
        ih1Var.e0(-2044240166);
        int i2 = i | (ih1Var.f(str) ? 4 : 2) | (ih1Var.h(cz2Var) ? 32 : 16) | (ih1Var.f(si1Var) ? 256 : 128) | (ih1Var.e(j) ? 2048 : 1024) | (ih1Var.g(z) ? 16384 : 8192) | (ih1Var.f(g53Var) ? 131072 : 65536) | (ih1Var.f(gv0Var) ? 1048576 : 524288) | 12582912 | (ih1Var.g(z2) ? 67108864 : 33554432) | (ih1Var.g(z3) ? 536870912 : 268435456);
        if (ih1Var.U(i2 & 1, (306783379 & i2) != 306783378)) {
            Context context = (Context) ih1Var.j(e7.b);
            tu0 tu0Var = (tu0) ih1Var.j(qc0.h);
            boolean d2 = ih1Var.d(pu2Var.ordinal()) | ih1Var.c(f3) | ih1Var.f(context);
            Object P = ih1Var.P();
            Object obj = yb0.a;
            if (d2 || P == obj) {
                context.getClass();
                qu2 qu2Var = qu2.f;
                qu2 a2 = d47.a(pu2Var);
                if (!pu2Var.o) {
                    P = new mj1(c(context, pu2Var));
                } else if (f3 >= 0.42f) {
                    float x = b33.x((f3 - 0.42f) / 0.58000004f, 0.0f, 1.0f);
                    v90 v90Var = a2.d;
                    P = v90Var != null ? new mj1(v90Var.b(context, x47.b(a2.b, a2.c, x))) : new mj1(c(context, pu2Var), x * 0.06f);
                } else {
                    float b2 = x47.b(a2.a, a2.b, b33.x(f3 / 0.42f, 0.0f, 1.0f));
                    v90 v90Var2 = a2.e;
                    if (v90Var2 != null) {
                        create = v90Var2.b(context, b2);
                    } else {
                        v90 v90Var3 = a2.d;
                        if (v90Var3 != null) {
                            create = v90Var3.b(context, b2);
                        } else {
                            create = Typeface.create(c(context, pu2Var), b33.y(b33.W(b2), 1, 1000), false);
                            create.getClass();
                            P = new mj1(create);
                            ih1Var.m0(P);
                        }
                    }
                    P = new mj1(create);
                    ih1Var.m0(P);
                }
                ih1Var.m0(P);
            }
            final mj1 mj1Var = (mj1) P;
            Long l = cz2Var.c.o;
            final lo1 lo1Var = new lo1(new b80(l != null ? x92.c(l.longValue()) : j), cz2Var.d, cz2Var.e);
            Object P2 = ih1Var.P();
            if (P2 == obj) {
                P2 = ux5.x(new my4(0.0f, 0.0f, 0.0f));
                ih1Var.m0(P2);
            }
            final w83 w83Var = (w83) P2;
            final w83 F = ux5.F(Boolean.valueOf(!z3), ih1Var);
            j3 = a;
            wn4.a(j3);
            float v0 = tu0Var.v0(wn4.j(lw4.c(j3) * 0.76f, j3 & 1095216660480L));
            if (z2 && z && gv0Var != null) {
                ih1Var.d0(-1616358550);
                my4 my4Var = (my4) w83Var.getValue();
                boolean z5 = (i2 & 3670016) == 1048576;
                Object P3 = ih1Var.P();
                if (z5 || P3 == obj) {
                    gv0Var2 = gv0Var;
                    P3 = new pw2(gv0Var2, (byte) 14);
                    ih1Var.m0(P3);
                } else {
                    gv0Var2 = gv0Var;
                }
                pg1 pg1Var = (pg1) P3;
                my4Var.getClass();
                pg1Var.getClass();
                float f4 = my4Var.c;
                float f5 = my4Var.a;
                if (f4 <= f5 || v0 <= 0.0f || (f2 = (Float) pg1Var.f(Float.valueOf(f5), Float.valueOf(f4))) == null) {
                    f = 1.0f;
                } else {
                    float floatValue = f2.floatValue() - my4Var.b;
                    if (floatValue < 0.5f * v0) {
                        z4 = false;
                        f = 1.0f;
                        ih1Var.q(z4);
                    } else {
                        f = b33.x(((0.35f * v0) + floatValue) / v0, 1.0f, 2.2f);
                    }
                }
                z4 = false;
                ih1Var.q(z4);
            } else {
                gv0Var2 = gv0Var;
                f = 1.0f;
                ih1Var.d0(-1616261706);
                ih1Var.q(false);
            }
            float f6 = cz2Var.f;
            if (z && !cz2Var.k) {
                f6 = Math.max(f6, f);
            }
            final float f7 = f6;
            final boolean booleanValue = ((Boolean) ih1Var.j(zy3.a)).booleanValue();
            final hn4 b3 = te.b(f7, booleanValue ? or4.m0(0, 0, null, 6) : b, "timeHeight", ih1Var, 3072, 20);
            ih1Var2 = ih1Var;
            b33.a(qc0.n.a(pk2.o), d7.I(-1867189734, new pg1() { // from class: mz2
                @Override // defpackage.pg1
                public final Object f(Object obj2, Object obj3) {
                    ih1 ih1Var3 = (ih1) obj2;
                    int intValue = ((Integer) obj3).intValue();
                    if (ih1Var3.U(intValue & 1, (intValue & 3) != 2)) {
                        w83 w83Var2 = F;
                        boolean f8 = ih1Var3.f(w83Var2);
                        Object P4 = ih1Var3.P();
                        g70 g70Var = yb0.a;
                        if (f8 || P4 == g70Var) {
                            P4 = new h80(w83Var, w83Var2, (byte) 9);
                            ih1Var3.m0(P4);
                        }
                        g53 F2 = d7.F(g53.this, (bg1) P4);
                        hn4 hn4Var = b3;
                        boolean f9 = ih1Var3.f(hn4Var);
                        float f10 = f7;
                        boolean c2 = f9 | ih1Var3.c(f10);
                        Object P5 = ih1Var3.P();
                        if (c2 || P5 == g70Var) {
                            P5 = new za2(f10, hn4Var, (byte) 1);
                            ih1Var3.m0(P5);
                        }
                        g53 C = n63.C(F2, (bg1) P5);
                        u44 a3 = t44.a(x92.a, g70.y, ih1Var3, 48);
                        int hashCode = Long.hashCode(ih1Var3.T);
                        to3 l2 = ih1Var3.l();
                        g53 U = w70.U(ih1Var3, C);
                        sb0.d.getClass();
                        ih1Var3.g0();
                        if (ih1Var3.S) {
                            ih1Var3.k(gl2.g0);
                        } else {
                            ih1Var3.p0();
                        }
                        lo4.d(c53.t, ih1Var3, a3);
                        lo4.d(c53.s, ih1Var3, l2);
                        lo4.d(c53.u, ih1Var3, Integer.valueOf(hashCode));
                        lo4.c(ih1Var3);
                        lo4.d(c53.r, ih1Var3, U);
                        ih1Var3.d0(-1107978557);
                        int i3 = 0;
                        int i4 = 0;
                        while (true) {
                            String str2 = str;
                            if (i4 >= str2.length()) {
                                break;
                            }
                            char charAt = str2.charAt(i4);
                            ih1Var3.b0(1913504548, Integer.valueOf(i3));
                            rz2.a(charAt, mj1Var, j3, si1Var, f10, lo1Var, booleanValue, kp0.V(d53.a, "lockDigit" + i3), ih1Var3, 0);
                            ih1Var3.q(false);
                            i4++;
                            i3++;
                        }
                        ih1Var3.q(false);
                        ih1Var3.q(true);
                    } else {
                        ih1Var3.X();
                    }
                    return t45.a;
                }
            }, ih1Var2), ih1Var2, 56);
        } else {
            ih1Var2 = ih1Var;
            gv0Var2 = gv0Var;
            ih1Var2.X();
            j3 = j2;
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            final gv0 gv0Var3 = gv0Var2;
            final long j4 = j3;
            u.d = new pg1(str, cz2Var, si1Var, j, z, g53Var, gv0Var3, j4, z2, z3, i) { // from class: nz2
                public final /* synthetic */ String o;
                public final /* synthetic */ cz2 p;
                public final /* synthetic */ si1 q;
                public final /* synthetic */ long r;
                public final /* synthetic */ boolean s;
                public final /* synthetic */ g53 t;
                public final /* synthetic */ gv0 u;
                public final /* synthetic */ long v;
                public final /* synthetic */ boolean w;
                public final /* synthetic */ boolean x;

                @Override // defpackage.pg1
                public final Object f(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int Z = e44.Z(1);
                    rz2.b(this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x, (ih1) obj2, Z);
                    return t45.a;
                }
            };
        }
    }

    public static final Typeface c(Context context, pu2 pu2Var) {
        context.getClass();
        pu2Var.getClass();
        switch (pu2Var.ordinal()) {
            case u42.s /* 0 */:
                Typeface a2 = c24.a(context, 2131230721);
                if (a2 == null) {
                    a2 = Typeface.DEFAULT_BOLD;
                }
                a2.getClass();
                return a2;
            case 1:
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
            case su3.LONG_FIELD_NUMBER /* 4 */:
                qu2 qu2Var = qu2.f;
                qu2 a3 = d47.a(pu2Var);
                v90 v90Var = a3.d;
                if (v90Var != null) {
                    return v90Var.b(context, a3.b);
                }
                kp.w("Required value was null.");
                return null;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                Typeface create = Typeface.create(Typeface.SERIF, 1);
                create.getClass();
                return create;
            case 5:
                Typeface a4 = c24.a(context, 2131230723);
                if (a4 == null) {
                    a4 = Typeface.DEFAULT;
                }
                a4.getClass();
                return a4;
            case 6:
                Typeface create2 = Typeface.create("sans-serif", 1);
                create2.getClass();
                return create2;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                Typeface create3 = Typeface.create("sans-serif-condensed", 1);
                create3.getClass();
                return create3;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                Typeface create4 = Typeface.create(Typeface.MONOSPACE, 1);
                create4.getClass();
                return create4;
            default:
                g24.c();
                return null;
        }
    }
}
