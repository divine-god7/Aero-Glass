package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class cg0 {
    public static final List a = w70.R(re0.A, re0.B, re0.C, re0.D, re0.E, re0.F);
    public static final float b = 402.0f;
    public static final float c = 69.0f;
    public static final float d = 16.0f;
    public static final float e = 133.0f;
    public static final float f = 77.0f;
    public static final float g = 44.0f;
    public static final float h = 24.0f;
    public static final float i = 21.0f;
    public static final float j = 24.0f;
    public static final float k = 24.0f;
    public static final float l = 92.0f;
    public static final float m = 23.0f;
    public static final float n = 45.0f;
    public static final float o = 7.0f;
    public static final float p = 14.0f;
    public static final float q = 40.0f;
    public static final float r = 16.0f;
    public static final float s = 18.0f;
    public static final float t = 5.0f;
    public static final float u = 40.0f;
    public static final float v = 13.0f;
    public static final float w = 15.0f;
    public static final float x = 18.0f;
    public static final float y = 14.0f;
    public static final float z = 32.0f;
    public static final float A = 52.0f;
    public static final float B = 18.0f;
    public static final float C = 6.0f;
    public static final float D = 10.0f;
    public static final float E = 8.0f;
    public static final float F = 46.0f;
    public static final float G = 18.0f;
    public static final float H = 480.0f;
    public static final float I = 22.0f;
    public static final float J = 28.0f;
    public static final float K = 115.0f;
    public static final float L = 4.0f;
    public static final float M = 48.0f;
    public static final long N = x92.c(4283124555L);

    public static final void a(Set set, si1 si1Var, bg1 bg1Var, zf1 zf1Var, yf yfVar, ih1 ih1Var, int i2) {
        int i3;
        ih1Var.e0(859580691);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? ih1Var.f(set) : ih1Var.h(set) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ih1Var.f(si1Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= ih1Var.h(bg1Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= ih1Var.h(zf1Var) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= (32768 & i2) == 0 ? ih1Var.f(yfVar) : ih1Var.h(yfVar) ? 16384 : 8192;
        }
        byte b2 = 1;
        if (ih1Var.U(i3 & 1, (i3 & 9363) != 9362)) {
            c81 c81Var = th4.c;
            boolean z2 = (i3 & 7168) == 2048;
            Object P = ih1Var.P();
            g70 g70Var = yb0.a;
            if (z2 || P == g70Var) {
                P = new om(zf1Var, b2);
                ih1Var.m0(P);
            }
            t45 t45Var = t45.a;
            g53 a2 = tq4.a(c81Var, t45Var, (PointerInputEventHandler) P);
            i33 c2 = wz.c(g70.w, false);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l2 = ih1Var.l();
            g53 U = w70.U(ih1Var, a2);
            sb0.d.getClass();
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(gl2.g0);
            } else {
                ih1Var.p0();
            }
            lo4.d(c53.t, ih1Var, c2);
            lo4.d(c53.s, ih1Var, l2);
            lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
            lo4.c(ih1Var);
            lo4.d(c53.r, ih1Var, U);
            b33.d(yfVar, null, ih1Var, (i3 >> 12) & 14);
            Object P2 = ih1Var.P();
            if (P2 == g70Var) {
                P2 = fj.d;
                ih1Var.m0(P2);
            }
            rm1.d(si1Var, tq4.a(d53.a, t45Var, (PointerInputEventHandler) P2), ho4.d(2131755350, ih1Var), null, zf1Var, false, null, yfVar, null, d7.I(-1126203836, new my2(set, bg1Var, (byte) 4), ih1Var), ih1Var, ((i3 >> 3) & 14) | 805306368 | (57344 & (i3 << 3)) | ((i3 << 9) & 29360128), 360);
            ih1Var.q(true);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new ya0((Object) set, (Object) si1Var, (Object) bg1Var, (Object) zf1Var, (Object) yfVar, i2, (byte) 1);
        }
    }

    public static final void b(final re0 re0Var, final d52 d52Var, final String str, final boolean z2, final long j2, final float f2, final si1 si1Var, final bg1 bg1Var, final bg1 bg1Var2, final float f3, ih1 ih1Var, final int i2) {
        ih1Var.e0(1658907031);
        int i3 = (ih1Var.f(d52Var) ? 32 : 16) | i2 | (ih1Var.f(str) ? 256 : 128);
        if ((i2 & 3072) == 0) {
            i3 |= ih1Var.g(z2) ? 2048 : 1024;
        }
        int i4 = i3 | (ih1Var.e(j2) ? 16384 : 8192) | (ih1Var.c(f2) ? 131072 : 65536) | (ih1Var.f(si1Var) ? 1048576 : 524288) | (ih1Var.h(bg1Var) ? 8388608 : 4194304) | (ih1Var.h(bg1Var2) ? 67108864 : 33554432);
        if ((805306368 & i2) == 0) {
            i4 |= ih1Var.c(f3) ? 536870912 : 268435456;
        }
        if (ih1Var.U(i4 & 1, (306783379 & i4) != 306783378)) {
            fo1 t2 = t(ih1Var);
            vu1 vu1Var = (vu1) ih1Var.j(qc0.l);
            Object P = ih1Var.P();
            g70 g70Var = yb0.a;
            if (P == g70Var) {
                P = ru3.e(ih1Var);
            }
            u73 u73Var = (u73) P;
            dn1 T = or4.T(u73Var, ih1Var);
            d53 d53Var = d53.a;
            g53 A2 = or4.A(d7.g(th4.k(d53Var, f2), q44.a), T);
            c w2 = w(re0Var, vu1Var, bg1Var2);
            boolean z3 = (29360128 & i4) == 8388608;
            Object P2 = ih1Var.P();
            if (z3 || P2 == g70Var) {
                P2 = new jf0(bg1Var, re0Var, (byte) 0);
                ih1Var.m0(P2);
            }
            g53 s2 = s(u(A2, u73Var, false, w2, (zf1) P2, 4), z2, j2, t2, si1Var, e44.c, T);
            boolean z4 = (i4 & 896) == 256;
            Object P3 = ih1Var.P();
            if (z4 || P3 == g70Var) {
                P3 = new ti(str, (byte) 11);
                ih1Var.m0(P3);
            }
            g53 b2 = va4.b(s2, false, (bg1) P3);
            i33 c2 = wz.c(g70.t, false);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l2 = ih1Var.l();
            g53 U = w70.U(ih1Var, b2);
            sb0.d.getClass();
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(gl2.g0);
            } else {
                ih1Var.p0();
            }
            lo4.d(c53.t, ih1Var, c2);
            lo4.d(c53.s, ih1Var, l2);
            lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
            lo4.c(ih1Var);
            lo4.d(c53.r, ih1Var, U);
            r32.a(d52Var, null, cr4.b(th4.k(d53Var, f2 * f3), Boolean.valueOf(z2)), b80.d, ih1Var, ((i4 >> 3) & 14) | 3120, 0);
            ih1Var.q(true);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new pg1() { // from class: kf0
                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    cg0.b(re0.this, d52Var, str, z2, j2, f2, si1Var, bg1Var, bg1Var2, f3, (ih1) obj, e44.Z(i2 | 1));
                    return t45.a;
                }
            };
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x008c, code lost:
    
        if ((r26 & 32) != 0) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void c(final defpackage.tg0 r18, final defpackage.da1 r19, final defpackage.si1 r20, final defpackage.bg1 r21, final defpackage.bg1 r22, float r23, defpackage.ih1 r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cg0.c(tg0, da1, si1, bg1, bg1, float, ih1, int, int):void");
    }

    public static final void d(si1 si1Var, bg1 bg1Var, bg1 bg1Var2, float f2, re0 re0Var, d52 d52Var, int i2, boolean z2, long j2, float f3, ih1 ih1Var, int i3) {
        b(re0Var, d52Var, ho4.d(i2, ih1Var), z2, j2, f3, si1Var, bg1Var, bg1Var2, ey0.a(f3, f2) < 0 ? 0.5f : 0.4f, ih1Var, i3 & 523390);
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void e(final defpackage.kg0 r22, final defpackage.si1 r23, defpackage.g53 r24, final defpackage.te0 r25, defpackage.eg0 r26, defpackage.lg0 r27, boolean r28, defpackage.zf1 r29, defpackage.ih1 r30, final int r31, final int r32) {
        /*
            Method dump skipped, instructions count: 683
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cg0.e(kg0, si1, g53, te0, eg0, lg0, boolean, zf1, ih1, int, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void f(kg0 kg0Var, da1 da1Var, si1 si1Var, te0 te0Var, boolean z2, zf1 zf1Var, ih1 ih1Var, int i2) {
        sf2 sf2Var;
        ih1 ih1Var2 = ih1Var;
        eb0 eb0Var = c53.r;
        eb0 eb0Var2 = c53.u;
        eb0 eb0Var3 = c53.s;
        eb0 eb0Var4 = c53.t;
        gy gyVar = g70.y;
        ih1Var2.e0(1367083663);
        int i3 = i2 | (ih1Var2.f(kg0Var) ? 4 : 2) | (ih1Var2.f(da1Var) ? 32 : 16) | (ih1Var2.f(si1Var) ? 256 : 128) | (ih1Var2.f(te0Var) ? 2048 : 1024) | (ih1Var2.g(z2) ? 16384 : 8192) | (ih1Var2.h(zf1Var) ? 131072 : 65536);
        if (ih1Var2.U(i3 & 1, (74899 & i3) != 74898)) {
            float f2 = da1Var.p;
            np npVar = new np(f2, true, new kp((byte) 0));
            fy fyVar = g70.B;
            y80 a2 = w80.a(npVar, fyVar, ih1Var2, 0);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l2 = ih1Var2.l();
            d53 d53Var = d53.a;
            g53 U = w70.U(ih1Var2, d53Var);
            sb0.d.getClass();
            ih1Var2.g0();
            boolean z3 = ih1Var2.S;
            sf2 sf2Var2 = gl2.g0;
            if (z3) {
                ih1Var2.k(sf2Var2);
            } else {
                ih1Var2.p0();
            }
            lo4.d(eb0Var4, ih1Var2, a2);
            lo4.d(eb0Var3, ih1Var2, l2);
            ru3.u(hashCode, ih1Var2, eb0Var2, ih1Var2);
            lo4.d(eb0Var, ih1Var2, U);
            u44 a3 = t44.a(new np(f2, true, new kp((byte) 0)), gyVar, ih1Var2, 0);
            int hashCode2 = Long.hashCode(ih1Var2.T);
            to3 l3 = ih1Var2.l();
            g53 U2 = w70.U(ih1Var2, d53Var);
            ih1Var2.g0();
            if (ih1Var2.S) {
                ih1Var2.k(sf2Var2);
            } else {
                ih1Var2.p0();
            }
            lo4.d(eb0Var4, ih1Var2, a3);
            lo4.d(eb0Var3, ih1Var2, l3);
            ru3.u(hashCode2, ih1Var2, eb0Var2, ih1Var2);
            lo4.d(eb0Var, ih1Var2, U2);
            tg0 tg0Var = kg0Var.a;
            int i4 = i3 & 1008;
            float f3 = f2;
            c(tg0Var, da1Var, si1Var, te0Var.a, te0Var.b, 0.0f, ih1Var2, i4, 32);
            l(kg0Var.b, da1Var, si1Var, te0Var, 0.0f, ih1Var, i3 & 8176, 16);
            ih1Var.q(true);
            u44 a4 = t44.a(new np(f3, true, new kp((byte) 0)), gyVar, ih1Var, 0);
            int hashCode3 = Long.hashCode(ih1Var.T);
            to3 l4 = ih1Var.l();
            g53 U3 = w70.U(ih1Var, d53Var);
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(sf2Var2);
            } else {
                ih1Var.p0();
            }
            lo4.d(eb0Var4, ih1Var, a4);
            lo4.d(eb0Var3, ih1Var, l4);
            ru3.u(hashCode3, ih1Var, eb0Var2, ih1Var);
            lo4.d(eb0Var, ih1Var, U3);
            y80 a5 = w80.a(new np(f3, true, new kp((byte) 0)), fyVar, ih1Var, 0);
            int hashCode4 = Long.hashCode(ih1Var.T);
            to3 l5 = ih1Var.l();
            g53 U4 = w70.U(ih1Var, d53Var);
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(sf2Var2);
            } else {
                ih1Var.p0();
            }
            lo4.d(eb0Var4, ih1Var, a5);
            lo4.d(eb0Var3, ih1Var, l5);
            ru3.u(hashCode4, ih1Var, eb0Var2, ih1Var);
            lo4.d(eb0Var, ih1Var, U4);
            u44 a6 = t44.a(new np(f3, true, new kp((byte) 0)), gyVar, ih1Var, 0);
            int hashCode5 = Long.hashCode(ih1Var.T);
            to3 l6 = ih1Var.l();
            g53 U5 = w70.U(ih1Var, d53Var);
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(sf2Var2);
            } else {
                ih1Var.p0();
            }
            lo4.d(eb0Var4, ih1Var, a6);
            lo4.d(eb0Var3, ih1Var, l6);
            ru3.u(hashCode5, ih1Var, eb0Var2, ih1Var);
            lo4.d(eb0Var, ih1Var, U5);
            d52 d52Var = (d52) uf2.l0.getValue();
            String d2 = ho4.d(2131755377, ih1Var);
            boolean z4 = tg0Var.h;
            float f4 = da1Var.o;
            bg1 bg1Var = te0Var.a;
            bg1 bg1Var2 = te0Var.b;
            long j2 = ro.e;
            int i5 = i3 << 9;
            int i6 = i5 & 458752;
            q(re0.w, d52Var, d2, z4, f4, si1Var, bg1Var, j2, false, null, bg1Var2, ih1Var, i6 | 6, 768);
            q(re0.x, tg0Var.g ? (d52) uf2.k0.getValue() : uf2.b(), ho4.d(2131755379, ih1Var), tg0Var.g, da1Var.o, si1Var, te0Var.a, j2, false, dr4.p, te0Var.b, ih1Var, i6 | 805306374, 256);
            ih1Var.q(true);
            g(tg0Var.e, da1Var, si1Var, te0Var.a, te0Var.b, ih1Var, i4);
            ih1Var.q(true);
            int i7 = (i5 & 57344) | 12582912 | i6;
            sf2 sf2Var3 = sf2Var2;
            gy gyVar2 = gyVar;
            eb0 eb0Var5 = eb0Var;
            eb0 eb0Var6 = eb0Var2;
            byte b2 = 0;
            eb0 eb0Var7 = eb0Var3;
            eb0 eb0Var8 = eb0Var4;
            te0 te0Var2 = te0Var;
            j(tg0Var.a, uf2.p(), ro.m, ho4.d(2131755357, ih1Var), da1Var, si1Var, te0Var.c, kp0.V(d53Var, "controlsBrightness"), ih1Var, i7);
            j(tg0Var.c, uf2.o(), ro.a, ho4.d(2131755382, ih1Var), da1Var, si1Var, te0Var2.d, kp0.V(d53Var, "controlsVolume"), ih1Var, i7);
            ih1Var2 = ih1Var;
            ih1Var2.q(true);
            Boolean bool = tg0Var.d;
            ws2 x2 = w70.x();
            if (bool != null) {
                x2.add(re0.z);
            }
            x2.addAll(a);
            kg0 kg0Var2 = kg0Var;
            if (kg0Var2.e) {
                x2.add(re0.G);
            }
            ws2 q2 = w70.q(x2);
            ArrayList arrayList = new ArrayList();
            ListIterator listIterator = q2.listIterator(0);
            while (true) {
                vs2 vs2Var = (vs2) listIterator;
                if (!vs2Var.hasNext()) {
                    break;
                }
                Object next = vs2Var.next();
                if (!kg0Var2.d.contains((re0) next)) {
                    arrayList.add(next);
                }
            }
            ih1Var2.d0(-1260082515);
            ArrayList o0 = v70.o0(arrayList, 4);
            int size = o0.size();
            int i8 = 0;
            while (i8 < size) {
                int i9 = i8 + 1;
                List<re0> list = (List) o0.get(i8);
                gy gyVar3 = gyVar2;
                u44 a7 = t44.a(new np(f3, true, new kp(b2)), gyVar3, ih1Var2, b2);
                ArrayList arrayList2 = o0;
                int hashCode6 = Long.hashCode(ih1Var2.T);
                to3 l7 = ih1Var2.l();
                g53 U6 = w70.U(ih1Var2, d53Var);
                sb0.d.getClass();
                ih1Var2.g0();
                if (ih1Var2.S) {
                    sf2Var = sf2Var3;
                    ih1Var2.k(sf2Var);
                } else {
                    sf2Var = sf2Var3;
                    ih1Var2.p0();
                }
                eb0 eb0Var9 = eb0Var8;
                lo4.d(eb0Var9, ih1Var2, a7);
                eb0 eb0Var10 = eb0Var7;
                lo4.d(eb0Var10, ih1Var2, l7);
                eb0 eb0Var11 = eb0Var6;
                ru3.u(hashCode6, ih1Var2, eb0Var11, ih1Var2);
                eb0 eb0Var12 = eb0Var5;
                lo4.d(eb0Var12, ih1Var2, U6);
                ih1Var2.d0(-140222625);
                for (re0 re0Var : list) {
                    n(re0Var, z2, te0Var2.l, d7.I(1943065355, new vf0((Object) re0Var, (Object) bool, (Object) da1Var, (Object) te0Var2, (Object) si1Var, (Object) kg0Var2, (byte) 0), ih1Var2), ih1Var2, ((i3 >> 9) & 112) | 3072);
                    kg0Var2 = kg0Var;
                    bool = bool;
                    eb0Var10 = eb0Var10;
                    eb0Var12 = eb0Var12;
                    f3 = f3;
                    gyVar3 = gyVar3;
                    eb0Var11 = eb0Var11;
                    te0Var2 = te0Var;
                }
                gyVar2 = gyVar3;
                eb0 eb0Var13 = eb0Var11;
                ih1Var2.q(false);
                ih1Var2.q(true);
                kg0Var2 = kg0Var;
                sf2Var3 = sf2Var;
                i8 = i9;
                eb0Var5 = eb0Var12;
                o0 = arrayList2;
                eb0Var6 = eb0Var13;
                eb0Var7 = eb0Var10;
                eb0Var8 = eb0Var9;
                te0Var2 = te0Var;
                b2 = 0;
            }
            ih1Var2.q(b2);
            if (z2) {
                ih1Var2.d0(-405322017);
                hj1.a(zf1Var, si1Var, kp0.V(th4.m(d53Var, da1Var.f(4)), "addControl"), false, null, null, null, uw5.b, ih1Var2, ((i3 >> 15) & 14) | 12582912 | ((i3 >> 3) & 112), 120);
                ih1Var2.q(false);
            } else {
                ih1Var2.d0(-405016419);
                ih1Var2.q(false);
            }
            ih1Var2.q(true);
        } else {
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new vi(kg0Var, da1Var, si1Var, te0Var, z2, zf1Var, i2);
        }
    }

    public static final void g(boolean z2, da1 da1Var, si1 si1Var, bg1 bg1Var, bg1 bg1Var2, ih1 ih1Var, int i2) {
        float f2 = da1Var.o;
        ih1Var.e0(-514845236);
        int i3 = i2 | (ih1Var.g(z2) ? 4 : 2) | (ih1Var.f(da1Var) ? 32 : 16) | (ih1Var.f(si1Var) ? 256 : 128) | (ih1Var.h(bg1Var) ? 2048 : 1024) | (ih1Var.h(bg1Var2) ? 16384 : 8192);
        if (ih1Var.U(i3 & 1, (i3 & 9363) != 9362)) {
            float f3 = f2 / c;
            vu1 vu1Var = (vu1) ih1Var.j(qc0.l);
            String d2 = ho4.d(z2 ? 2131755361 : 2131755364, ih1Var);
            Object P = ih1Var.P();
            Object obj = yb0.a;
            if (P == obj) {
                P = ru3.e(ih1Var);
            }
            u73 u73Var = (u73) P;
            dn1 T = or4.T(u73Var, ih1Var);
            g53 A2 = or4.A(th4.l(d53.a, da1Var.f(2), f2), T);
            c w2 = w(re0.y, vu1Var, bg1Var2);
            boolean h2 = ih1Var.h(vu1Var) | ((i3 & 7168) == 2048);
            Object P2 = ih1Var.P();
            if (h2 || P2 == obj) {
                P2 = new ye0(vu1Var, bg1Var, (byte) 0);
                ih1Var.m0(P2);
            }
            g53 v2 = v(A2, u73Var, z2, w2, (bg1) P2);
            boolean f4 = ih1Var.f(d2);
            Object P3 = ih1Var.P();
            if (f4 || P3 == obj) {
                P3 = new ti(d2, (byte) 9);
                ih1Var.m0(P3);
            }
            k(si1Var, un1.a, va4.b(v2, false, (bg1) P3), T, d7.I(-1705512544, new ze0(z2, f3, si1Var, d2, (byte) 0), ih1Var), ih1Var, ((i3 >> 6) & 14) | 24624, 0);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new af0(z2, da1Var, si1Var, bg1Var, bg1Var2, i2);
        }
    }

    public static final void h(zf1 zf1Var, zf1 zf1Var2, g53 g53Var, ih1 ih1Var, int i2) {
        ih1Var.e0(-1959303896);
        int i3 = i2 | (ih1Var.h(zf1Var) ? 4 : 2) | (ih1Var.h(zf1Var2) ? 32 : 16) | (ih1Var.f(g53Var) ? 256 : 128);
        if (ih1Var.U(i3 & 1, (i3 & 147) != 146)) {
            u44 a2 = t44.a(x92.f, g70.z, ih1Var, 54);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l2 = ih1Var.l();
            g53 U = w70.U(ih1Var, g53Var);
            sb0.d.getClass();
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(gl2.g0);
            } else {
                ih1Var.p0();
            }
            lo4.d(c53.t, ih1Var, a2);
            lo4.d(c53.s, ih1Var, l2);
            lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
            lo4.c(ih1Var);
            lo4.d(c53.r, ih1Var, U);
            i(uf2.l(), ho4.d(2131755362, ih1Var), i, zf1Var, ih1Var, ((i3 << 9) & 7168) | 384);
            i((d52) uf2.s0.getValue(), ho4.d(2131755373, ih1Var), j, zf1Var2, ih1Var, ((i3 << 6) & 7168) | 384);
            ih1Var.q(true);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new kl((byte) 8, i2, zf1Var, zf1Var2, g53Var);
        }
    }

    public static final void i(d52 d52Var, String str, float f2, zf1 zf1Var, ih1 ih1Var, int i2) {
        d52 d52Var2;
        int i3;
        ih1Var.e0(1197927786);
        if ((i2 & 6) == 0) {
            d52Var2 = d52Var;
            i3 = (ih1Var.f(d52Var2) ? 4 : 2) | i2;
        } else {
            d52Var2 = d52Var;
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ih1Var.f(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= ih1Var.c(f2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= ih1Var.h(zf1Var) ? 2048 : 1024;
        }
        if (ih1Var.U(i3 & 1, (i3 & 1171) != 1170)) {
            Object P = ih1Var.P();
            g70 g70Var = yb0.a;
            if (P == g70Var) {
                P = ru3.e(ih1Var);
            }
            u73 u73Var = (u73) P;
            float f3 = g;
            d53 d53Var = d53.a;
            g53 u2 = u(d7.g(th4.k(d53Var, f3), q44.a), u73Var, false, null, zf1Var, 12);
            boolean z2 = (i3 & 112) == 32;
            Object P2 = ih1Var.P();
            if (z2 || P2 == g70Var) {
                P2 = new ti(str, (byte) 8);
                ih1Var.m0(P2);
            }
            g53 b2 = va4.b(u2, false, (bg1) P2);
            i33 c2 = wz.c(g70.t, false);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l2 = ih1Var.l();
            g53 U = w70.U(ih1Var, b2);
            sb0.d.getClass();
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(gl2.g0);
            } else {
                ih1Var.p0();
            }
            lo4.d(c53.t, ih1Var, c2);
            lo4.d(c53.s, ih1Var, l2);
            lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
            lo4.c(ih1Var);
            lo4.d(c53.r, ih1Var, U);
            int i4 = (i3 & 14) | 3120;
            r32.a(d52Var2, null, th4.k(d53Var, f2), b80.d, ih1Var, i4, 0);
            ih1Var.q(true);
        } else {
            ih1Var.X();
        }
        ey3 u3 = ih1Var.u();
        if (u3 != null) {
            u3.d = new xe0((Object) d52Var, (Object) str, f2, (Object) zf1Var, i2, (byte) 0);
        }
    }

    public static final void j(final float f2, d52 d52Var, final long j2, String str, da1 da1Var, si1 si1Var, bg1 bg1Var, g53 g53Var, ih1 ih1Var, int i2) {
        int i3;
        Object obj;
        boolean z2;
        Object obj2;
        ih1Var.e0(-1167394739);
        if ((i2 & 6) == 0) {
            i3 = (ih1Var.c(f2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ih1Var.f(d52Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= ih1Var.e(j2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= ih1Var.f(str) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= ih1Var.f(da1Var) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= ih1Var.f(si1Var) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i3 |= ih1Var.h(bg1Var) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i3 |= ih1Var.f(g53Var) ? 8388608 : 4194304;
        }
        if (ih1Var.U(i3 & 1, (4793491 & i3) != 4793490)) {
            float f3 = da1Var.f(2);
            Object P = ih1Var.P();
            Object obj3 = yb0.a;
            Object obj4 = P;
            if (P == obj3) {
                Object pm3Var = new pm3(f2);
                ih1Var.m0(pm3Var);
                obj4 = pm3Var;
            }
            pm3 pm3Var2 = (pm3) obj4;
            rj3 b2 = tj3.b(0, 1, ih1Var);
            w83 F2 = ux5.F(bg1Var, ih1Var);
            int i4 = i3 & 14;
            w83 F3 = ux5.F(Float.valueOf(f2), ih1Var);
            final o65 d2 = im4.d(d52Var, ih1Var);
            vu1 vu1Var = (vu1) ih1Var.j(qc0.l);
            float f4 = da1Var.o;
            final float f5 = f4 * 0.37f;
            final float f6 = (f4 / c) * G;
            g53 l2 = th4.l(g53Var, f4, f3);
            boolean f7 = ih1Var.f(F3) | ih1Var.f(b2) | ih1Var.h(vu1Var) | ih1Var.f(F2);
            Object P2 = ih1Var.P();
            if (f7 || P2 == obj3) {
                P2 = new bg0(b2, F3, pm3Var2, vu1Var, F2);
                obj = F2;
                ih1Var.m0(P2);
            } else {
                obj = F2;
            }
            g53 a2 = tq4.a(l2, t45.a, (PointerInputEventHandler) P2);
            boolean f8 = ((i3 & 7168) == 2048) | (i4 == 4) | ih1Var.f(obj);
            Object P3 = ih1Var.P();
            if (f8 || P3 == obj3) {
                z2 = true;
                Object r7Var = new r7((Object) str, f2, obj, (byte) (true ? 1 : 0));
                ih1Var.m0(r7Var);
                obj2 = r7Var;
            } else {
                z2 = true;
                obj2 = P3;
            }
            k(si1Var, un1.a, tj3.a(va4.b(a2, false, (bg1) obj2), b2, z2, H), null, d7.I(-1047163359, new qg1() { // from class: ef0
                @Override // defpackage.qg1
                public final Object e(Object obj5, Object obj6, Object obj7) {
                    ih1 ih1Var2 = (ih1) obj6;
                    int intValue = ((Integer) obj7).intValue();
                    ((a00) obj5).getClass();
                    if (ih1Var2.U(intValue & 1, (intValue & 17) != 16)) {
                        c81 c81Var = th4.c;
                        final float f9 = f2;
                        boolean c2 = ih1Var2.c(f9);
                        final float f10 = f5;
                        boolean c3 = c2 | ih1Var2.c(f10);
                        final float f11 = f6;
                        boolean c4 = c3 | ih1Var2.c(f11);
                        final o65 o65Var = d2;
                        boolean h2 = c4 | ih1Var2.h(o65Var);
                        final long j3 = j2;
                        boolean e2 = ih1Var2.e(j3) | h2;
                        Object P4 = ih1Var2.P();
                        if (e2 || P4 == yb0.a) {
                            bg1 bg1Var2 = new bg1() { // from class: mf0
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r1v0, types: [am3, o65] */
                                /* JADX WARN: Type inference failed for: r1v1 */
                                /* JADX WARN: Type inference failed for: r1v2, types: [h01] */
                                @Override // defpackage.bg1
                                public final Object k(Object obj8) {
                                    ?? r1 = o65Var;
                                    long j4 = j3;
                                    h01 h01Var = (h01) obj8;
                                    h01Var.getClass();
                                    float x2 = (1.0f - b33.x(f9, 0.0f, 1.0f)) * Float.intBitsToFloat((int) (h01Var.d() & 4294967295L));
                                    long j5 = b80.d;
                                    float intBitsToFloat = Float.intBitsToFloat((int) (h01Var.d() >> 32));
                                    float intBitsToFloat2 = Float.intBitsToFloat((int) (h01Var.d() & 4294967295L)) - x2;
                                    h01.Q(h01Var, j5, (Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(x2) & 4294967295L), (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32), 0.0f, null, 0, 120);
                                    float D2 = h01Var.D(f10);
                                    float intBitsToFloat3 = (Float.intBitsToFloat((int) (h01Var.d() & 4294967295L)) - h01Var.D(f11)) - D2;
                                    float intBitsToFloat4 = (Float.intBitsToFloat((int) (h01Var.d() >> 32)) - D2) / 2.0f;
                                    ((m04) h01Var.L().o).s(intBitsToFloat4, intBitsToFloat3);
                                    float f12 = x2 - intBitsToFloat3;
                                    try {
                                        float intBitsToFloat5 = Float.intBitsToFloat((int) (h01Var.d() >> 32));
                                        sk L2 = h01Var.L();
                                        long t2 = L2.t();
                                        L2.i().o();
                                        try {
                                            try {
                                                ((m04) L2.o).e(0.0f, 0.0f, intBitsToFloat5, f12, 1);
                                                r1.c(h01Var, (Float.floatToRawIntBits(D2) << 32) | (Float.floatToRawIntBits(D2) & 4294967295L), 1.0f, new jy(5, j5));
                                                L2.i().l();
                                                L2.D(t2);
                                                float intBitsToFloat6 = Float.intBitsToFloat((int) (h01Var.d() >> 32));
                                                float intBitsToFloat7 = Float.intBitsToFloat((int) (h01Var.d() & 4294967295L));
                                                L2 = h01Var.L();
                                                t2 = L2.t();
                                                L2.i().o();
                                                try {
                                                    ((m04) L2.o).e(0.0f, f12, intBitsToFloat6, intBitsToFloat7, 1);
                                                    try {
                                                        r1.c(h01Var, (Float.floatToRawIntBits(D2) & 4294967295L) | (Float.floatToRawIntBits(D2) << 32), 1.0f, new jy(5, j4));
                                                        ((m04) h01Var.L().o).s(-intBitsToFloat4, -intBitsToFloat3);
                                                        return t45.a;
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        throw th;
                                                    }
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                ((m04) r1.L().o).s(-intBitsToFloat4, -intBitsToFloat3);
                                                throw th;
                                            }
                                        } finally {
                                            L2.i().l();
                                            L2.D(t2);
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        r1 = h01Var;
                                    }
                                }
                            };
                            ih1Var2.m0(bg1Var2);
                            P4 = bg1Var2;
                        }
                        wz.a(d7.p(c81Var, (bg1) P4), ih1Var2, 0);
                    } else {
                        ih1Var2.X();
                    }
                    return t45.a;
                }
            }, ih1Var), ih1Var, ((i3 >> 15) & 14) | 24624, 8);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new ff0(f2, d52Var, j2, str, da1Var, si1Var, bg1Var, g53Var, i2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void k(defpackage.si1 r39, defpackage.xn1 r40, defpackage.g53 r41, defpackage.dn1 r42, defpackage.ab0 r43, defpackage.ih1 r44, int r45, int r46) {
        /*
            Method dump skipped, instructions count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cg0.k(si1, xn1, g53, dn1, ab0, ih1, int, int):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x007d, code lost:
    
        if ((r23 & 16) != 0) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void l(final defpackage.zb3 r16, final defpackage.da1 r17, final defpackage.si1 r18, final defpackage.te0 r19, float r20, defpackage.ih1 r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cg0.l(zb3, da1, si1, te0, float, ih1, int, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void m(sg0 sg0Var, bg1 bg1Var, g53 g53Var, ih1 ih1Var, int i2) {
        d52 d52Var;
        int i3;
        eb0 eb0Var = c53.r;
        eb0 eb0Var2 = c53.u;
        eb0 eb0Var3 = c53.s;
        eb0 eb0Var4 = c53.t;
        ih1Var.e0(-236541320);
        int i4 = 2;
        int i5 = i2 | (ih1Var.d(sg0Var.ordinal()) ? 4 : 2) | (ih1Var.h(bg1Var) ? 32 : 16) | (ih1Var.f(g53Var) ? 256 : 128);
        int i6 = 1;
        if (ih1Var.U(i5 & 1, (i5 & 147) != 146)) {
            y80 a2 = w80.a(new np(r, true, new kp((byte) 0)), g70.B, ih1Var, 6);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l2 = ih1Var.l();
            g53 U = w70.U(ih1Var, g53Var);
            sb0.d.getClass();
            ih1Var.g0();
            boolean z2 = ih1Var.S;
            zf1 zf1Var = gl2.g0;
            if (z2) {
                ih1Var.k(zf1Var);
            } else {
                ih1Var.p0();
            }
            lo4.d(eb0Var4, ih1Var, a2);
            lo4.d(eb0Var3, ih1Var, l2);
            ru3.u(hashCode, ih1Var, eb0Var2, ih1Var);
            lo4.d(eb0Var, ih1Var, U);
            ih1Var.d0(1261840473);
            x41 x41Var = sg0.q;
            x41Var.getClass();
            i0 i0Var = new i0(x41Var);
            while (i0Var.hasNext()) {
                sg0 sg0Var2 = (sg0) i0Var.next();
                int ordinal = sg0Var2.ordinal();
                if (ordinal == 0) {
                    d52Var = (d52) uf2.A0.getValue();
                } else if (ordinal == i6) {
                    d52Var = (d52) uf2.O.getValue();
                } else {
                    if (ordinal != i4) {
                        g24.c();
                        return;
                    }
                    d52Var = (d52) uf2.B0.getValue();
                }
                int ordinal2 = sg0Var2.ordinal();
                if (ordinal2 == 0) {
                    i3 = 2131755371;
                } else if (ordinal2 == i6) {
                    i3 = 2131755372;
                } else {
                    if (ordinal2 != i4) {
                        g24.c();
                        return;
                    }
                    i3 = 2131755370;
                }
                String d2 = ho4.d(i3, ih1Var);
                Object P = ih1Var.P();
                Object obj = yb0.a;
                if (P == obj) {
                    P = ru3.e(ih1Var);
                }
                u73 u73Var = (u73) P;
                float f2 = q;
                d53 d53Var = d53.a;
                int i7 = i5;
                g53 g2 = d7.g(th4.k(d53Var, f2), q44.a);
                boolean z3 = sg0Var2 == sg0Var;
                i0 i0Var2 = i0Var;
                t34 t34Var = new t34(4);
                d52 d52Var2 = d52Var;
                boolean d3 = ((i7 & 112) == 32) | ih1Var.d(sg0Var2.ordinal());
                Object P2 = ih1Var.P();
                if (d3 || P2 == obj) {
                    P2 = new v5(bg1Var, sg0Var2, (byte) 10);
                    ih1Var.m0(P2);
                }
                g53 f3 = g2.f(new z94(z3, u73Var, false, t34Var, (zf1) P2));
                boolean f4 = ih1Var.f(d2);
                Object P3 = ih1Var.P();
                if (f4 || P3 == obj) {
                    P3 = new ti(d2, (byte) 12);
                    ih1Var.m0(P3);
                }
                g53 V = kp0.V(va4.b(f3, false, (bg1) P3), "controlPage_" + sg0Var2.name());
                i33 c2 = wz.c(g70.t, false);
                int hashCode2 = Long.hashCode(ih1Var.T);
                to3 l3 = ih1Var.l();
                g53 U2 = w70.U(ih1Var, V);
                sb0.d.getClass();
                ih1Var.g0();
                if (ih1Var.S) {
                    ih1Var.k(zf1Var);
                } else {
                    ih1Var.p0();
                }
                lo4.d(eb0Var4, ih1Var, c2);
                lo4.d(eb0Var3, ih1Var, l3);
                ru3.u(hashCode2, ih1Var, eb0Var2, ih1Var);
                lo4.d(eb0Var, ih1Var, U2);
                r32.a(d52Var2, null, th4.k(d53Var, s), b80.b(sg0Var2 == sg0Var ? 1.0f : 0.4f, b80.d), ih1Var, 432, 0);
                ih1Var.q(true);
                zf1Var = zf1Var;
                i6 = 1;
                i5 = i7;
                i0Var = i0Var2;
                i4 = 2;
            }
            ih1Var.q(false);
            ih1Var.q(i6);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new kl(sg0Var, bg1Var, g53Var, false, i2, (byte) 7);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v5 */
    public static final void n(re0 re0Var, boolean z2, pg1 pg1Var, ab0 ab0Var, ih1 ih1Var, int i2) {
        int i3;
        g53 g53Var;
        ?? r15;
        ih1Var.e0(-1925113207);
        if ((i2 & 6) == 0) {
            i3 = (ih1Var.d(re0Var.ordinal()) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ih1Var.g(z2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= ih1Var.h(pg1Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= ih1Var.h(ab0Var) ? 2048 : 1024;
        }
        if (ih1Var.U(i3 & 1, (i3 & 1171) != 1170)) {
            String d2 = ho4.d(y(re0Var), ih1Var);
            String e2 = ho4.e(2131755527, new Object[]{d2}, ih1Var);
            d53 d53Var = d53.a;
            Object obj = yb0.a;
            if (z2) {
                ih1Var.d0(-348940277);
                boolean f2 = ((i3 & 896) == 256) | ih1Var.f(e2) | ((i3 & 14) == 4);
                Object P = ih1Var.P();
                if (f2 || P == obj) {
                    P = new rd((Object) e2, (Object) pg1Var, (Object) re0Var, (byte) 5);
                    ih1Var.m0(P);
                }
                g53Var = va4.b(d53Var, false, (bg1) P);
                ih1Var.q(false);
            } else {
                ih1Var.d0(-348673863);
                ih1Var.q(false);
                g53Var = d53Var;
            }
            i33 c2 = wz.c(g70.p, false);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l2 = ih1Var.l();
            g53 U = w70.U(ih1Var, g53Var);
            sb0.d.getClass();
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(gl2.g0);
            } else {
                ih1Var.p0();
            }
            lo4.d(c53.t, ih1Var, c2);
            lo4.d(c53.s, ih1Var, l2);
            lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
            lo4.c(ih1Var);
            lo4.d(c53.r, ih1Var, U);
            ab0Var.f(ih1Var, Integer.valueOf((i3 >> 9) & 14));
            if (z2) {
                ih1Var.d0(139338425);
                boolean z3 = ((i3 & 14) == 4) | ((i3 & 896) == 256);
                Object P2 = ih1Var.P();
                if (z3 || P2 == obj) {
                    r15 = 0;
                    P2 = new cf0(pg1Var, re0Var, (byte) 0);
                    ih1Var.m0(P2);
                } else {
                    r15 = 0;
                }
                tg5.d(d2, (zf1) P2, kp0.V(d53Var, "removeControl_" + re0Var.name()), ih1Var, r15);
                ih1Var.q(r15);
            } else {
                ih1Var.d0(139528703);
                ih1Var.q(false);
            }
            ih1Var.q(true);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new df0((Object) re0Var, (Object) pg1Var, (Object) ab0Var, z2, i2, (byte) 0);
        }
    }

    public static final void o(final re0 re0Var, final d52 d52Var, final String str, final float f2, final si1 si1Var, final bg1 bg1Var, final bg1 bg1Var2, ih1 ih1Var, final int i2) {
        ih1Var.e0(-1300316994);
        int i3 = i2 | (ih1Var.d(re0Var.ordinal()) ? 4 : 2) | (ih1Var.f(d52Var) ? 32 : 16) | (ih1Var.f(str) ? 256 : 128) | (ih1Var.c(f2) ? 2048 : 1024) | (ih1Var.f(si1Var) ? 16384 : 8192) | (ih1Var.h(bg1Var) ? 131072 : 65536) | (ih1Var.h(bg1Var2) ? 1048576 : 524288);
        if (ih1Var.U(i3 & 1, (599187 & i3) != 599186)) {
            vu1 vu1Var = (vu1) ih1Var.j(qc0.l);
            Object P = ih1Var.P();
            g70 g70Var = yb0.a;
            if (P == g70Var) {
                P = ru3.f(0, ih1Var);
            }
            qm3 qm3Var = (qm3) P;
            Object P2 = ih1Var.P();
            if (P2 == g70Var) {
                P2 = ru3.e(ih1Var);
            }
            u73 u73Var = (u73) P2;
            dn1 T = or4.T(u73Var, ih1Var);
            g53 A2 = or4.A(th4.k(d53.a, f2), T);
            c w2 = w(re0Var, vu1Var, bg1Var2);
            boolean z2 = ((i3 & 14) == 4) | ((458752 & i3) == 131072);
            Object P3 = ih1Var.P();
            if (z2 || P3 == g70Var) {
                P3 = new c((Object) bg1Var, (Object) re0Var, (Object) qm3Var, (byte) 10);
                ih1Var.m0(P3);
            }
            g53 u2 = u(A2, u73Var, false, w2, (zf1) P3, 4);
            boolean z3 = (i3 & 896) == 256;
            Object P4 = ih1Var.P();
            if (z3 || P4 == g70Var) {
                P4 = new ti(str, (byte) 7);
                ih1Var.m0(P4);
            }
            k(si1Var, un1.a, va4.b(u2, false, (bg1) P4), T, d7.I(-357144942, new vk5(d52Var, f2, qm3Var), ih1Var), ih1Var, ((i3 >> 12) & 14) | 24624, 0);
        } else {
            ih1Var.X();
        }
        ey3 u3 = ih1Var.u();
        if (u3 != null) {
            u3.d = new pg1(d52Var, str, f2, si1Var, bg1Var, bg1Var2, i2) { // from class: we0
                public final /* synthetic */ d52 p;
                public final /* synthetic */ String q;
                public final /* synthetic */ float r;
                public final /* synthetic */ si1 s;
                public final /* synthetic */ bg1 t;
                public final /* synthetic */ bg1 u;

                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int Z = e44.Z(1);
                    cg0.o(re0.this, this.p, this.q, this.r, this.s, this.t, this.u, (ih1) obj, Z);
                    return t45.a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    public static final void p(lg0 lg0Var, boolean z2, g53 g53Var, ih1 ih1Var, int i2) {
        ih1 ih1Var2;
        boolean z3;
        char c2;
        eb0 eb0Var;
        sf2 sf2Var;
        eb0 eb0Var2;
        eb0 eb0Var3;
        eb0 eb0Var4;
        d53 d53Var;
        float f2;
        ih1 ih1Var3;
        ?? r3;
        long j2;
        long j3;
        ih1 ih1Var4 = ih1Var;
        ih1Var4.e0(-1349081309);
        int i3 = i2 | (ih1Var4.f(lg0Var) ? 4 : 2) | (ih1Var4.g(z2) ? 32 : 16) | (ih1Var4.f(g53Var) ? 256 : 128);
        if (ih1Var4.U(i3 & 1, (i3 & 147) != 146)) {
            iw4 a2 = iw4.a(uo.i, 0L, ((tu0) ih1Var4.j(qc0.h)).z(w), null, null, 0L, null, 0L, null, 0, 16777149);
            g53 V = kp0.V(g53Var, "controlsStatus");
            gy gyVar = g70.z;
            u44 a3 = t44.a(x92.a, gyVar, ih1Var4, 48);
            int hashCode = Long.hashCode(ih1Var4.T);
            to3 l2 = ih1Var4.l();
            g53 U = w70.U(ih1Var4, V);
            sb0.d.getClass();
            ih1Var4.g0();
            boolean z4 = ih1Var4.S;
            sf2 sf2Var2 = gl2.g0;
            if (z4) {
                ih1Var4.k(sf2Var2);
            } else {
                ih1Var4.p0();
            }
            eb0 eb0Var5 = c53.t;
            lo4.d(eb0Var5, ih1Var4, a3);
            eb0 eb0Var6 = c53.s;
            lo4.d(eb0Var6, ih1Var4, l2);
            Integer valueOf = Integer.valueOf(hashCode);
            eb0 eb0Var7 = c53.u;
            lo4.d(eb0Var7, ih1Var4, valueOf);
            lo4.c(ih1Var4);
            eb0 eb0Var8 = c53.r;
            lo4.d(eb0Var8, ih1Var4, U);
            kp kpVar = new kp((byte) 0);
            float f3 = o;
            u44 a4 = t44.a(new np(f3, true, kpVar), gyVar, ih1Var4, 54);
            int hashCode2 = Long.hashCode(ih1Var4.T);
            to3 l3 = ih1Var4.l();
            d53 d53Var2 = d53.a;
            g53 U2 = w70.U(ih1Var4, d53Var2);
            ih1Var4.g0();
            if (ih1Var4.S) {
                ih1Var4.k(sf2Var2);
            } else {
                ih1Var4.p0();
            }
            lo4.d(eb0Var5, ih1Var4, a4);
            lo4.d(eb0Var6, ih1Var4, l3);
            ru3.u(hashCode2, ih1Var4, eb0Var7, ih1Var4);
            lo4.d(eb0Var8, ih1Var4, U2);
            Integer num = lg0Var.c;
            if (num == null) {
                ih1Var4.d0(-1730602029);
                z3 = false;
                ih1Var4.q(false);
                c2 = '0';
            } else {
                z3 = false;
                ih1Var4.d0(-1730602028);
                c2 = '0';
                eb2.g(num.intValue(), b80.d, ih1Var4, 48);
                ih1Var4.q(false);
            }
            String str = lg0Var.e;
            if (str == null) {
                ih1Var4.d0(-1730535658);
                ih1Var4.q(z3);
                eb0Var2 = eb0Var6;
                r3 = z3;
                d53Var = d53Var2;
                eb0Var4 = eb0Var8;
                eb0Var3 = eb0Var7;
                eb0Var = eb0Var5;
                sf2Var = sf2Var2;
                f2 = f3;
                ih1Var3 = ih1Var4;
            } else {
                ih1Var4.d0(-1730535657);
                eb0Var = eb0Var5;
                sf2Var = sf2Var2;
                eb0Var2 = eb0Var6;
                eb0Var3 = eb0Var7;
                eb0Var4 = eb0Var8;
                d53Var = d53Var2;
                f2 = f3;
                boolean z5 = z3;
                nv4.b(str, null, b80.d, 0L, 0L, null, 0L, 2, false, 1, 0, a2, ih1Var, 384, 24960, 110586);
                ih1 ih1Var5 = ih1Var;
                ih1Var5.q(z5);
                r3 = z5;
                ih1Var3 = ih1Var5;
            }
            Integer num2 = lg0Var.d;
            if (num2 == null) {
                ih1Var3.d0(-1730385804);
            } else {
                ih1Var3.d0(-1730385803);
                eb2.j(num2.intValue(), b80.d, ih1Var3, 48);
            }
            ih1Var3.q(r3);
            ih1Var3.q(true);
            ik4.a(ih1Var3, new wl2(1.0f, true));
            u44 a5 = t44.a(new np(f2, true, new kp(r3)), gyVar, ih1Var3, 54);
            int hashCode3 = Long.hashCode(ih1Var3.T);
            to3 l4 = ih1Var3.l();
            d53 d53Var3 = d53Var;
            g53 U3 = w70.U(ih1Var3, d53Var3);
            ih1Var3.g0();
            if (ih1Var3.S) {
                ih1Var3.k(sf2Var);
            } else {
                ih1Var3.p0();
            }
            lo4.d(eb0Var, ih1Var3, a5);
            lo4.d(eb0Var2, ih1Var3, l4);
            ru3.u(hashCode3, ih1Var3, eb0Var3, ih1Var3);
            lo4.d(eb0Var4, ih1Var3, U3);
            boolean z6 = lg0Var.f;
            float f4 = p;
            if (z6) {
                ih1Var3.d0(-253610963);
                r32.a((d52) uf2.y0.getValue(), null, th4.k(d53Var3, f4), b80.d, ih1Var3, 3504, 0);
                ih1Var3.q(r3);
            } else {
                ih1Var3.d0(-253394304);
                ih1Var3.q(r3);
            }
            if (z2) {
                ih1Var3.d0(-253336954);
                r32.a((d52) uf2.l0.getValue(), null, th4.k(d53Var3, f4), b80.d, ih1Var3, 3504, 0);
                ih1Var3.q(r3);
            } else {
                ih1Var3.d0(-253113568);
                ih1Var3.q(r3);
            }
            String e2 = ho4.e(2131755355, new Object[]{Integer.valueOf(lg0Var.a)}, ih1Var3);
            long j4 = b80.d;
            nv4.b(e2, null, j4, 0L, 0L, null, 0L, 0, false, 0, 0, a2, ih1Var, 384, 0, 131066);
            int i4 = lg0Var.a;
            if (lg0Var.b) {
                j3 = ro.d;
            } else if (i4 <= 20) {
                j3 = ro.f;
            } else {
                j2 = j4;
                eb2.a(i4, null, j4, j2, ih1Var, 384, 2);
                ih1 ih1Var6 = ih1Var;
                ih1Var6.q(true);
                ih1Var6.q(true);
                ih1Var2 = ih1Var6;
            }
            j2 = j3;
            eb2.a(i4, null, j4, j2, ih1Var, 384, 2);
            ih1 ih1Var62 = ih1Var;
            ih1Var62.q(true);
            ih1Var62.q(true);
            ih1Var2 = ih1Var62;
        } else {
            ih1Var4.X();
            ih1Var2 = ih1Var4;
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new dk((Object) lg0Var, z2, g53Var, i2, (byte) 1);
        }
    }

    public static final void q(final re0 re0Var, final d52 d52Var, final String str, final boolean z2, final float f2, final si1 si1Var, final bg1 bg1Var, final long j2, boolean z3, dr4 dr4Var, final bg1 bg1Var2, ih1 ih1Var, final int i2, final int i3) {
        int i4;
        final boolean z4;
        final dr4 dr4Var2;
        ih1Var.e0(650253339);
        if ((i2 & 6) == 0) {
            i4 = (ih1Var.d(re0Var.ordinal()) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= ih1Var.f(d52Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= ih1Var.f(str) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= ih1Var.g(z2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= ih1Var.c(f2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= ih1Var.f(si1Var) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i4 |= ih1Var.h(bg1Var) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i4 |= ih1Var.e(j2) ? 8388608 : 4194304;
        }
        int i5 = i4 | 100663296;
        int i6 = i3 & 512;
        if (i6 != 0) {
            i5 = i4 | 905969664;
        } else if ((805306368 & i2) == 0) {
            i5 |= ih1Var.d(dr4Var == null ? -1 : dr4Var.ordinal()) ? 536870912 : 268435456;
        }
        int i7 = i5;
        if (ih1Var.U(i7 & 1, ((i7 & 306783379) == 306783378 && ((ih1Var.h(bg1Var2) ? (char) 4 : (char) 2) & 3) == 2) ? false : true)) {
            dr4 dr4Var3 = i6 != 0 ? dr4.o : dr4Var;
            vu1 vu1Var = (vu1) ih1Var.j(qc0.l);
            Object P = ih1Var.P();
            final dr4 dr4Var4 = dr4Var3;
            Object obj = yb0.a;
            if (P == obj) {
                P = ru3.f(0, ih1Var);
            }
            final qm3 qm3Var = (qm3) P;
            Object P2 = ih1Var.P();
            if (P2 == obj) {
                P2 = ux5.x(Boolean.valueOf(z2));
                ih1Var.m0(P2);
            }
            w83 w83Var = (w83) P2;
            Boolean valueOf = Boolean.valueOf(z2);
            boolean z5 = (i7 & 7168) == 2048;
            Object P3 = ih1Var.P();
            if (z5 || P3 == obj) {
                P3 = new n(z2, w83Var, qm3Var, (ne0) null);
                ih1Var.m0(P3);
            }
            kp0.n((pg1) P3, ih1Var, valueOf);
            Object P4 = ih1Var.P();
            if (P4 == obj) {
                P4 = ru3.e(ih1Var);
            }
            u73 u73Var = (u73) P4;
            dn1 T = or4.T(u73Var, ih1Var);
            g53 A2 = or4.A(th4.k(d53.a, f2), T);
            c w2 = w(re0Var, vu1Var, bg1Var2);
            boolean h2 = ((i7 & 3670016) == 1048576) | ih1Var.h(vu1Var) | ((i7 & 14) == 4);
            Object P5 = ih1Var.P();
            if (h2 || P5 == obj) {
                P5 = new rd((Object) vu1Var, (Object) bg1Var, (Object) re0Var, (byte) 6);
                ih1Var.m0(P5);
            }
            g53 v2 = v(A2, u73Var, z2, w2, (bg1) P5);
            boolean z6 = (i7 & 896) == 256;
            Object P6 = ih1Var.P();
            if (z6 || P6 == obj) {
                P6 = new ti(str, (byte) 10);
                ih1Var.m0(P6);
            }
            k(si1Var, un1.a, va4.b(v2, false, (bg1) P6), T, d7.I(-1473121081, new qg1() { // from class: hf0
                @Override // defpackage.qg1
                public final Object e(Object obj2, Object obj3, Object obj4) {
                    ih1 ih1Var2 = (ih1) obj3;
                    int intValue = ((Integer) obj4).intValue();
                    ((a00) obj2).getClass();
                    if (ih1Var2.U(intValue & 1, (intValue & 17) != 16)) {
                        boolean z7 = z2;
                        if (z7) {
                            ih1Var2.d0(1669849466);
                            wz.a(b33.p(th4.c, b80.d, e44.c), ih1Var2, 6);
                        } else {
                            ih1Var2.d0(225774907);
                        }
                        ih1Var2.q(false);
                        long j3 = z7 ? j2 : b80.d;
                        int ordinal = dr4Var4.ordinal();
                        float f3 = f2;
                        d52 d52Var2 = d52Var;
                        if (ordinal == 0) {
                            ih1Var2.d0(225992155);
                            r32.a(d52Var2, null, cr4.b(th4.k(d53.a, f3 * 0.4f), Boolean.valueOf(z7)), j3, ih1Var2, 48, 0);
                            ih1Var2.q(false);
                        } else {
                            if (ordinal != 1) {
                                throw ge.e(1669856707, ih1Var2, false);
                            }
                            ih1Var2.d0(1669865315);
                            cr4.a(d52Var2, cr4.c(Integer.valueOf(qm3Var.h())), d7.I(1205151871, new lf0(f3, j3), ih1Var2), ih1Var2, 384, 0);
                            ih1Var2.q(false);
                        }
                    } else {
                        ih1Var2.X();
                    }
                    return t45.a;
                }
            }, ih1Var), ih1Var, ((i7 >> 15) & 14) | 24624, 0);
            dr4Var2 = dr4Var4;
            z4 = true;
        } else {
            ih1Var.X();
            z4 = z3;
            dr4Var2 = dr4Var;
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new pg1() { // from class: if0
                @Override // defpackage.pg1
                public final Object f(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int Z = e44.Z(i2 | 1);
                    cg0.q(re0.this, d52Var, str, z2, f2, si1Var, bg1Var, j2, z4, dr4Var2, bg1Var2, (ih1) obj2, Z, i3);
                    return t45.a;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void r(final defpackage.d52 r17, final java.lang.String r18, final boolean r19, final defpackage.zf1 r20, boolean r21, final boolean r22, defpackage.ih1 r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cg0.r(d52, java.lang.String, boolean, zf1, boolean, boolean, ih1, int, int):void");
    }

    public static final g53 s(g53 g53Var, boolean z2, long j2, fo1 fo1Var, si1 si1Var, pf4 pf4Var, dn1 dn1Var) {
        return z2 ? b33.p(g53Var, j2, pf4Var) : fo1Var != null ? b33.R(g53Var, si1Var, un1.a, fo1Var, null, dn1Var) : b33.p(g53Var, b80.b(0.25f, b80.d), pf4Var);
    }

    public static final fo1 t(ih1 ih1Var) {
        if (((wl1) ((xi1) ih1Var.j(kl1.a)).d.getValue()) != wl1.p) {
            ih1Var.d0(-1975436488);
            ih1Var.q(false);
            return null;
        }
        ih1Var.d0(-1975505277);
        fo1 a2 = fo1.a(b33.C(ih1Var), 0L, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, 0L, null, 0.0f, 0.0f, null, 0L, 1044479);
        ih1Var.q(false);
        return a2;
    }

    public static g53 u(g53 g53Var, u73 u73Var, boolean z2, c cVar, zf1 zf1Var, int i2) {
        if ((i2 & 4) != 0) {
            z2 = true;
        }
        boolean z3 = z2;
        if ((i2 & 8) != 0) {
            cVar = null;
        }
        return e44.r(o35.O(g53Var, u73Var), u73Var, z3, new t34(0), cVar, zf1Var, 424);
    }

    public static final g53 v(g53 g53Var, u73 u73Var, boolean z2, c cVar, bg1 bg1Var) {
        return e44.r(va4.b(o35.O(g53Var, u73Var), false, new gi((byte) 2, z2)), u73Var, true, new t34(2), cVar, new nf0((byte) 0, bg1Var, z2), 424);
    }

    public static final c w(re0 re0Var, vu1 vu1Var, bg1 bg1Var) {
        re0Var.getClass();
        if (aq.E0(new re0[]{re0.z, re0.A, re0.B, re0.C, re0.E, re0.F, re0.v, re0.G}).contains(re0Var)) {
            return null;
        }
        return new c((Object) vu1Var, (Object) bg1Var, (Object) re0Var, (byte) 11);
    }

    public static final d52 x(re0 re0Var) {
        switch (re0Var.ordinal()) {
            case 11:
                return uf2.g();
            case w17.c /* 12 */:
                return uf2.q();
            case 13:
                return uf2.c();
            case 14:
                return uf2.d();
            case ho4.e /* 15 */:
            default:
                return (d52) uf2.n0.getValue();
            case 16:
                return (d52) uf2.x0.getValue();
            case 17:
                return (d52) uf2.z0.getValue();
        }
    }

    public static final int y(re0 re0Var) {
        switch (re0Var.ordinal()) {
            case 11:
                return 2131755363;
            case w17.c /* 12 */:
                return 2131755380;
            case 13:
                return 2131755358;
            case 14:
                return 2131755359;
            case ho4.e /* 15 */:
            default:
                return 2131755366;
            case 16:
                return 2131755378;
            case 17:
                return 2131755376;
        }
    }
}
