package defpackage;

import android.content.res.Resources;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class wz1 {
    public static final lm4 a = or4.c0(0.94f, 104.0f, null, 4);

    public static final Float a(Resources resources, String str) {
        int identifier = resources.getIdentifier(str, "dimen", "android");
        if (identifier == 0) {
            return null;
        }
        try {
            float f = resources.getFloat(identifier);
            Float valueOf = Float.valueOf(f);
            if (f > 0.0f) {
                return valueOf;
            }
            return null;
        } catch (Resources.NotFoundException unused) {
            return null;
        }
    }

    public static final zf1 b(sz1 sz1Var, ih1 ih1Var) {
        sz1Var.getClass();
        Object P = ih1Var.P();
        Object obj = yb0.a;
        if (P == obj) {
            P = u42.a(0.0f);
            ih1Var.m0(P);
        }
        re reVar = (re) P;
        Boolean bool = (Boolean) ih1Var.j(zy3.a);
        boolean booleanValue = bool.booleanValue();
        Integer valueOf = Integer.valueOf(sz1Var.a.h());
        boolean f = ih1Var.f(sz1Var) | ih1Var.g(booleanValue) | ih1Var.h(reVar);
        Object P2 = ih1Var.P();
        if (f || P2 == obj) {
            P2 = new uz1(reVar, null, sz1Var, booleanValue);
            ih1Var.m0(P2);
        }
        kp0.o(valueOf, bool, (pg1) P2, ih1Var);
        Integer valueOf2 = Integer.valueOf(sz1Var.b.h());
        boolean g = ih1Var.g(booleanValue) | ih1Var.h(reVar) | ih1Var.f(sz1Var);
        Object P3 = ih1Var.P();
        if (g || P3 == obj) {
            P3 = new vz1(reVar, null, sz1Var, booleanValue);
            ih1Var.m0(P3);
        }
        kp0.o(valueOf2, bool, (pg1) P3, ih1Var);
        boolean h = ih1Var.h(reVar);
        Object P4 = ih1Var.P();
        if (h || P4 == obj) {
            P4 = new e9(reVar, (byte) 8);
            ih1Var.m0(P4);
        }
        return (zf1) P4;
    }

    public static g53 c(g53 g53Var, zf1 zf1Var) {
        g53Var.getClass();
        return n63.C(g53Var, new tz1(zf1Var, true, 0.0f, 3));
    }

    public static final float d(Resources resources) {
        resources.getClass();
        Float a2 = a(resources, "config_wallpaperMaxScale");
        if (a2 == null) {
            return 0.0f;
        }
        float floatValue = a2.floatValue();
        Float a3 = a(resources, "config_wallpaperMinScale");
        return (b33.x((floatValue / (a3 != null ? a3.floatValue() : 1.0f)) - 1.0f, 0.0f, 0.2f) * 0.39999998f) / 0.6f;
    }
}
