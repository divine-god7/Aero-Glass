package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class a33 {
    public static final t11 a;

    static {
        new gr4(new ut2((byte) 4));
        a = new t11(new ut2((byte) 5), (byte) 1);
    }

    public static final void a(final o80 o80Var, final b63 b63Var, final sf4 sf4Var, final c45 c45Var, final ab0 ab0Var, ih1 ih1Var, final int i) {
        int i2;
        ih1Var.e0(904511636);
        if ((i & 6) == 0) {
            i2 = (ih1Var.f(o80Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ih1Var.f(b63Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ih1Var.f(sf4Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ih1Var.f(c45Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= ih1Var.h(ab0Var) ? 16384 : 8192;
        }
        if (ih1Var.U(i2 & 1, (i2 & 9363) != 9362)) {
            ih1Var.Z();
            if ((i & 1) != 0 && !ih1Var.B()) {
                ih1Var.X();
            }
            ih1Var.r();
            t11 t11Var = q34.a;
            long j = b80.l;
            s34 s34Var = (ey0.b(Float.NaN, Float.NaN) && g45.a(j, j)) ? q34.b : new s34(true, j);
            long j2 = o80Var.a;
            boolean e = ih1Var.e(j2);
            Object P = ih1Var.P();
            if (e || P == yb0.a) {
                P = new cw4(j2, b80.b(0.4f, j2));
                ih1Var.m0(P);
            }
            b33.b(new yw3[]{p80.a.a(o80Var), a.a(b63Var), l62.a.a(s34Var), tf4.a.a(sf4Var), dw4.a.a((cw4) P), d45.a.a(c45Var)}, d7.I(-1750539308, new z23(c45Var, ab0Var), ih1Var), ih1Var, 56);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new pg1() { // from class: y23
                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    a33.a(o80.this, b63Var, sf4Var, c45Var, ab0Var, (ih1) obj, e44.Z(i | 1));
                    return t45.a;
                }
            };
        }
    }

    public static final void b(o80 o80Var, sf4 sf4Var, c45 c45Var, ab0 ab0Var, ih1 ih1Var, int i) {
        sf4 sf4Var2;
        sf4 sf4Var3;
        int i2;
        ih1Var.e0(-449719819);
        int i3 = (ih1Var.f(o80Var) ? 4 : 2) | i | 16 | (ih1Var.f(c45Var) ? 256 : 128);
        if (ih1Var.U(i3 & 1, (i3 & 1171) != 1170)) {
            ih1Var.Z();
            if ((i & 1) == 0 || ih1Var.B()) {
                sf4Var3 = (sf4) ih1Var.j(tf4.a);
                i2 = i3 & (-113);
            } else {
                ih1Var.X();
                i2 = i3 & (-113);
                sf4Var3 = sf4Var;
            }
            ih1Var.r();
            a(o80Var, (b63) ih1Var.j(a), sf4Var3, c45Var, ab0Var, ih1Var, ((i2 << 3) & 7168) | (i2 & 14) | 24576);
            sf4Var2 = sf4Var3;
        } else {
            ih1Var.X();
            sf4Var2 = sf4Var;
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new qn2(o80Var, sf4Var2, c45Var, ab0Var, i, (byte) 1);
        }
    }
}
