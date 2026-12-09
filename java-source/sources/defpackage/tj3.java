package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class tj3 {
    public static final lm4 a = or4.c0(1.0f, 144.0f, null, 4);

    public static final g53 a(g53 g53Var, final rj3 rj3Var, final boolean z, final float f) {
        g53Var.getClass();
        rj3Var.getClass();
        return n63.C(g53Var, new bg1() { // from class: sj3
            @Override // defpackage.bg1
            public final Object k(Object obj) {
                t24 t24Var = (t24) obj;
                t24Var.getClass();
                float c = rj3.this.c(t24Var);
                boolean z2 = z;
                float intBitsToFloat = Float.intBitsToFloat((int) (z2 ? t24Var.F & 4294967295L : t24Var.F >> 32));
                t45 t45Var = t45.a;
                if (c == 0.0f || intBitsToFloat <= 0.0f) {
                    return t45Var;
                }
                float abs = ((Math.abs(c) * 0.62f) / intBitsToFloat) + 1.0f;
                float abs2 = 1.0f - (Math.abs(c) / (t24Var.H.b() * f));
                if (abs2 < 0.0f) {
                    abs2 = 0.0f;
                }
                float f2 = 0.38f * c;
                if (z2) {
                    t24Var.q(abs);
                    t24Var.p(abs2);
                    t24Var.F(ok4.a(0.5f, c > 0.0f ? 1.0f : 0.0f));
                    t24Var.K(-f2);
                    return t45Var;
                }
                t24Var.p(abs);
                t24Var.q(abs2);
                t24Var.F(ok4.a(c <= 0.0f ? 1.0f : 0.0f, 0.5f));
                t24Var.I(f2);
                return t45Var;
            }
        });
    }

    public static final rj3 b(int i, int i2, ih1 ih1Var) {
        float f = (i2 & 1) != 0 ? 60.0f : 20.0f;
        Object P = ih1Var.P();
        Object obj = yb0.a;
        if (P == obj) {
            P = kp0.y(ih1Var);
            ih1Var.m0(P);
        }
        ai0 ai0Var = (ai0) P;
        boolean booleanValue = ((Boolean) ih1Var.j(zy3.a)).booleanValue();
        boolean f2 = ((((i & 14) ^ 6) > 4 && ih1Var.c(f)) || (i & 6) == 4) | ih1Var.f(ai0Var) | ih1Var.g(booleanValue);
        Object P2 = ih1Var.P();
        if (f2 || P2 == obj) {
            P2 = new rj3(f, ai0Var, !booleanValue);
            ih1Var.m0(P2);
        }
        return (rj3) P2;
    }
}
