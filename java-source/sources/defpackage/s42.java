package defpackage;

import android.content.Context;
import android.content.res.Configuration;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class s42 {
    public static final qw4 c = new qw4(-1, -16777216);
    public static final qw4 d = new qw4(-2890755, -12302522);
    public static final qw4 e = new qw4(-13619152, -2890755);
    public final o a;
    public final ay3 b;

    public s42(Context context, gk2 gk2Var, la5 la5Var, ai0 ai0Var) {
        gk2Var.getClass();
        la5Var.getClass();
        ai0Var.getClass();
        ha1 ha1Var = gk2Var.b;
        xf2 xf2Var = (xf2) gk2Var.c.o.getValue();
        xf2Var = xf2Var == null ? new xf2(false, null, null, false, false, false, false, false, null, 0, false, 0L, false, null, null, null, null, false, null, null, false, false, null, null, null, null, null, 0.0f, false, false, null, false, null, false, false, null, null, false, false, false, false, false, false, null, false, false, null, false, false, false, false, false, null, false, false, null, null, null, -1, -1, 131071) : xf2Var;
        Configuration configuration = context.getResources().getConfiguration();
        configuration.getClass();
        byte b = 1;
        kn4 f = o35.f(Boolean.valueOf((configuration.uiMode & 48) == 32));
        context.registerComponentCallbacks(new t42(f));
        ya1 ya1Var = new ya1(la5Var.o, (byte) 2);
        this.a = new o(1, context, u42.class, "themeColors", "themeColors(Landroid/content/Context;Z)Lcom/siddastic/launcher/core/data/icons/ThemeColors;", 1, (byte) 1);
        this.b = or4.d0(new ra1(new ha1[]{ha1Var, f, new ta1(new fp(2, null, (byte) 3), ya1Var)}, new r42(this, null), b), ai0Var, rg4.a, a(xf2Var, ((Boolean) f.getValue()).booleanValue(), null));
    }

    public final n42 a(xf2 xf2Var, boolean z, Integer num) {
        boolean z2;
        boolean z3;
        ww4 ww4Var = xf2Var.G;
        v42 v42Var = xf2Var.E;
        int ordinal = ww4Var.ordinal();
        if (ordinal == 0) {
            z2 = z;
        } else if (ordinal == 1) {
            z2 = false;
        } else {
            if (ordinal != 2) {
                kp.r();
                return null;
            }
            z2 = true;
        }
        qw4 qw4Var = xf2Var.A ? (qw4) this.a.k(Boolean.valueOf(z2)) : c;
        int ordinal2 = v42Var.ordinal();
        if (ordinal2 == 0) {
            z3 = false;
        } else if (ordinal2 == 1) {
            z3 = true;
        } else {
            if (ordinal2 != 2) {
                kp.r();
                return null;
            }
            z3 = z2;
        }
        n32 n32Var = xf2Var.D;
        if (n32Var == n32.p && v42Var == v42.q && !z2) {
            n32Var = n32.o;
        }
        n32 n32Var2 = n32Var;
        boolean z4 = n32Var2 == n32.r;
        boolean z5 = xf2Var.A;
        int i = qw4Var.a;
        int i2 = qw4Var.b;
        m42 m42Var = xf2Var.z;
        String str = xf2Var.y;
        boolean z6 = xf2Var.B;
        boolean z7 = z3 && (n32Var2 == n32.q || z4);
        int i3 = -13406748;
        if (z4) {
            Integer num2 = xf2Var.F;
            if (num2 != null) {
                i3 = num2.intValue();
            } else if (num != null) {
                i3 = num.intValue();
            }
        }
        return new n42(z5, i, i2, m42Var, str, n32Var2, z7, i3, z6);
    }
}
