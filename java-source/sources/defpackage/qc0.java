package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class qc0 {
    public static final t11 a = new t11(new l3(13), (byte) 1);
    public static final t11 b = new t11(new l3(14), (byte) 1);
    public static final t11 c = new t11(new l3(20), (byte) 1);
    public static final t11 d = new t11(new l3(21), (byte) 1);
    public static final t11 e = new t11(new l3(22), (byte) 1);
    public static final t11 f = new t11(new l3(23), (byte) 1);
    public static final t11 g = new t11(new l3(25), (byte) 1);
    public static final t11 h = new t11(new l3(26), (byte) 1);
    public static final t11 i = new t11(new l3(27), (byte) 1);
    public static final t11 j = new t11(new l3(28), (byte) 1);
    public static final t11 k = new t11(new l3(24), (byte) 1);
    public static final t11 l = new t11(new l3(29), (byte) 1);
    public static final t11 m = new t11(new oc0((byte) 0), (byte) 1);
    public static final t11 n = new t11(new oc0((byte) 1), (byte) 1);
    public static final t11 o = new t11(new oc0((byte) 2), (byte) 1);
    public static final t11 p;
    public static final t11 q;
    public static final t11 r;
    public static final t11 s;
    public static final t11 t;
    public static final t11 u;
    public static final t11 v;
    public static final t11 w;
    public static final t11 x;
    public static final t11 y;

    static {
        new gr4(new oc0((byte) 7));
        p = new t11(new oc0((byte) 3), (byte) 1);
        q = new t11(new oc0((byte) 4), (byte) 1);
        r = new t11(new oc0((byte) 5), (byte) 1);
        s = new t11(new oc0((byte) 6), (byte) 1);
        t = new t11(new l3((byte) 15), (byte) 1);
        u = new t11(new l3((byte) 16), (byte) 1);
        v = new t11(new l3((byte) 17), (byte) 1);
        w = new t11(new l3((byte) 18), (byte) 1);
        x = new t11(new l3((byte) 19), (byte) 0);
        y = new t11(new oc0((byte) 9), (byte) 1);
    }

    public static final void a(wj3 wj3Var, od odVar, ab0 ab0Var, ih1 ih1Var, int i2) {
        ih1Var.e0(1925803616);
        int i3 = i2 | (ih1Var.f(wj3Var) ? 4 : 2) | (ih1Var.f(odVar) ? 32 : 16) | (ih1Var.h(ab0Var) ? 256 : 128);
        if (ih1Var.U(i3 & 1, (i3 & 147) != 146)) {
            n6 n6Var = (n6) wj3Var;
            yw3 a2 = a.a(n6Var.getAccessibilityManager());
            yw3 a3 = b.a(n6Var.m15getAutofill());
            yw3 a4 = d.a(n6Var.m16getAutofillManager());
            yw3 a5 = c.a(n6Var.getAutofillTree());
            yw3 a6 = e.a(n6Var.getClipboardManager());
            yw3 a7 = f.a(n6Var.getClipboard());
            yw3 a8 = h.a(n6Var.getDensity());
            yw3 a9 = i.a(n6Var.getFocusOwner());
            yw3 a10 = j.a(n6Var.getFontLoader());
            a10.g = false;
            yw3 a11 = k.a(n6Var.getFontFamilyResolver());
            a11.g = false;
            yw3 a12 = l.a(n6Var.getHapticFeedBack());
            int i4 = i3 & 14;
            boolean z = i4 == 4;
            Object P = ih1Var.P();
            g70 g70Var = yb0.a;
            if (z || P == g70Var) {
                P = new a6(n6Var, (byte) 4);
                ih1Var.m0(P);
            }
            yw3 c2 = m.c((bg1) P);
            yw3 a13 = n.a(n6Var.getLayoutDirection());
            boolean z2 = i4 == 4;
            Object P2 = ih1Var.P();
            if (z2 || P2 == g70Var) {
                P2 = new a6(n6Var, (byte) 5);
                ih1Var.m0(P2);
            }
            yw3 c3 = p.c((bg1) P2);
            boolean z3 = i4 == 4;
            Object P3 = ih1Var.P();
            if (z3 || P3 == g70Var) {
                P3 = new a6(n6Var, (byte) 6);
                ih1Var.m0(P3);
            }
            yw3 c4 = q.c((bg1) P3);
            boolean z4 = i4 == 4;
            Object P4 = ih1Var.P();
            if (z4 || P4 == g70Var) {
                P4 = new a6(n6Var, (byte) 7);
                ih1Var.m0(P4);
            }
            yw3 c5 = r.c((bg1) P4);
            yw3 a14 = s.a(odVar);
            yw3 a15 = t.a(n6Var.getViewConfiguration());
            yw3 a16 = u.a(n6Var.getWindowInfo());
            boolean z5 = i4 == 4;
            Object P5 = ih1Var.P();
            if (z5 || P5 == g70Var) {
                P5 = new a6(n6Var, (byte) 8);
                ih1Var.m0(P5);
            }
            b33.b(new yw3[]{a2, a3, a4, a5, a6, a7, a8, a9, a10, a11, a12, c2, a13, c3, c4, c5, a14, a15, a16, w.c((bg1) P5), g.a(n6Var.getGraphicsContext()), zt2.a.a(n6Var.getRetainedValuesStore()), o.a(n6Var.getLocaleList())}, ab0Var, ih1Var, 8 | ((i3 >> 3) & 112));
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new q4((byte) 1, i2, wj3Var, odVar, ab0Var);
        }
    }

    public static final void b(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }
}
