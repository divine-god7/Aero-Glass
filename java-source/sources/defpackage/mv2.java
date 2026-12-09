package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class mv2 {
    public static final lm4 a = or4.c0(1.2f, 300.0f, null, 4);
    public static final lm4 b = or4.c0(1.0f, 72.0f, null, 4);
    public static final float c = 40.0f;
    public static final float d = 40.0f;

    public static final void a(final bv2 bv2Var, final int i, final zf1 zf1Var, final zf1 zf1Var2, final zf1 zf1Var3, final g53 g53Var, final List list, final ab0 ab0Var, ih1 ih1Var, final int i2) {
        int i3;
        Object obj;
        int i4;
        zf1Var.getClass();
        zf1Var2.getClass();
        zf1Var3.getClass();
        ih1Var.e0(-1109190496);
        if ((i2 & 6) == 0) {
            i3 = (ih1Var.f(bv2Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ih1Var.d(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= ih1Var.h(zf1Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= ih1Var.h(zf1Var2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= ih1Var.h(zf1Var3) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= ih1Var.f(g53Var) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i3 |= (2097152 & i2) == 0 ? ih1Var.f(list) : ih1Var.h(list) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i3 |= ih1Var.h(ab0Var) ? 8388608 : 4194304;
        }
        if (ih1Var.U(i3 & 1, (4793491 & i3) != 4793490)) {
            Object P = ih1Var.P();
            Object obj2 = yb0.a;
            if (P == obj2) {
                P = kp0.y(ih1Var);
                ih1Var.m0(P);
            }
            ai0 ai0Var = (ai0) P;
            w83 F = ux5.F(zf1Var, ih1Var);
            w83 F2 = ux5.F(zf1Var2, ih1Var);
            w83 F3 = ux5.F(zf1Var3, ih1Var);
            int i5 = i3 & 14;
            boolean z = i5 == 4;
            Object P2 = ih1Var.P();
            if (z || P2 == obj2) {
                P2 = new dv2(bv2Var, (byte) 0);
                ih1Var.m0(P2);
            }
            kp0.i(bv2Var, (bg1) P2, ih1Var);
            boolean z2 = i5 == 4;
            Object P3 = ih1Var.P();
            if (z2 || P3 == obj2) {
                P3 = new iv2(bv2Var, null, (byte) 0);
                ih1Var.m0(P3);
            }
            kp0.n((pg1) P3, ih1Var, bv2Var);
            final bz3 bz3Var = new bz3();
            ArrayList F0 = v70.F0(w70.Q(ab0Var), list);
            boolean h = (i5 == 4) | ih1Var.h(ai0Var) | ih1Var.f(F2) | ih1Var.f(F) | ih1Var.f(F3);
            Object P4 = ih1Var.P();
            if (h || P4 == obj2) {
                obj = obj2;
                i4 = i5;
                P4 = new bg0(bv2Var, ai0Var, F2, F, F3);
                ih1Var.m0(P4);
            } else {
                obj = obj2;
                i4 = i5;
            }
            g53 a2 = tq4.a(g53Var, bv2Var, (PointerInputEventHandler) P4);
            boolean h2 = ih1Var.h(ai0Var) | (i4 == 4);
            Object P5 = ih1Var.P();
            if (h2 || P5 == obj) {
                P5 = new ow1(bv2Var, ai0Var, (byte) 17);
                ih1Var.m0(P5);
            }
            final byte b2 = 0;
            final byte b3 = 1;
            g53 r = d7.r(n63.C(va4.b(a2, false, (bg1) P5), new bg1() { // from class: ev2
                @Override // defpackage.bg1
                public final Object k(Object obj3) {
                    byte b4 = b2;
                    t45 t45Var = t45.a;
                    bv2 bv2Var2 = bv2Var;
                    bz3 bz3Var2 = bz3Var;
                    switch (b4) {
                        case u42.s /* 0 */:
                            t24 t24Var = (t24) obj3;
                            t24Var.getClass();
                            t24Var.i(bz3Var2.o - Float.intBitsToFloat((int) (4294967295L & t24Var.F)) < bv2Var2.i ? 1 : 0);
                            break;
                        default:
                            il2 il2Var = (il2) obj3;
                            il2Var.getClass();
                            il2Var.a();
                            float intBitsToFloat = bz3Var2.o - Float.intBitsToFloat((int) (4294967295L & il2Var.o.d()));
                            if (intBitsToFloat < bv2Var2.i) {
                                dm3 dm3Var = new dm3(Float.valueOf(0.0f), new b80(b80.k));
                                Float valueOf = Float.valueOf(0.5f);
                                long j = b80.b;
                                h01.G(il2Var, o63.v(new dm3[]{dm3Var, new dm3(valueOf, new b80(b80.b(0.35f, j))), new dm3(Float.valueOf(1.0f), new b80(j))}, -intBitsToFloat, bv2Var2.i - intBitsToFloat, 8), 0L, 0L, 0.0f, null, 6, 62);
                                break;
                            }
                            break;
                    }
                    return t45Var;
                }
            }), new bg1() { // from class: ev2
                @Override // defpackage.bg1
                public final Object k(Object obj3) {
                    byte b4 = b3;
                    t45 t45Var = t45.a;
                    bv2 bv2Var2 = bv2Var;
                    bz3 bz3Var2 = bz3Var;
                    switch (b4) {
                        case u42.s /* 0 */:
                            t24 t24Var = (t24) obj3;
                            t24Var.getClass();
                            t24Var.i(bz3Var2.o - Float.intBitsToFloat((int) (4294967295L & t24Var.F)) < bv2Var2.i ? 1 : 0);
                            break;
                        default:
                            il2 il2Var = (il2) obj3;
                            il2Var.getClass();
                            il2Var.a();
                            float intBitsToFloat = bz3Var2.o - Float.intBitsToFloat((int) (4294967295L & il2Var.o.d()));
                            if (intBitsToFloat < bv2Var2.i) {
                                dm3 dm3Var = new dm3(Float.valueOf(0.0f), new b80(b80.k));
                                Float valueOf = Float.valueOf(0.5f);
                                long j = b80.b;
                                h01.G(il2Var, o63.v(new dm3[]{dm3Var, new dm3(valueOf, new b80(b80.b(0.35f, j))), new dm3(Float.valueOf(1.0f), new b80(j))}, -intBitsToFloat, bv2Var2.i - intBitsToFloat, 8), 0L, 0L, 0.0f, null, 6, 62);
                                break;
                            }
                            break;
                    }
                    return t45Var;
                }
            });
            a9 a9Var = new a9(bv2Var, i, bz3Var);
            ab0 ab0Var2 = new ab0(1271844412, true, new iz4(F0, (byte) 5));
            boolean f = ih1Var.f(a9Var);
            Object P6 = ih1Var.P();
            if (f || P6 == obj) {
                P6 = new m63(a9Var);
                ih1Var.m0(P6);
            }
            i33 i33Var = (i33) P6;
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l = ih1Var.l();
            g53 U = w70.U(ih1Var, r);
            sb0.d.getClass();
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(gl2.g0);
            } else {
                ih1Var.p0();
            }
            lo4.d(c53.t, ih1Var, i33Var);
            lo4.d(c53.s, ih1Var, l);
            lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
            lo4.c(ih1Var);
            lo4.d(c53.r, ih1Var, U);
            ab0Var2.f(ih1Var, 0);
            ih1Var.q(true);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new pg1() { // from class: fv2
                @Override // defpackage.pg1
                public final Object f(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    mv2.a(bv2.this, i, zf1Var, zf1Var2, zf1Var3, g53Var, list, ab0Var, (ih1) obj3, e44.Z(i2 | 1));
                    return t45.a;
                }
            };
        }
    }

    public static final ArrayList b(float[] fArr, int i, float f, oq3 oq3Var) {
        int y = b33.y((fArr.length - i) - 1, 0, 2);
        float f2 = oq3Var.d;
        float f3 = f - (y * f2);
        int length = fArr.length;
        v44[] v44VarArr = new v44[length];
        float f4 = f3 - fArr[i];
        for (int i2 = i - 1; -1 < i2; i2--) {
            f4 -= fArr[i2];
            v44VarArr[i2] = new v44(f4, 1.0f, 1.0f);
        }
        int length2 = fArr.length;
        for (int i3 = i; i3 < length2; i3++) {
            int i4 = i3 - i;
            float f5 = i4 > y ? y : i4;
            v44VarArr[i3] = new v44(((f2 * f5) + f3) - fArr[i3], 1.0f - (f5 * 0.06f), i4 <= y ? 1.0f : 0.0f);
        }
        ArrayList arrayList = new ArrayList(length);
        for (int i5 = 0; i5 < length; i5++) {
            v44 v44Var = v44VarArr[i5];
            if (v44Var == null) {
                kp.q("Required value was null.");
                return null;
            }
            arrayList.add(v44Var);
        }
        return arrayList;
    }

    public static final float c(float f, float f2) {
        if (f <= 0.0f || f2 <= 0.0f) {
            return 0.0f;
        }
        float f3 = f2 / 0.55f;
        float f4 = f / f2;
        if (f4 > 0.99f) {
            f4 = 0.99f;
        }
        return ((1.0f / (1.0f - f4)) - 1.0f) * f3;
    }
}
