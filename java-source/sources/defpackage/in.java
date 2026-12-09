package defpackage;

import android.graphics.DashPathEffect;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class in implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ long p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;

    public /* synthetic */ in(long j, jk4 jk4Var, y02 y02Var) {
        this.o = (byte) 3;
        this.p = j;
        this.q = jk4Var;
        this.r = y02Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        qm4 c;
        byte b = this.o;
        long j = this.p;
        t45 t45Var = t45.a;
        Object obj2 = this.r;
        Object obj3 = this.q;
        switch (b) {
            case u42.s /* 0 */:
                String str = (String) obj3;
                String str2 = (String) obj2;
                b54 b54Var = (b54) obj;
                b54Var.getClass();
                i54 E = b54Var.E("DELETE FROM app_overrides WHERE packageName = ? AND activityName = ? AND profileId = ?");
                try {
                    E.o(1, str);
                    E.o(2, str2);
                    E.c(3, j);
                    E.A();
                    return t45Var;
                } finally {
                    E.close();
                }
            case 1:
                Integer num = (Integer) obj3;
                bg1 bg1Var = (bg1) obj2;
                h01 h01Var = (h01) obj;
                h01Var.getClass();
                long b2 = num != null ? x92.b(num.intValue()) : b80.c;
                float b3 = rh4.b(h01Var.d()) / 2.0f;
                float f = 0.8243243f * b3;
                h01.a0(h01Var, b2, b3, 0L, 0.0f, null, 124);
                ha a = ka.a();
                vy3 h = o35.h(f, h01Var.o0());
                RectF rectF = a.b;
                if (rectF == null) {
                    rectF = new RectF();
                    a.b = rectF;
                }
                rectF.set(h.a, h.b, h.c, h.d);
                Path path = a.a;
                RectF rectF2 = a.b;
                rectF2.getClass();
                path.addOval(rectF2, ka.c(gn3.o));
                sk L = h01Var.L();
                long t = L.t();
                L.i().o();
                try {
                    ((sk) ((m04) L.o).p).i().e(a, 1);
                    float f2 = (2.0f * f) / 11.0f;
                    long e = qc3.e(h01Var.o0(), (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f) & 4294967295L));
                    int i = 0;
                    while (true) {
                        if (i >= 11) {
                            float f3 = f2;
                            long j2 = e;
                            long b4 = b80.b(0.5f, b80.d);
                            int i2 = 1;
                            while (i2 < 11) {
                                float f4 = i2 * f3;
                                h01.H0(h01Var, b4, qc3.f(j2, (Float.floatToRawIntBits(f4) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L)), qc3.f(j2, (Float.floatToRawIntBits(f4) << 32) | (Float.floatToRawIntBits(r6) & 4294967295L)), 1.0f, 0, null, 496);
                                h01.H0(h01Var, b4, qc3.f(j2, (Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(f4) & 4294967295L)), qc3.f(j2, (Float.floatToRawIntBits(f4) & 4294967295L) | (Float.floatToRawIntBits(r6) << 32)), 1.0f, 0, null, 496);
                                i2++;
                                h01Var = h01Var;
                            }
                            h01 h01Var2 = h01Var;
                            float f5 = 5.0f * f3;
                            long f6 = qc3.f(j2, (Float.floatToRawIntBits(f5) & 4294967295L) | (Float.floatToRawIntBits(f5) << 32));
                            long j3 = b80.d;
                            h01.Q(h01Var2, j3, f6, (Float.floatToRawIntBits(f3) << 32) | (Float.floatToRawIntBits(f3) & 4294967295L), 0.0f, new to4(h01Var2.D(2.0f), 0.0f, 0, 0, 30), 0, 104);
                            L.i().l();
                            L.D(t);
                            h01.a0(h01Var2, j3, f, 0L, 0.0f, new to4(h01Var2.D(6.0f), 0.0f, 0, 0, 30), 108);
                            return t45Var;
                        }
                        int i3 = 0;
                        for (int i4 = 11; i3 < i4; i4 = 11) {
                            long j4 = e;
                            Integer num2 = (Integer) bg1Var.k(new qc3(qc3.f(j, (Float.floatToRawIntBits(i3 - 5) << 32) | (Float.floatToRawIntBits(i - 5) & 4294967295L))));
                            h01.Q(h01Var, num2 != null ? x92.b(num2.intValue()) : b2, qc3.f(j4, (Float.floatToRawIntBits(i3 * f2) << 32) | (Float.floatToRawIntBits(i * f2) & 4294967295L)), (Float.floatToRawIntBits(r10) << 32) | (Float.floatToRawIntBits(r10) & 4294967295L), 0.0f, null, 0, 120);
                            i3++;
                            e = j4;
                            f2 = f2;
                        }
                        i++;
                        e = e;
                        f2 = f2;
                    }
                } catch (Throwable th) {
                    ru3.w(L, t);
                    throw th;
                }
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                h01 h01Var3 = (h01) obj;
                h01Var3.getClass();
                float floatValue = ((Number) ((bg1) obj3).k(Float.valueOf(((fu0) obj2).a()))).floatValue();
                if (floatValue > 0.0f) {
                    et0.o(h01Var3, this.p, floatValue, Float.intBitsToFloat((int) (h01Var3.d() >> 32)) / 402.0f, nz5.i(floatValue, 0.0f, 0.08f));
                }
                return t45Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                jk4 jk4Var = (jk4) obj3;
                jz1 jz1Var = (jz1) obj;
                jz1Var.getClass();
                cu1 cu1Var = (cu1) ((y02) obj2).q.o.getValue();
                cu1Var.getClass();
                jz1 q = jz1Var.q(cu1Var);
                List list = q.a;
                oz1 h2 = q.h(j);
                mz1 mz1Var = h2 instanceof mz1 ? (mz1) h2 : null;
                if (mz1Var != null) {
                    int i5 = mz1Var.a;
                    if (jk4Var.a <= cu1Var.a && jk4Var.b <= cu1Var.b) {
                        gz1 gz1Var = (gz1) ((pz1) list.get(i5)).b.get(mz1Var.b);
                        if (gz1Var instanceof qm4) {
                            c = ((qm4) gz1Var).b(jk4Var);
                        } else if (gz1Var instanceof pd5) {
                            pd5 pd5Var = (pd5) gz1Var;
                            List list2 = pd5Var.c;
                            ArrayList arrayList = new ArrayList(w70.s(list2, 10));
                            Iterator it = list2.iterator();
                            while (it.hasNext()) {
                                arrayList.add(((qm4) it.next()).b(jk4Var));
                            }
                            c = pd5.c(pd5Var, jk4Var, arrayList, 0, null, 25);
                        }
                        gz1 gz1Var2 = c;
                        p40 p40Var = (p40) ((pz1) list.get(i5)).d(cu1Var).c.get(Long.valueOf(j));
                        if (p40Var == null) {
                            p40Var = new p40(0, 0);
                        }
                        return q.v(j).k(gz1Var2, mz1Var.a, p40Var, cu1Var, true);
                    }
                }
                return null;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                hn4 hn4Var = (hn4) obj3;
                o73 o73Var = (o73) obj2;
                h01 h01Var4 = (h01) obj;
                h01Var4.getClass();
                Float f7 = hn4Var != null ? (Float) hn4Var.getValue() : null;
                int ordinal = o73Var.ordinal();
                long j5 = this.p;
                if (ordinal == 0) {
                    eb2.l(h01Var4, j5, f7, 4, h01Var4.D(3.0f), false);
                } else if (ordinal != 1) {
                    if (ordinal == 2) {
                        Float f8 = f7;
                        float D = h01Var4.D(2.0f);
                        float f9 = D * 2.0f;
                        float intBitsToFloat = (Float.intBitsToFloat((int) (h01Var4.d() >> 32)) - f9) / 3.0f;
                        int i6 = 0;
                        for (int i7 = 4; i6 < i7; i7 = 4) {
                            h01.a0(h01Var4, j5, D, (Float.floatToRawIntBits((i6 * intBitsToFloat) + D) << 32) | (Float.floatToRawIntBits((Float.intBitsToFloat((int) (h01Var4.d() & 4294967295L)) / 2.0f) - (f8 != null ? (Float.intBitsToFloat((int) (h01Var4.d() & 4294967295L)) - f9) * (eb2.k(f8.floatValue(), i6) - 0.625f) : 0.0f)) & 4294967295L), 0.0f, null, 120);
                            i6++;
                            f9 = f9;
                        }
                    } else if (ordinal == 3) {
                        Float f10 = f7;
                        long floatToRawIntBits = (Float.floatToRawIntBits(Float.intBitsToFloat((int) (h01Var4.d() >> 32)) / 2.0f) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (h01Var4.d() & 4294967295L)) / 2.0f) & 4294967295L);
                        float b5 = rh4.b(h01Var4.d()) / 2.0f;
                        h01.a0(h01Var4, j5, h01Var4.D(3.0f), floatToRawIntBits, 0.0f, null, 120);
                        if (f10 != null) {
                            for (int i8 = 0; i8 < 2; i8++) {
                                float floatValue2 = ((i8 / 2.0f) + (f10.floatValue() * 3.0f)) % 1.0f;
                                h01.a0(h01Var4, b80.b((1.0f - floatValue2) * b80.c(j5), j5), ((b5 - h01Var4.D(3.0f)) * floatValue2) + h01Var4.D(3.0f), floatToRawIntBits, 0.0f, new to4(h01Var4.D(1.5f), 0.0f, 0, 0, 30), 104);
                            }
                        }
                    } else {
                        if (ordinal != 4) {
                            g24.c();
                            return null;
                        }
                        eb2.l(h01Var4, j5, f7, 7, h01Var4.D(2.0f), true);
                    }
                } else {
                    Float f11 = f7;
                    ha a2 = ka.a();
                    float k = f11 != null ? eb2.k(f11.floatValue(), 0) : 0.125f;
                    for (int i9 = 0; i9 < 25; i9++) {
                        float f12 = i9 / 24.0f;
                        float intBitsToFloat2 = ((Float.intBitsToFloat((int) (h01Var4.d() & 4294967295L)) * ((((float) Math.sin((((f12 * 2.0f) * 3.1415927f) * 2.0f) + ((((f11 != null ? f11.floatValue() : 0.0f) * 2.0f) * 3.1415927f) * 4.0f))) * ((float) Math.sin(f12 * 3.1415927f))) * k)) / 2.0f) + (Float.intBitsToFloat((int) (h01Var4.d() & 4294967295L)) / 2.0f);
                        if (i9 == 0) {
                            a2.h(0.0f, intBitsToFloat2);
                        } else {
                            a2.g(Float.intBitsToFloat((int) (h01Var4.d() >> 32)) * f12, intBitsToFloat2);
                        }
                    }
                    h01.E(h01Var4, a2, j5, 0.0f, new to4(h01Var4.D(2.0f), 0.0f, 1, 0, 26), 52);
                }
                return t45Var;
            default:
                List list3 = (List) obj3;
                List list4 = (List) obj2;
                h01 h01Var5 = (h01) obj;
                h01Var5.getClass();
                float D2 = h01Var5.D(0.5f);
                Iterator it2 = w70.R(Float.valueOf(0.0f), Float.valueOf(0.5f), Float.valueOf(1.0f)).iterator();
                while (true) {
                    float f13 = 0.3f;
                    if (!it2.hasNext()) {
                        List list5 = list4;
                        ia iaVar = new ia(new DashPathEffect(new float[]{h01Var5.D(2.0f), h01Var5.D(2.0f)}, 0.0f));
                        Iterator it3 = list3.iterator();
                        while (it3.hasNext()) {
                            float intBitsToFloat3 = (Float.intBitsToFloat((int) (h01Var5.d() >> 32)) * ((Number) it3.next()).intValue()) / 24.0f;
                            h01.H0(h01Var5, b80.b(f13, j), (Float.floatToRawIntBits(intBitsToFloat3) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L), (Float.floatToRawIntBits(intBitsToFloat3) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (h01Var5.d() & 4294967295L))) & 4294967295L), D2, 0, iaVar, 464);
                            f13 = f13;
                        }
                        float f14 = f13;
                        float intBitsToFloat4 = Float.intBitsToFloat((int) (h01Var5.d() >> 32)) / 24.0f;
                        int i10 = 0;
                        for (Object obj4 : v70.K0(list5, 24)) {
                            int i11 = i10 + 1;
                            if (i10 < 0) {
                                w70.g0();
                                throw null;
                            }
                            float x = b33.x(((Number) obj4).longValue() / 3600000.0f, 0.0f, 1.0f);
                            if (x > 0.0f) {
                                float intBitsToFloat5 = Float.intBitsToFloat((int) (h01Var5.d() & 4294967295L)) * x;
                                long floatToRawIntBits2 = (Float.floatToRawIntBits(r2) << 32) | (Float.floatToRawIntBits(intBitsToFloat5) & 4294967295L);
                                float f15 = (0.7f * intBitsToFloat4) / 2.0f;
                                h01.J(h01Var5, m74.a, (Float.floatToRawIntBits(((intBitsToFloat4 * f14) / 2.0f) + (i10 * intBitsToFloat4)) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (h01Var5.d() & 4294967295L)) - intBitsToFloat5) & 4294967295L), floatToRawIntBits2, (Float.floatToRawIntBits(f15) << 32) | (Float.floatToRawIntBits(f15) & 4294967295L), null, 240);
                            }
                            i10 = i11;
                        }
                        return t45Var;
                    }
                    float intBitsToFloat6 = (D2 / 2.0f) + ((Float.intBitsToFloat((int) (h01Var5.d() & 4294967295L)) - D2) * ((Number) it2.next()).floatValue());
                    h01.H0(h01Var5, b80.b(0.3f, j), (Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(intBitsToFloat6) & 4294967295L), (Float.floatToRawIntBits(Float.intBitsToFloat((int) (h01Var5.d() >> 32))) << 32) | (Float.floatToRawIntBits(intBitsToFloat6) & 4294967295L), D2, 0, null, 496);
                    list4 = list4;
                }
        }
    }

    public /* synthetic */ in(byte b, long j, Object obj, Object obj2) {
        this.o = b;
        this.q = obj;
        this.r = obj2;
        this.p = j;
    }

    public /* synthetic */ in(Integer num, long j, bg1 bg1Var) {
        this.o = (byte) 1;
        this.q = num;
        this.p = j;
        this.r = bg1Var;
    }
}
