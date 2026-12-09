package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class lw6 {
    public static final void a(String str, si1 si1Var, zf1 zf1Var, zf1 zf1Var2, yf yfVar, ih1 ih1Var, int i) {
        Object obj;
        int i2;
        si1 si1Var2;
        str.getClass();
        zf1Var.getClass();
        zf1Var2.getClass();
        ih1Var.e0(1474087254);
        if ((i & 6) == 0) {
            obj = str;
            i2 = (ih1Var.f(obj) ? 4 : 2) | i;
        } else {
            obj = str;
            i2 = i;
        }
        if ((i & 48) == 0) {
            si1Var2 = si1Var;
            i2 |= ih1Var.f(si1Var2) ? 32 : 16;
        } else {
            si1Var2 = si1Var;
        }
        if ((i & 384) == 0) {
            i2 |= ih1Var.h(zf1Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ih1Var.h(zf1Var2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= (32768 & i) == 0 ? ih1Var.f(yfVar) : ih1Var.h(yfVar) ? 16384 : 8192;
        }
        if (ih1Var.U(i2 & 1, (i2 & 9363) != 9362)) {
            int i3 = ((i2 << 3) & 896) | 24576 | (i2 & 7168) | ((i2 << 6) & 3670016);
            b26.b(ho4.e(2131755530, new Object[]{obj}, ih1Var), w70.R(new g4(ho4.d(2131755528, ih1Var), true, zf1Var, 2), new g4(ho4.d(2131755516, ih1Var), false, zf1Var2, 4)), si1Var2, zf1Var2, kp0.V(d53.a, "removeFeatureAlert"), ho4.d(2131755529, ih1Var), yfVar, ih1Var, i3, 0);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new ya0(obj, (Object) si1Var, (Object) zf1Var, (Object) zf1Var2, (Object) yfVar, i, (byte) 3);
        }
    }

    public static final String b(kf2 kf2Var, ih1 ih1Var) {
        int i;
        kf2Var.getClass();
        int ordinal = kf2Var.ordinal();
        if (ordinal == 0) {
            i = 2131755425;
        } else if (ordinal == 1) {
            i = 2131755427;
        } else if (ordinal == 2) {
            i = 2131755424;
        } else {
            if (ordinal != 3) {
                g24.c();
                return null;
            }
            i = 2131755426;
        }
        return ho4.d(i, ih1Var);
    }

    public static final wd4 c(kf2 kf2Var) {
        kf2Var.getClass();
        int ordinal = kf2Var.ordinal();
        if (ordinal == 0) {
            return wd4.p;
        }
        if (ordinal != 1) {
            if (ordinal == 2) {
                return wd4.q;
            }
            if (ordinal != 3) {
                g24.c();
                return null;
            }
        }
        return wd4.o;
    }

    public static final String d(p12 p12Var, ih1 ih1Var) {
        p12Var.getClass();
        if (!(p12Var instanceof w61)) {
            ih1Var.d0(-1530321682);
            ih1Var.q(false);
            return p12Var.a();
        }
        ih1Var.d0(-1530322499);
        String b = b(((w61) p12Var).b, ih1Var);
        ih1Var.q(false);
        return b;
    }
}
