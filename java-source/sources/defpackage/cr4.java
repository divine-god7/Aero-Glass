package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class cr4 {
    public static final c23 a;
    public static final c23 b;

    static {
        Float valueOf = Float.valueOf(1.0f);
        dm3 dm3Var = new dm3(0, valueOf);
        dm3 dm3Var2 = new dm3(33, Float.valueOf(1.015f));
        dm3 dm3Var3 = new dm3(67, Float.valueOf(1.044f));
        dm3 dm3Var4 = new dm3(100, Float.valueOf(1.096f));
        dm3 dm3Var5 = new dm3(133, Float.valueOf(1.163f));
        Float valueOf2 = Float.valueOf(1.222f);
        dm3 dm3Var6 = new dm3(167, valueOf2);
        dm3 dm3Var7 = new dm3(200, Float.valueOf(1.237f));
        dm3 dm3Var8 = new dm3(233, valueOf2);
        dm3 dm3Var9 = new dm3(267, Float.valueOf(1.185f));
        dm3 dm3Var10 = new dm3(300, Float.valueOf(1.118f));
        dm3 dm3Var11 = new dm3(333, Float.valueOf(1.03f));
        dm3 dm3Var12 = new dm3(367, Float.valueOf(0.956f));
        Float valueOf3 = Float.valueOf(0.904f);
        a = new c23(new dm3[]{dm3Var, dm3Var2, dm3Var3, dm3Var4, dm3Var5, dm3Var6, dm3Var7, dm3Var8, dm3Var9, dm3Var10, dm3Var11, dm3Var12, new dm3(400, valueOf3), new dm3(433, valueOf3), new dm3(467, Float.valueOf(0.918f)), new dm3(500, Float.valueOf(0.933f)), new dm3(533, Float.valueOf(0.948f)), new dm3(567, Float.valueOf(0.963f)), new dm3(600, Float.valueOf(0.978f)), new dm3(633, Float.valueOf(0.985f)), new dm3(667, Float.valueOf(0.992f)), new dm3(700, valueOf)});
        Float valueOf4 = Float.valueOf(0.0f);
        dm3 dm3Var13 = new dm3(0, valueOf4);
        dm3 dm3Var14 = new dm3(80, valueOf4);
        dm3 dm3Var15 = new dm3(183, Float.valueOf(0.058f));
        dm3 dm3Var16 = new dm3(283, valueOf4);
        dm3 dm3Var17 = new dm3(333, Float.valueOf(-0.042f));
        Float valueOf5 = Float.valueOf(-0.025f);
        b = new c23(new dm3[]{dm3Var13, dm3Var14, dm3Var15, dm3Var16, dm3Var17, new dm3(417, valueOf5), new dm3(467, valueOf4), new dm3(525, Float.valueOf(0.025f)), new dm3(625, valueOf4), new dm3(675, valueOf5), new dm3(800, Float.valueOf(-0.012f)), new dm3(900, valueOf4)});
    }

    public static final void a(Object obj, g53 g53Var, ab0 ab0Var, ih1 ih1Var, int i, int i2) {
        int i3;
        g53 g53Var2;
        int i4;
        g53 g53Var3;
        ih1Var.e0(739800045);
        int i5 = (ih1Var.f(obj) ? 4 : 2) | i;
        int i6 = i2 & 2;
        if (i6 != 0) {
            i3 = i5 | 48;
        } else {
            i3 = i5 | (ih1Var.f(g53Var) ? 32 : 16);
        }
        if (ih1Var.U(i3 & 1, (i3 & 147) != 146)) {
            if (i6 != 0) {
                i4 = i3;
                g53Var3 = d53.a;
            } else {
                i4 = i3;
                g53Var3 = g53Var;
            }
            boolean booleanValue = ((Boolean) ih1Var.j(zy3.a)).booleanValue();
            boolean g = ih1Var.g(booleanValue);
            Object P = ih1Var.P();
            if (g || P == yb0.a) {
                P = new gi((byte) 23, booleanValue);
                ih1Var.m0(P);
            }
            gj0.b(obj, g53Var3, (bg1) P, null, "symbolReplace", null, d7.I(-1499969154, new fm2(ab0Var, (byte) 2), ih1Var), ih1Var, (i4 & 14) | 1597440 | (i4 & 112), 40);
            g53Var2 = g53Var3;
        } else {
            ih1Var.X();
            g53Var2 = g53Var;
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new je0(obj, g53Var2, ab0Var, i, i2);
        }
    }

    public static final g53 b(g53 g53Var, Serializable serializable) {
        g53Var.getClass();
        return g53Var.f(new ar4(serializable, zq4.p));
    }

    public static final g53 c(Integer num) {
        return new ar4(num, zq4.q);
    }
}
