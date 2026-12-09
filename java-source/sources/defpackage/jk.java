package defpackage;

import android.util.LruCache;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class jk implements bg1 {
    public final /* synthetic */ byte o = 1;
    public final /* synthetic */ float p;
    public final /* synthetic */ Object q;

    public /* synthetic */ jk(float f, hn4 hn4Var) {
        this.p = f;
        this.q = hn4Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        Object obj2 = this.q;
        float f = this.p;
        switch (b) {
            case u42.s /* 0 */:
                m42 m42Var = (m42) obj2;
                m20 m20Var = (m20) obj;
                m20Var.getClass();
                LruCache lruCache = kj1.a;
                long d = m20Var.o.d();
                pk2 layoutDirection = m20Var.o.getLayoutDirection();
                m42Var.getClass();
                layoutDirection.getClass();
                int W = b33.W(Float.intBitsToFloat((int) (d >> 32)));
                if (W < 1) {
                    W = 1;
                }
                int W2 = b33.W(Float.intBitsToFloat((int) (d & 4294967295L)));
                int i = W2 >= 1 ? W2 : 1;
                dm3 dm3Var = new dm3(m42Var, Long.valueOf((W << 32) | i));
                LruCache lruCache2 = kj1.a;
                z8 z8Var = (z8) lruCache2.get(dm3Var);
                if (z8Var == null) {
                    pf4 a = m42Var.a(f);
                    z8Var = or4.b(W, i, 0, 28);
                    long floatToRawIntBits = (Float.floatToRawIntBits(i) & 4294967295L) | (Float.floatToRawIntBits(W) << 32);
                    d40 d40Var = new d40();
                    o5 a2 = p5.a(z8Var);
                    c40 c40Var = d40Var.o;
                    tu0 tu0Var = c40Var.a;
                    pk2 pk2Var = c40Var.b;
                    b40 b40Var = c40Var.c;
                    long j = c40Var.d;
                    c40Var.a = m20Var;
                    c40Var.b = layoutDirection;
                    c40Var.c = a2;
                    c40Var.d = floatToRawIntBits;
                    a2.o();
                    n63 a3 = a.a(floatToRawIntBits, layoutDirection, m20Var);
                    Float valueOf = Float.valueOf(0.0f);
                    long j2 = b80.d;
                    dm3[] dm3VarArr = {new dm3(valueOf, new b80(b80.b(0.45f, j2))), new dm3(Float.valueOf(0.5f), new b80(b80.b(0.08f, j2))), new dm3(Float.valueOf(1.0f), new b80(b80.b(0.27f, j2)))};
                    float intBitsToFloat = Float.intBitsToFloat((int) (floatToRawIntBits >> 32));
                    e44.x(d40Var, a3, o63.o(dm3VarArr, 0L, (Float.floatToRawIntBits(Float.intBitsToFloat((int) (floatToRawIntBits & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32)), 0.0f, new to4(d40Var.b() * rk.b, 0.0f, 0, 0, 30), 52);
                    a2.l();
                    c40Var.a = tu0Var;
                    c40Var.b = pk2Var;
                    c40Var.c = b40Var;
                    c40Var.d = j;
                    lruCache2.put(dm3Var, z8Var);
                }
                return m20Var.c(new e6(z8Var, (byte) 2));
            default:
                hn4 hn4Var = (hn4) obj2;
                il2 il2Var = (il2) obj;
                il2Var.getClass();
                d40 d40Var2 = il2Var.o;
                il2Var.a();
                if (((Number) hn4Var.getValue()).floatValue() > 0.0f) {
                    float D = il2Var.D(f) * 1.25f;
                    long b2 = b80.b(((Number) hn4Var.getValue()).floatValue() * 0.9f, b80.d);
                    float intBitsToFloat2 = (Float.intBitsToFloat((int) (d40Var2.d() >> 32)) - D) / 2.0f;
                    long floatToRawIntBits2 = (Float.floatToRawIntBits((Float.intBitsToFloat((int) (d40Var2.d() & 4294967295L)) - D) / 2.0f) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat2) << 32);
                    long floatToRawIntBits3 = (Float.floatToRawIntBits(D) & 4294967295L) | (Float.floatToRawIntBits(D) << 32);
                    float f2 = D * 0.2237f;
                    h01.J(il2Var, b2, floatToRawIntBits2, floatToRawIntBits3, (Float.floatToRawIntBits(f2) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L), new to4(il2Var.D(li5.u), 0.0f, 0, 0, 30), 224);
                }
                return t45.a;
        }
    }

    public /* synthetic */ jk(m42 m42Var, float f) {
        this.q = m42Var;
        this.p = f;
    }
}
