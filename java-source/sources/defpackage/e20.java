package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class e20 {
    public static final Map a = v23.Z(new dm3(d20.H, new qv0(w70.R(new b80(x92.c(4278456863L)), new b80(x92.c(4278661701L)), new b80(x92.c(4278934627L))), w70.R(new ys1(0.18f, 0.22f, 0.55f, x92.c(3208042179L)), new ys1(0.92f, 0.48f, 0.5f, x92.c(2570021887L)), new ys1(0.3f, 0.86f, 0.6f, x92.b(1937699540)), new ys1(0.75f, 0.92f, 0.35f, x92.c(2149292714L))))), new dm3(d20.I, new qv0(w70.R(new b80(x92.c(4279570227L)), new b80(x92.c(4283049060L)), new b80(x92.c(4291055722L)), new b80(x92.c(4294285915L))), w70.R(new ys1(0.85f, 0.2f, 0.45f, x92.c(2356896255L)), new ys1(0.15f, 0.55f, 0.5f, x92.c(2162181787L)), new ys1(0.7f, 0.82f, 0.55f, x92.c(2583674987L))))), new dm3(d20.J, new qv0(w70.R(new b80(x92.c(4294965490L)), new b80(x92.c(4294766580L)), new b80(x92.c(4294242559L))), w70.R(new ys1(0.2f, 0.18f, 0.5f, x92.c(2365568410L)), new ys1(0.88f, 0.4f, 0.45f, x92.c(2580133631L)), new ys1(0.25f, 0.72f, 0.5f, x92.b(1946132160)), new ys1(0.8f, 0.92f, 0.4f, x92.c(2359745791L))))), new dm3(d20.K, new qv0(w70.R(new b80(x92.c(4278650891L)), new b80(x92.c(4279111702L)), new b80(x92.c(4279572515L))), w70.R(new ys1(0.8f, 0.15f, 0.55f, x92.b(1194290175)), new ys1(0.1f, 0.65f, 0.6f, x92.b(948854015)), new ys1(0.65f, 0.95f, 0.45f, x92.b(689943976))))));

    public static final void a(d20 d20Var, g53 g53Var, ih1 ih1Var, int i) {
        int i2;
        d20Var.getClass();
        ih1Var.e0(-1298237708);
        if ((i & 6) == 0) {
            i2 = (ih1Var.d(d20Var.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ih1Var.f(g53Var) ? 32 : 16;
        }
        byte b = 1;
        if (!ih1Var.U(i2 & 1, (i2 & 19) != 18)) {
            ih1Var.X();
        } else if (d20Var.p != 0) {
            ih1Var.d0(381063904);
            o35.d(bx5.a(d20Var.q, 0, ih1Var), g53Var, new hy(0.0f, (d20Var.r * 2.0f) - 1.0f), ae0.a, 0.0f, null, ih1Var, 24632 | ((i2 << 3) & 896), 96);
            ih1Var.q(false);
        } else {
            int i3 = i2;
            ih1Var.d0(381331651);
            boolean z = (i3 & 14) == 4;
            Object P = ih1Var.P();
            byte b2 = 14;
            if (z || P == yb0.a) {
                P = new w(d20Var, b2);
                ih1Var.m0(P);
            }
            n63.b(g53Var, (bg1) P, ih1Var, (i3 >> 3) & 14);
            ih1Var.q(false);
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new tg(d20Var, g53Var, i, b);
        }
    }

    public static final void b(h01 h01Var, d20 d20Var) {
        d20Var.getClass();
        if (d20Var.p != 0) {
            return;
        }
        qv0 qv0Var = (qv0) a.get(d20Var);
        if (qv0Var == null) {
            op6.b(h01Var, d20Var);
            return;
        }
        h01.G(h01Var, o63.u(qv0Var.a, 0.0f, 0.0f, 14), 0L, 0L, 0.0f, null, 0, 126);
        float sqrt = (float) Math.sqrt(Float.intBitsToFloat((int) (h01Var.d() & 4294967295L)) * Float.intBitsToFloat((int) (h01Var.d() >> 32)));
        for (ys1 ys1Var : qv0Var.b) {
            float f = ys1Var.a;
            long j = ys1Var.d;
            float intBitsToFloat = Float.intBitsToFloat((int) (h01Var.d() >> 32)) * f;
            float intBitsToFloat2 = Float.intBitsToFloat((int) (h01Var.d() & 4294967295L)) * ys1Var.b;
            long floatToRawIntBits = (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
            float f2 = ys1Var.c * sqrt;
            h01.s0(h01Var, o63.t(new dm3[]{new dm3(Float.valueOf(0.0f), new b80(j)), new dm3(Float.valueOf(0.5f), new b80(b80.b(b80.c(j) * 0.35f, j))), new dm3(Float.valueOf(1.0f), new b80(b80.k))}, floatToRawIntBits, f2, 8), f2, floatToRawIntBits, 0.0f, 120);
        }
    }
}
