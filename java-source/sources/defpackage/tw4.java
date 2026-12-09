package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class tw4 {
    public static final t11 a = new t11(ud0.q, (byte) 1);

    public static final void a(boolean z, b80 b80Var, boolean z2, Boolean bool, Boolean bool2, ab0 ab0Var, ih1 ih1Var, int i, int i2) {
        boolean z3;
        int i3;
        b80 b80Var2;
        int i4;
        boolean z4;
        int i5;
        Boolean bool3;
        int i6;
        Boolean bool4;
        int i7;
        boolean z5;
        b80 b80Var3;
        Boolean bool5;
        Boolean bool6;
        boolean z6;
        b80 b80Var4;
        Boolean bool7;
        Boolean bool8;
        boolean z7;
        int i8;
        ih1Var.e0(-301533802);
        if ((i & 6) == 0) {
            if ((i2 & 1) == 0) {
                z3 = z;
                if (ih1Var.g(z3)) {
                    i8 = 4;
                    i3 = i | i8;
                }
            } else {
                z3 = z;
            }
            i8 = 2;
            i3 = i | i8;
        } else {
            z3 = z;
            i3 = i;
        }
        int i9 = i2 & 2;
        if (i9 != 0) {
            i4 = i3 | 48;
            b80Var2 = b80Var;
        } else {
            b80Var2 = b80Var;
            i4 = i3 | (ih1Var.f(b80Var2) ? 32 : 16);
        }
        int i10 = i2 & 4;
        if (i10 != 0) {
            i5 = i4 | 384;
            z4 = z2;
        } else {
            z4 = z2;
            i5 = i4 | (ih1Var.g(z4) ? 256 : 128);
        }
        int i11 = i2 & 8;
        if (i11 != 0) {
            i6 = i5 | 3072;
            bool3 = bool;
        } else {
            bool3 = bool;
            i6 = i5 | (ih1Var.f(bool3) ? 2048 : 1024);
        }
        int i12 = i2 & 16;
        if (i12 != 0) {
            i7 = i6 | 24576;
            bool4 = bool2;
        } else {
            bool4 = bool2;
            i7 = i6 | (ih1Var.f(bool4) ? 16384 : 8192);
        }
        if (ih1Var.U(i7 & 1, (74899 & i7) != 74898)) {
            ih1Var.Z();
            if ((i & 1) == 0 || ih1Var.B()) {
                if ((i2 & 1) != 0) {
                    z3 = o35.R(ih1Var);
                }
                if (i9 != 0) {
                    b80Var2 = null;
                }
                boolean z8 = i10 == 0 ? z4 : false;
                if (i11 != 0) {
                    bool3 = null;
                }
                z6 = z3;
                if (i12 != 0) {
                    bool8 = null;
                    b80Var4 = b80Var2;
                    bool7 = bool3;
                } else {
                    b80Var4 = b80Var2;
                    bool7 = bool3;
                    bool8 = bool4;
                }
                z7 = z8;
            } else {
                ih1Var.X();
                z6 = z3;
                b80Var4 = b80Var2;
                z7 = z4;
                bool7 = bool3;
                bool8 = bool4;
            }
            ih1Var.r();
            a33.b(z6 ? e80.b : e80.a, null, p35.b, d7.I(1414909546, new vv1(z6, z7, b80Var4, bool7, bool8, ab0Var), ih1Var), ih1Var, 3072);
            z5 = z6;
            z4 = z7;
            b80Var3 = b80Var4;
            bool5 = bool7;
            bool6 = bool8;
        } else {
            ih1Var.X();
            z5 = z3;
            b80Var3 = b80Var2;
            bool5 = bool3;
            bool6 = bool4;
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new jy2(z5, b80Var3, z4, bool5, bool6, ab0Var, i, i2);
        }
    }

    public static final long b(boolean z, ih1 ih1Var) {
        b80 b80Var = (b80) ih1Var.j(a);
        return b80Var != null ? b80Var.a : z ? ro.b : ro.a;
    }
}
