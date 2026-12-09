package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class yk implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ boolean p;
    public final /* synthetic */ boolean q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    public /* synthetic */ yk(boolean z, t01 t01Var, hn4 hn4Var, boolean z2) {
        this.o = (byte) 2;
        this.p = z;
        this.r = t01Var;
        this.s = hn4Var;
        this.q = z2;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        float f;
        float f2;
        List list;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        sk L;
        long t;
        float f8;
        float f9;
        float f10;
        sk skVar;
        float f11;
        t01 t01Var;
        sk skVar2;
        float f12;
        float f13;
        sk skVar3;
        sk skVar4;
        long j;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        float f19;
        float f20;
        int i;
        float f21;
        float f22;
        float f23;
        byte b = this.o;
        pk2 pk2Var = pk2.p;
        t45 t45Var = t45.a;
        boolean z = this.q;
        Object obj2 = this.s;
        Object obj3 = this.r;
        boolean z2 = this.p;
        switch (b) {
            case u42.s /* 0 */:
                zf1 zf1Var = (zf1) obj2;
                t24 t24Var = (t24) obj;
                t24Var.getClass();
                float x = b33.x(((Number) ((re) obj3).d()).floatValue() / 0.4f, 0.0f, 1.0f);
                t24Var.c(1.0f - x);
                if (!z2) {
                    float f24 = 1.0f - (x * 0.15f);
                    t24Var.p(f24);
                    t24Var.q(f24);
                }
                t24Var.I(Float.intBitsToFloat((int) (t24Var.F >> 32)) * b33.x(((Number) zf1Var.a()).floatValue(), 0.0f, 1.0f) * (z ? -1 : 1));
                return t45Var;
            case 1:
                List list2 = (List) obj2;
                h01 h01Var = (h01) obj;
                float f25 = hm0.I;
                h01Var.getClass();
                float D = h01Var.D(hm0.D);
                float D2 = h01Var.D(hm0.E);
                float intBitsToFloat = (Float.intBitsToFloat((int) (h01Var.d() >> 32)) - ((3.0f * D2) + (D * 4.0f))) / 2.0f;
                float intBitsToFloat2 = (Float.intBitsToFloat((int) (h01Var.d() & 4294967295L)) - D) / 2.0f;
                float floatValue = (((Number) ((hn4) obj3).getValue()).floatValue() + 0.8f) % 1.0f;
                boolean z3 = h01Var.getLayoutDirection() == pk2Var;
                int i2 = 0;
                while (i2 < 4) {
                    float f26 = i2;
                    float f27 = ((D + D2) * f26) + intBitsToFloat;
                    boolean z4 = z3;
                    float f28 = D2;
                    h01 h01Var2 = h01Var;
                    hm0.k(D, ((b80) hm0.E0.get(i2)).a, (Float.floatToRawIntBits(f27) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L), h01Var2);
                    h01Var = h01Var2;
                    if (z2) {
                        float f29 = floatValue - ((f26 * 0.15f) + 0.05f);
                        if (f29 >= 0.0f) {
                            float f30 = f29 / 0.06f;
                            if (f30 > 1.0f) {
                                f30 = 1.0f;
                            }
                            float f31 = 1.0f - f30;
                            float sin = ((((float) Math.sin(3.1415927f * f30)) * 0.15f) + 1.0f) - ((f31 * f31) * f31);
                            float f32 = floatValue > 0.9f ? 1.0f - ((floatValue - 0.9f) / 0.100000024f) : 1.0f;
                            int floor = ((int) Math.floor(f29 / 0.18f)) + 1;
                            if (floor > 3) {
                                floor = 3;
                            }
                            qv4 qv4Var = (qv4) list2.get(floor - 1);
                            float D3 = h01Var.D(z ? hm0.F : hm0.G);
                            f3 = floatValue;
                            if (z) {
                                f6 = 2.0f;
                                f7 = Math.max(D3, (h01Var.D(hm0.H) * 2.0f) + ((int) (qv4Var.c >> 32)));
                            } else {
                                f6 = 2.0f;
                                f7 = D3;
                            }
                            float D4 = z4 ? h01Var.D(f25) + (f27 - (f7 / f6)) : ((f27 + D) - (f7 / f6)) - h01Var.D(f25);
                            float D5 = h01Var.D(f25) + (intBitsToFloat2 - (D3 / f6));
                            f = f25;
                            f2 = D;
                            long floatToRawIntBits = (Float.floatToRawIntBits((f7 / f6) + D4) << 32) | (Float.floatToRawIntBits(D5 + r9) & 4294967295L);
                            list = list2;
                            L = h01Var.L();
                            f4 = intBitsToFloat;
                            f5 = intBitsToFloat2;
                            t = L.t();
                            L.i().o();
                            try {
                                ((m04) L.o).q(sin, sin, floatToRawIntBits);
                                h01.J(h01Var, b80.b(f32, hm0.v0), (Float.floatToRawIntBits(D4) << 32) | (Float.floatToRawIntBits(D5) & 4294967295L), (Float.floatToRawIntBits(f7) << 32) | (Float.floatToRawIntBits(D3) & 4294967295L), (Float.floatToRawIntBits(r9) << 32) | (Float.floatToRawIntBits(r9) & 4294967295L), null, 240);
                                h01Var = h01Var;
                                if (z) {
                                    long j2 = qv4Var.c;
                                    bj6.a(h01Var, qv4Var, (Float.floatToRawIntBits(ru3.b(f7, (int) (j2 >> 32), 2.0f, D4)) << 32) | (Float.floatToRawIntBits(ru3.b(D3, (int) (j2 & 4294967295L), 2.0f, D5)) & 4294967295L), f32, 242);
                                }
                                i2++;
                                D2 = f28;
                                floatValue = f3;
                                D = f2;
                                z3 = z4;
                                list2 = list;
                                f25 = f;
                                intBitsToFloat = f4;
                                intBitsToFloat2 = f5;
                            } finally {
                                ru3.w(L, t);
                            }
                        }
                    }
                    f = f25;
                    f2 = D;
                    list = list2;
                    f3 = floatValue;
                    f4 = intBitsToFloat;
                    f5 = intBitsToFloat2;
                    i2++;
                    D2 = f28;
                    floatValue = f3;
                    D = f2;
                    z3 = z4;
                    list2 = list;
                    f25 = f;
                    intBitsToFloat = f4;
                    intBitsToFloat2 = f5;
                }
                return t45Var;
            default:
                t01 t01Var2 = (t01) obj3;
                hn4 hn4Var = (hn4) obj2;
                h01 h01Var3 = (h01) obj;
                float f33 = hm0.r;
                float f34 = hm0.q;
                float f35 = hm0.p;
                float f36 = hm0.s;
                float f37 = hm0.o;
                float f38 = hm0.n;
                float f39 = hm0.m;
                float f40 = 2.0f;
                float f41 = hm0.l;
                float f42 = hm0.k;
                float f43 = hm0.j;
                float f44 = hm0.h;
                List list3 = hm0.E0;
                h01Var3.getClass();
                float D6 = h01Var3.D(hm0.g);
                float D7 = h01Var3.D(hm0.i);
                float D8 = h01Var3.D(hm0.f);
                float f45 = f34;
                float f46 = f35;
                float intBitsToFloat3 = Float.intBitsToFloat((int) (h01Var3.d() >> 32)) - (D6 * 2.0f);
                pk2 layoutDirection = h01Var3.getLayoutDirection();
                t01 t01Var3 = t01.o;
                if (layoutDirection == pk2Var) {
                    long o0 = h01Var3.o0();
                    L = h01Var3.L();
                    float f47 = f36;
                    float f48 = f37;
                    t = L.t();
                    L.i().o();
                    try {
                        try {
                            ((m04) L.o).q(-1.0f, 1.0f, o0);
                            long floatToRawIntBits2 = (Float.floatToRawIntBits(D6) << 32) | (Float.floatToRawIntBits(D8) & 4294967295L);
                            long floatToRawIntBits3 = (Float.floatToRawIntBits(intBitsToFloat3) << 32) | (Float.floatToRawIntBits(D7) & 4294967295L);
                            float f49 = D7 / 2.0f;
                            h01.J(h01Var3, hm0.j0, floatToRawIntBits2, floatToRawIntBits3, (Float.floatToRawIntBits(f49) & 4294967295L) | (Float.floatToRawIntBits(f49) << 32), null, 240);
                            h01 h01Var4 = h01Var3;
                            float D9 = D8 + D7 + h01Var4.D(f44);
                            float D10 = h01Var4.D(f43);
                            float f50 = (intBitsToFloat3 - D10) / 4.0f;
                            if (z2) {
                                f15 = f50;
                                float D11 = h01Var4.D(f41) / 2.0f;
                                h01.J(h01Var4, b80.b(0.7f, b80.d), (Float.floatToRawIntBits(D6) << 32) | (Float.floatToRawIntBits(D9) & 4294967295L), (Float.floatToRawIntBits(h01Var4.D(f42)) << 32) | (Float.floatToRawIntBits(h01Var4.D(f41)) & 4294967295L), (Float.floatToRawIntBits(D11) << 32) | (Float.floatToRawIntBits(D11) & 4294967295L), null, 240);
                                float D12 = h01Var4.D(f41) + h01Var4.D(f39) + D9;
                                int i3 = 0;
                                while (i3 < 5) {
                                    h01 h01Var5 = h01Var4;
                                    float f51 = D10;
                                    hm0.k(f51, ((b80) list3.get((i3 + 3) % list3.size())).a, (Float.floatToRawIntBits((i3 * f15) + D6) << 32) | (Float.floatToRawIntBits(D12) & 4294967295L), h01Var5);
                                    h01Var4 = h01Var5;
                                    i3++;
                                    D12 = D12;
                                    D10 = f51;
                                }
                                f14 = D10;
                                D9 = f14 + h01Var4.D(f44) + D12;
                            } else {
                                f14 = D10;
                                f15 = f50;
                            }
                            float f52 = D9;
                            float D13 = t01Var2 == t01Var3 ? f14 + h01Var4.D(f44) : h01Var4.D(f38);
                            float floatValue2 = ((Number) hn4Var.getValue()).floatValue() * D13 * (t01Var2 == t01Var3 ? 1 : 3);
                            float intBitsToFloat4 = Float.intBitsToFloat((int) (h01Var4.d() >> 32));
                            float intBitsToFloat5 = Float.intBitsToFloat((int) (h01Var4.d() & 4294967295L));
                            sk L2 = h01Var4.L();
                            long t2 = L2.t();
                            L2.i().o();
                            try {
                                ((m04) L2.o).e(0.0f, f52, intBitsToFloat4, intBitsToFloat5, 1);
                                float f53 = f52;
                                int i4 = 0;
                                while (true) {
                                    if (((i4 * D13) + f53) - floatValue2 < Float.intBitsToFloat((int) (h01Var4.d() & 4294967295L))) {
                                        if (t01Var2 == t01Var3) {
                                            int i5 = 0;
                                            while (i5 < 5) {
                                                h01 h01Var6 = h01Var4;
                                                hm0.k(f14, ((b80) list3.get(i5 % list3.size())).a, (Float.floatToRawIntBits((i5 * f15) + D6) << 32) | (Float.floatToRawIntBits(r11) & 4294967295L), h01Var6);
                                                h01Var4 = h01Var6;
                                                i5++;
                                                f14 = f14;
                                                floatValue2 = floatValue2;
                                                D13 = D13;
                                            }
                                            f16 = D13;
                                            f17 = floatValue2;
                                            i = i4;
                                            f19 = f14;
                                            f21 = f46;
                                            f20 = f47;
                                            f18 = f48;
                                            f22 = f53;
                                            f23 = f45;
                                        } else {
                                            f16 = D13;
                                            f17 = floatValue2;
                                            float f54 = f14;
                                            f18 = f48;
                                            h01 h01Var7 = h01Var4;
                                            f19 = f54;
                                            hm0.k(h01Var4.D(f18), ((b80) list3.get(i4 % 3)).a, (Float.floatToRawIntBits(D6) << 32) | (Float.floatToRawIntBits(r11) & 4294967295L), h01Var7);
                                            f20 = f47;
                                            i = i4;
                                            f21 = f46;
                                            f22 = f53;
                                            f23 = f45;
                                            float D14 = h01Var7.D(f20) / 2.0f;
                                            h01.J(h01Var7, hm0.j0, (Float.floatToRawIntBits((D6 + r19) + h01Var7.D(f21)) << 32) | (Float.floatToRawIntBits(ru3.b(r19, r2, f40, r11)) & 4294967295L), (Float.floatToRawIntBits(h01Var7.D(f23) - (h01Var7.D(f33) * (i % 3))) << 32) | (Float.floatToRawIntBits(r2) & 4294967295L), (Float.floatToRawIntBits(D14) << 32) | (Float.floatToRawIntBits(D14) & 4294967295L), null, 240);
                                            h01Var4 = h01Var7;
                                        }
                                        f48 = f18;
                                        f47 = f20;
                                        f45 = f23;
                                        floatValue2 = f17;
                                        f14 = f19;
                                        f53 = f22;
                                        f40 = 2.0f;
                                        f46 = f21;
                                        i4 = i + 1;
                                        D13 = f16;
                                    } else {
                                        L2.i().l();
                                        L2.D(t2);
                                        if (z) {
                                            float q = hm0.q(((Number) hn4Var.getValue()).floatValue());
                                            if (q > 0.0f) {
                                                hm0.n(h01Var4, q);
                                            }
                                        }
                                    }
                                }
                            } catch (Throwable th) {
                                skVar4 = L;
                                j = t;
                                try {
                                    L2.i().l();
                                    L2.D(t2);
                                    throw th;
                                } catch (Throwable th2) {
                                    th = th2;
                                    ru3.w(skVar4, j);
                                    throw th;
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            skVar4 = L;
                            j = t;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        skVar4 = L;
                        j = t;
                    }
                } else {
                    float f55 = D7 / 2.0f;
                    h01.J(h01Var3, hm0.j0, (Float.floatToRawIntBits(D6) << 32) | (Float.floatToRawIntBits(D8) & 4294967295L), (Float.floatToRawIntBits(intBitsToFloat3) << 32) | (Float.floatToRawIntBits(D7) & 4294967295L), (Float.floatToRawIntBits(f55) << 32) | (Float.floatToRawIntBits(f55) & 4294967295L), null, 240);
                    h01 h01Var8 = h01Var3;
                    float D15 = h01Var8.D(f44) + D8 + D7;
                    float D16 = h01Var8.D(f43);
                    float f56 = (intBitsToFloat3 - D16) / 4.0f;
                    if (z2) {
                        f9 = f56;
                        float D17 = h01Var8.D(f41) / 2.0f;
                        h01.J(h01Var8, b80.b(0.7f, b80.d), (Float.floatToRawIntBits(D6) << 32) | (Float.floatToRawIntBits(D15) & 4294967295L), (Float.floatToRawIntBits(h01Var8.D(f42)) << 32) | (Float.floatToRawIntBits(h01Var8.D(f41)) & 4294967295L), (Float.floatToRawIntBits(D17) << 32) | (Float.floatToRawIntBits(D17) & 4294967295L), null, 240);
                        float D18 = h01Var8.D(f39) + h01Var8.D(f41) + D15;
                        int i6 = 0;
                        while (i6 < 5) {
                            h01 h01Var9 = h01Var8;
                            hm0.k(D16, ((b80) list3.get((i6 + 3) % list3.size())).a, (Float.floatToRawIntBits((i6 * f9) + D6) << 32) | (Float.floatToRawIntBits(r50) & 4294967295L), h01Var9);
                            h01Var8 = h01Var9;
                            i6++;
                            D18 = D18;
                        }
                        f8 = D16;
                        f10 = h01Var8.D(f44) + f8 + D18;
                    } else {
                        f8 = D16;
                        f9 = f56;
                        f10 = D15;
                    }
                    float D19 = t01Var2 == t01Var3 ? h01Var8.D(f44) + f8 : h01Var8.D(f38);
                    float floatValue3 = ((Number) hn4Var.getValue()).floatValue() * D19 * (t01Var2 == t01Var3 ? 1 : 3);
                    float intBitsToFloat6 = Float.intBitsToFloat((int) (h01Var8.d() >> 32));
                    float intBitsToFloat7 = Float.intBitsToFloat((int) (h01Var8.d() & 4294967295L));
                    sk L3 = h01Var8.L();
                    long t3 = L3.t();
                    L3.i().o();
                    try {
                        ((m04) L3.o).e(0.0f, f10, intBitsToFloat6, intBitsToFloat7, 1);
                        float f57 = f10;
                        int i7 = 0;
                        while (true) {
                            float f58 = floatValue3;
                            h01 h01Var10 = h01Var8;
                            if (((i7 * D19) + f57) - floatValue3 < Float.intBitsToFloat((int) (h01Var8.d() & 4294967295L))) {
                                if (t01Var2 == t01Var3) {
                                    int i8 = 0;
                                    while (i8 < 5) {
                                        try {
                                            skVar3 = L3;
                                        } catch (Throwable th5) {
                                            th = th5;
                                            skVar3 = L3;
                                        }
                                        try {
                                            hm0.k(f8, ((b80) list3.get(i8 % list3.size())).a, (Float.floatToRawIntBits((i8 * f9) + D6) << 32) | (Float.floatToRawIntBits(r11) & 4294967295L), h01Var10);
                                            i8++;
                                            f8 = f8;
                                            h01Var10 = h01Var10;
                                            L3 = skVar3;
                                            t01Var3 = t01Var3;
                                            D19 = D19;
                                        } catch (Throwable th6) {
                                            th = th6;
                                            skVar = skVar3;
                                            ru3.w(skVar, t3);
                                            throw th;
                                        }
                                    }
                                    f11 = D19;
                                    t01Var = t01Var3;
                                    skVar2 = L3;
                                    f12 = f8;
                                    h01Var8 = h01Var10;
                                    f13 = f46;
                                } else {
                                    f11 = D19;
                                    t01Var = t01Var3;
                                    skVar2 = L3;
                                    float f59 = f8;
                                    h01Var8 = h01Var10;
                                    f12 = f59;
                                    hm0.k(h01Var8.D(f37), ((b80) list3.get(i7 % 3)).a, (Float.floatToRawIntBits(D6) << 32) | (Float.floatToRawIntBits(r11) & 4294967295L), h01Var8);
                                    float D20 = h01Var8.D(f36);
                                    f13 = f46;
                                    long floatToRawIntBits4 = (Float.floatToRawIntBits((D6 + r19) + h01Var8.D(f13)) << 32) | (Float.floatToRawIntBits(ru3.b(r19, D20, 2.0f, r11)) & 4294967295L);
                                    long floatToRawIntBits5 = (Float.floatToRawIntBits(h01Var8.D(f45) - (h01Var8.D(f33) * (i7 % 3))) << 32) | (Float.floatToRawIntBits(D20) & 4294967295L);
                                    float f60 = D20 / 2.0f;
                                    h01.J(h01Var8, hm0.j0, floatToRawIntBits4, floatToRawIntBits5, (Float.floatToRawIntBits(f60) << 32) | (Float.floatToRawIntBits(f60) & 4294967295L), null, 240);
                                }
                                i7++;
                                floatValue3 = f58;
                                f46 = f13;
                                f8 = f12;
                                L3 = skVar2;
                                t01Var3 = t01Var;
                                D19 = f11;
                            } else {
                                ru3.w(L3, t3);
                                if (z) {
                                    float q2 = hm0.q(((Number) hn4Var.getValue()).floatValue());
                                    if (q2 > 0.0f) {
                                        hm0.n(h01Var10, q2);
                                    }
                                }
                            }
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        skVar = L3;
                    }
                }
                return t45Var;
        }
    }

    public /* synthetic */ yk(Object obj, boolean z, Object obj2, boolean z2, byte b) {
        this.o = b;
        this.r = obj;
        this.p = z;
        this.s = obj2;
        this.q = z2;
    }
}
