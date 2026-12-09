package defpackage;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import android.util.AndroidRuntimeException;
import android.view.MotionEvent;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ow1 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;

    public /* synthetic */ ow1(Object obj, Object obj2, byte b) {
        this.o = b;
        this.p = obj;
        this.q = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bg1
    public final Object k(Object obj) {
        float f;
        float f2;
        pm3 pm3Var;
        float[] fArr;
        float f3;
        ym4 ym4Var;
        float f4;
        float f5;
        float f6;
        long j;
        float f7;
        byte b = 2;
        byte b2 = 1;
        Object[] objArr = 0;
        switch (this.o) {
            case u42.s /* 0 */:
                q12 q12Var = (q12) this.p;
                qm3 qm3Var = (qm3) this.q;
                int intValue = ((Integer) obj).intValue();
                qm3Var.i(intValue);
                if (q12Var != null) {
                    q12Var.a = intValue;
                }
                return t45.a;
            case 1:
                q12 q12Var2 = (q12) this.p;
                w83 w83Var = (w83) this.q;
                r40 r40Var = (r40) obj;
                r40Var.getClass();
                w83Var.setValue(r40Var);
                if (q12Var2 != null) {
                    q12Var2.b = r40Var;
                }
                return t45.a;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                mo3 mo3Var = (mo3) this.p;
                k13 k13Var = (k13) this.q;
                bg1 bg1Var = (bg1) obj;
                bg1Var.getClass();
                mo3Var.a = bg1Var;
                try {
                    k13Var.X(tx5.a());
                } catch (ActivityNotFoundException | AndroidRuntimeException | SecurityException unused) {
                }
                return t45.a;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                w83 w83Var2 = (w83) this.p;
                y4 y4Var = (y4) this.q;
                boolean booleanValue = ((Boolean) obj).booleanValue();
                ro3 F = qy1.F((String) w83Var2.getValue());
                if (F != null) {
                    y4Var.a(t57.w(F, booleanValue, 12));
                }
                w83Var2.setValue(null);
                return t45.a;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                o01 o01Var = (o01) this.p;
                w83 w83Var3 = (w83) this.q;
                bk bkVar = (bk) obj;
                bkVar.getClass();
                o01Var.d();
                w83Var3.setValue(bkVar.a);
                return t45.a;
            case 5:
                Uri uri = (Uri) this.p;
                w83 w83Var4 = (w83) this.q;
                o95 o95Var = (o95) obj;
                o95Var.getClass();
                w83Var4.setValue(new oo3(uri, o95Var));
                return t45.a;
            case 6:
                s85 s85Var = (s85) this.p;
                w83 w83Var5 = (w83) this.q;
                Boolean bool = (Boolean) obj;
                boolean booleanValue2 = bool.booleanValue();
                w83Var5.setValue(bool);
                b95 b95Var = b95.o;
                LinkedHashSet linkedHashSet = s85Var.n;
                if (booleanValue2) {
                    linkedHashSet.add(b95Var);
                } else {
                    linkedHashSet.remove(b95Var);
                }
                return t45.a;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                rm3 rm3Var = (rm3) this.p;
                qm3 qm3Var2 = (qm3) this.q;
                jr2 jr2Var = (jr2) obj;
                jr2Var.getClass();
                if (rm3Var.h() == 0 || SystemClock.uptimeMillis() - rm3Var.h() >= 1000) {
                    qm3Var2.i(qm3Var2.h() + 1);
                }
                return new lb2(jr2Var, rm3Var, (byte) 2);
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                o01 o01Var2 = (o01) this.p;
                eg0 eg0Var = (eg0) this.q;
                float f8 = (int) (((b92) obj).a & 4294967295L);
                o01Var2.d = f8;
                eg0Var.d = f8 * 0.3f;
                return t45.a;
            case 9:
                return new wg4(((Long) obj).longValue(), (xg4) this.p, (String) this.q);
            case 10:
                ow1 ow1Var = (ow1) this.p;
                y02 y02Var = (y02) this.q;
                jz1 jz1Var = (jz1) obj;
                jz1Var.getClass();
                return jz1Var.l((gz1) ow1Var.k(Long.valueOf(jz1Var.j())), 0, null, (cu1) y02Var.q.o.getValue());
            case 11:
                c72 c72Var = (c72) this.p;
                b72 b72Var = (b72) this.q;
                c72Var.a.b(b72Var);
                c72Var.b.setValue(Boolean.TRUE);
                return new d72(c72Var, b72Var, (byte) 0);
            case w17.c /* 12 */:
                be2 be2Var = (be2) this.p;
                ce2 ce2Var = (ce2) this.q;
                b54 b54Var = (b54) obj;
                b54Var.getClass();
                be2Var.b.L(b54Var, ce2Var);
                return t45.a;
            case 13:
                vm2 vm2Var = (vm2) this.p;
                mm2 mm2Var = (mm2) this.q;
                v90 b3 = vm2Var.b(((Integer) obj).intValue());
                int i = b3.b;
                List list = (List) b3.c;
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                int i2 = 0;
                for (int i3 = 0; i3 < size; i3++) {
                    int i4 = (int) ((bu1) list.get(i3)).a;
                    arrayList.add(new dm3(Integer.valueOf(i), new od0(mm2Var.a(i2, i4))));
                    i++;
                    i2 += i4;
                }
                return arrayList;
            case 14:
                mm2 mm2Var2 = (mm2) this.p;
                lm2 lm2Var = (lm2) this.q;
                int intValue2 = ((Integer) obj).intValue();
                vm2 vm2Var2 = mm2Var2.e;
                int i5 = vm2Var2.i;
                int e = vm2Var2.e(intValue2);
                return lm2Var.S(intValue2, 0, e, lm2Var.r, mm2Var2.a(0, e));
            case ho4.e /* 15 */:
                er2 er2Var = (er2) this.p;
                br2 br2Var = (br2) this.q;
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                ar2 ar2Var = (ar2) entry.getKey();
                dr2 dr2Var = (dr2) entry.getValue();
                while (true) {
                    rq2 rq2Var = dr2Var.a;
                    rq2 rq2Var2 = er2Var.i;
                    ArrayList arrayList2 = er2Var.h;
                    if (rq2Var.compareTo(rq2Var2) > 0 && !er2Var.g) {
                        sk skVar = er2Var.c;
                        skVar.getClass();
                        ar2Var.getClass();
                        if (((q83) skVar.o).c(ar2Var)) {
                            oq2 oq2Var = qq2.Companion;
                            rq2 rq2Var3 = dr2Var.a;
                            oq2Var.getClass();
                            rq2Var3.getClass();
                            int ordinal = rq2Var3.ordinal();
                            qq2 qq2Var = ordinal != 2 ? ordinal != 3 ? ordinal != 4 ? null : qq2.ON_PAUSE : qq2.ON_STOP : qq2.ON_DESTROY;
                            if (qq2Var == null) {
                                kp.v(dr2Var.a, "no event down from ");
                                return null;
                            }
                            arrayList2.add(qq2Var.a());
                            dr2Var.a(br2Var, qq2Var);
                            a80.n0(arrayList2);
                        }
                    }
                }
                return t45.a;
            case 16:
                zq3 zq3Var = (zq3) obj;
                ArrayList N = e44.N((List) this.p, ((ns2) this.q).a);
                if (N != null) {
                    int size2 = N.size();
                    for (int i6 = 0; i6 < size2; i6++) {
                        dm3 dm3Var = (dm3) N.get(i6);
                        ar3 ar3Var = (ar3) dm3Var.o;
                        zf1 zf1Var = (zf1) dm3Var.p;
                        zq3.j(zq3Var, ar3Var, zf1Var != null ? ((t82) zf1Var.a()).a : 0L);
                    }
                }
                return t45.a;
            case 17:
                bv2 bv2Var = (bv2) this.p;
                ai0 ai0Var = (ai0) this.q;
                hb4 hb4Var = (hb4) obj;
                hb4Var.getClass();
                eb4.o(hb4Var, new p74(new gv2(bv2Var, (byte) 0), new gv2(bv2Var, b2)));
                hb4Var.b(sa4.d, new r1(null, new dm2(ai0Var, bv2Var, b)));
                return t45.a;
            case 18:
                gc5 gc5Var = (gc5) this.p;
                Context context = (Context) this.q;
                ((ex0) obj).getClass();
                return new d72(gc5Var, context, b);
            case 19:
                ((f73) this.p).q((pb4) this.q, obj);
                return t45.a;
            case 20:
                File file = (File) this.p;
                zv3 zv3Var = (zv3) this.q;
                t45 t45Var = t45.a;
                if (x92.j((String) obj, file.getName())) {
                    Object c = zv3Var.s.c(t45Var);
                    if (c instanceof g50) {
                        Object obj2 = ((h50) u42.N(p31.o, new n((Object) zv3Var, (ne0) (objArr == true ? 1 : 0), (byte) 9))).a;
                    }
                }
                return t45Var;
            case 21:
                tc3 tc3Var = (tc3) this.p;
                ar3 ar3Var2 = (ar3) this.q;
                zq3 zq3Var2 = (zq3) obj;
                boolean z = tc3Var.E;
                float f9 = tc3Var.C;
                if (z) {
                    zq3.k(zq3Var2, ar3Var2, zq3Var2.d0(f9), zq3Var2.d0(tc3Var.D));
                } else {
                    zq3.i(zq3Var2, ar3Var2, zq3Var2.d0(f9), zq3Var2.d0(tc3Var.D));
                }
                return t45.a;
            case 22:
                ym4 ym4Var2 = (ym4) this.p;
                x42 x42Var = (x42) this.q;
                h01 h01Var = (h01) obj;
                h01Var.getClass();
                re reVar = ym4Var2.l;
                float[] fArr2 = ym4Var2.s;
                tm3 tm3Var = ym4Var2.m;
                pm3 pm3Var2 = ym4Var2.n;
                float[] fArr3 = ym4Var2.t;
                float floatValue = ((Number) reVar.d()).floatValue();
                if (floatValue > 0.0f) {
                    qc3 qc3Var = (qc3) tm3Var.getValue();
                    qc3 qc3Var2 = (qc3Var.a & 9223372034707292159L) != 9205357640488583168L ? qc3Var : null;
                    long o0 = qc3Var2 != null ? qc3Var2.a : h01Var.o0();
                    float z2 = (rf3.z(h01Var, o0) * (1.0f - ((Number) ym4Var2.l.d()).floatValue())) / 0.7f;
                    if (z2 < 1.0f) {
                        h01.Q(h01Var, b80.b, 0L, 0L, 0.0f, null, 0, 126);
                        pm3Var = pm3Var2;
                        fArr = fArr3;
                        f = 1.0f;
                        f2 = 0.0f;
                    } else {
                        sk L = h01Var.L();
                        f = 1.0f;
                        long t = L.t();
                        L.i().o();
                        f2 = 0.0f;
                        try {
                            m04 m04Var = (m04) L.o;
                            pm3Var = pm3Var2;
                            fArr = fArr3;
                            m04Var.s(Float.intBitsToFloat((int) (o0 >> 32)), Float.intBitsToFloat((int) (o0 & 4294967295L)));
                            m04Var.q(z2, z2, 0L);
                            h01.G(h01Var, x42Var.c, (Float.floatToRawIntBits((-Float.intBitsToFloat(r8)) / z2) << 32) | (Float.floatToRawIntBits((-Float.intBitsToFloat(r3)) / z2) & 4294967295L), (Float.floatToRawIntBits(Float.intBitsToFloat((int) (h01Var.d() >> 32)) / z2) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (h01Var.d() & 4294967295L)) / z2) & 4294967295L), 0.0f, null, 0, 120);
                            ru3.w(L, t);
                        } finally {
                        }
                    }
                    float h = pm3Var.h();
                    float f10 = floatValue * floatValue;
                    float floatValue2 = ((Number) ym4Var2.k.d()).floatValue();
                    boolean z3 = ym4Var2.a;
                    float f11 = f2;
                    if (!z3) {
                        for (int i7 = 0; i7 < 8; i7++) {
                            float f12 = fArr[i7];
                            float h2 = pm3Var.h() - fArr2[i7];
                            if (h2 < f2 || h2 >= 0.25f) {
                                f7 = f2;
                            } else {
                                float f13 = f - (h2 / 0.25f);
                                f7 = f13 * f13;
                            }
                            f11 += f12 * f7;
                        }
                        if (f11 > f) {
                            f11 = f;
                        }
                    }
                    float D = h01Var.D(rf3.d0) / 2.0f;
                    float f14 = f2;
                    float x = b33.x(ru3.z(f11, 0.1f, floatValue2 * 0.16f, f10), f14, f);
                    if (x > f14) {
                        float z4 = ru3.z(f11, 0.5f, (floatValue2 * 1.6f) + 1.6f, D);
                        sk L2 = h01Var.L();
                        f5 = f11;
                        long t2 = L2.t();
                        L2.i().o();
                        try {
                            m04 m04Var2 = (m04) L2.o;
                            f3 = f10;
                            ym4Var = ym4Var2;
                            f4 = h;
                            m04Var2.s(Float.intBitsToFloat((int) (o0 >> 32)), Float.intBitsToFloat((int) (o0 & 4294967295L)));
                            m04Var2.q(z4, z4, 0L);
                            h01.s0(h01Var, x42Var.b, 1.0f, 0L, x, 112);
                        } finally {
                        }
                    } else {
                        f3 = f10;
                        ym4Var = ym4Var2;
                        f4 = h;
                        f5 = f11;
                    }
                    float f15 = !z3 ? (f5 * 0.035f) + (floatValue2 * 0.1f) : 0.0f;
                    float f16 = 1.2f;
                    float f17 = (f5 * 0.8f) + (floatValue2 * 1.2f) + 1.0f;
                    float[] fArr4 = x42Var.a;
                    int i8 = 0;
                    while (i8 < 48) {
                        int i9 = i8 * 5;
                        float f18 = (fArr4[i9 + 1] - (((fArr4[i9 + 2] * 0.025f) + 0.01f) * f4)) % 1.0f;
                        if (f18 != 0.0f && Math.signum(f18) != Math.signum(1.0f)) {
                            f18 += 1.0f;
                        }
                        float f19 = f16;
                        int i10 = i8;
                        float intBitsToFloat = Float.intBitsToFloat((int) (h01Var.d() & 4294967295L)) * f18;
                        float f20 = fArr4[i9 + 4] * 2.0f * 3.1415927f;
                        float[] fArr5 = fArr4;
                        float f21 = f15;
                        float D2 = (h01Var.D(rf3.n0) * ((float) Math.sin((f4 * 0.5f) + f20))) + (Float.intBitsToFloat((int) (h01Var.d() >> 32)) * fArr4[i9]);
                        long b4 = b80.b(b33.x(((((((float) Math.sin((f20 * 3.0f) + (1.3f * f4))) * 0.5f) + 0.5f) * 0.4f) + 0.22f) * f3 * f17, 0.0f, 1.0f), b80.d);
                        float f22 = rf3.l0;
                        h01.a0(h01Var, b4, h01Var.D(((rf3.m0 - f22) * fArr5[i9 + 3]) + f22), (Float.floatToRawIntBits(((Float.intBitsToFloat((int) (o0 >> 32)) - D2) * f21) + D2) << 32) | (Float.floatToRawIntBits(((Float.intBitsToFloat((int) (o0 & 4294967295L)) - intBitsToFloat) * f21) + intBitsToFloat) & 4294967295L), 0.0f, null, 120);
                        i8 = i10 + 1;
                        f15 = f21;
                        f16 = f19;
                        fArr4 = fArr5;
                    }
                    float f23 = f16;
                    if (!z3) {
                        float z5 = rf3.z(h01Var, o0);
                        int i11 = 0;
                        while (i11 < 8) {
                            float h3 = pm3Var.h() - fArr2[i11];
                            if (h3 < 0.0f || h3 >= f23) {
                                f6 = 0.0f;
                            } else {
                                float f24 = 1.0f - (h3 / f23);
                                f6 = f24 * f24;
                            }
                            if (f6 > 0.0f) {
                                float f25 = fArr[i11] * 0.16f * f6 * f3;
                                float b5 = ((z5 - D) * o46.b(b33.x(h3 / f23, 0.0f, 1.0f))) + D;
                                long j2 = b80.d;
                                j = o0;
                                h01.a0(h01Var, b80.b(f25 * 0.3f, j2), b5, j, 0.0f, new to4(h01Var.D(rf3.C0), 0.0f, 0, 0, 30), 104);
                                h01.a0(h01Var, b80.b(f25, j2), b5, j, 0.0f, new to4(h01Var.D(rf3.D0), 0.0f, 0, 0, 30), 104);
                            } else {
                                j = o0;
                            }
                            i11++;
                            o0 = j;
                        }
                    }
                    long j3 = o0;
                    if ((((qc3) tm3Var.getValue()).a & 9223372034707292159L) != 9205357640488583168L && ym4Var.c() != yf3.x) {
                        float f26 = (f4 / 3.0f) % 1.0f;
                        if (f26 != 0.0f && Math.signum(f26) != Math.signum(1.0f)) {
                            f26 += 1.0f;
                        }
                        h01.a0(h01Var, b80.b((1.0f - floatValue2) * (1.0f - f26) * 0.18f * f3, b80.d), (h01Var.D(rf3.o0) * f26) + D, j3, 0.0f, new to4(h01Var.D(rf3.p0), 0.0f, 0, 0, 30), 104);
                    }
                }
                return t45.a;
            case 23:
                ve4 ve4Var = (ve4) this.p;
                bg1 bg1Var2 = (bg1) this.q;
                String str = (String) obj;
                str.getClass();
                ve4Var.a();
                bg1Var2.k(str);
                return t45.a;
            case 24:
                bs2 bs2Var = (bs2) this.p;
                hn4 hn4Var = (hn4) this.q;
                h01 h01Var2 = (h01) obj;
                h01Var2.getClass();
                if (((Number) hn4Var.getValue()).floatValue() > 0.0f) {
                    h01.G(h01Var2, bs2Var, 0L, 0L, ((Number) hn4Var.getValue()).floatValue(), null, 0, 118);
                }
                return t45.a;
            case 25:
                f95 f95Var = (f95) this.p;
                ff4 ff4Var = (ff4) this.q;
                if (((Number) ((re) obj).d()).floatValue() >= 0.5f) {
                    lb5 b6 = f95Var.b();
                    lb5 lb5Var = ff4Var.c;
                    if (b6 != lb5Var) {
                        f95Var.a.setValue(lb5Var);
                    }
                }
                return t45.a;
            case 26:
                io3 io3Var = (io3) this.p;
                w83 w83Var6 = (w83) this.q;
                fr2 fr2Var = (fr2) obj;
                fr2Var.getClass();
                io3Var.c = new el(w83Var6, (byte) 5);
                return new vw2(fr2Var, io3Var, b2);
            case 27:
                m40 m40Var = (m40) this.p;
                et3 et3Var = (et3) this.q;
                MotionEvent motionEvent = (MotionEvent) obj;
                if (motionEvent.getActionMasked() == 0) {
                    m40Var.q = ((Boolean) ((td) et3Var.h()).k(motionEvent)).booleanValue() ? dt3.p : dt3.q;
                } else {
                    ((td) et3Var.h()).k(motionEvent);
                }
                return t45.a;
            case 28:
                ly3 ly3Var = (ly3) this.p;
                Throwable th = (Throwable) this.q;
                Throwable th2 = (Throwable) obj;
                synchronized (ly3Var.c) {
                    if (th == null) {
                        th = null;
                    } else if (th2 != null) {
                        try {
                            if (th2 instanceof CancellationException) {
                                th2 = null;
                            }
                            if (th2 != null) {
                                aw6.a(th, th2);
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                    ly3Var.e = th;
                    kn4 kn4Var = ly3Var.u;
                    iy3 iy3Var = iy3.o;
                    kn4Var.getClass();
                    kn4Var.k(null, iy3Var);
                }
                return t45.a;
            default:
                v84 v84Var = (v84) this.p;
                x84 x84Var = (x84) this.q;
                uy0 uy0Var = (uy0) obj;
                float f27 = uy0Var.b ? -1.0f : 1.0f;
                long j4 = uy0Var.a;
                v84Var.a(1, qc3.g(f27, x84Var.d == li3.p ? qc3.a(j4, 0.0f, 1) : qc3.a(j4, 0.0f, 2)));
                return t45.a;
        }
    }
}
