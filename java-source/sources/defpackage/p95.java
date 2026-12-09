package defpackage;

import android.graphics.ColorMatrixColorFilter;
import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class p95 implements bg1 {
    public final /* synthetic */ byte o = 0;
    public final /* synthetic */ long p;
    public final /* synthetic */ long q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    public /* synthetic */ p95(long j, qg1 qg1Var, long j2, z8 z8Var, jb5 jb5Var, pm3 pm3Var, pm3 pm3Var2) {
        this.p = j;
        this.r = qg1Var;
        this.q = j2;
        this.s = z8Var;
        this.t = jb5Var;
        this.u = pm3Var;
        this.v = pm3Var2;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        n80 n80Var;
        vy3 vy3Var;
        long M;
        byte b = this.o;
        Object obj2 = this.v;
        long j = this.q;
        Object obj3 = this.u;
        Object obj4 = this.t;
        long j2 = this.p;
        Object obj5 = this.s;
        Object obj6 = this.r;
        switch (b) {
            case u42.s /* 0 */:
                z8 z8Var = (z8) obj5;
                jb5 jb5Var = (jb5) obj4;
                h01 h01Var = (h01) obj;
                h01Var.getClass();
                int i = (int) (j2 >> 32);
                int i2 = (int) (j >> 32);
                float intBitsToFloat = (Float.intBitsToFloat(i) / 2.0f) - (Float.intBitsToFloat(i2) * ((Number) ((qg1) obj6).e(Float.valueOf(((pm3) obj3).h()), Float.valueOf(Float.intBitsToFloat(i2)), Float.valueOf(Float.intBitsToFloat(i)))).floatValue());
                int i3 = (int) (j2 & 4294967295L);
                int i4 = (int) (j & 4294967295L);
                long W = (b33.W(intBitsToFloat) << 32) | (b33.W((Float.intBitsToFloat(i3) / 2.0f) - (Float.intBitsToFloat(i4) * ((Number) r0.e(Float.valueOf(((pm3) obj2).h()), Float.valueOf(Float.intBitsToFloat(i4)), Float.valueOf(Float.intBitsToFloat(i3)))).floatValue())) & 4294967295L);
                long W2 = (b33.W(Float.intBitsToFloat(i2)) << 32) | (b33.W(Float.intBitsToFloat(i4)) & 4294967295L);
                float[] b2 = jb5Var.b();
                if (b2 != null) {
                    n80 n80Var2 = new n80(new ColorMatrixColorFilter(b2));
                    n80Var2.b = b2;
                    n80Var = n80Var2;
                } else {
                    n80Var = null;
                }
                h01.s(h01Var, z8Var, 0L, 0L, W, W2, 0.0f, n80Var, 0, 870);
                if (jb5Var.c().length != 0) {
                    int[] c = jb5Var.c();
                    ArrayList arrayList = new ArrayList(c.length);
                    for (int i5 : c) {
                        arrayList.add(new b80(x92.b(i5)));
                    }
                    h01.G(h01Var, o63.u(arrayList, 0.0f, 0.0f, 14), 0L, 0L, 0.0f, null, 24, 62);
                }
                return t45.a;
            default:
                zf1 zf1Var = (zf1) obj5;
                a01 a01Var = (a01) obj4;
                re reVar = (re) obj3;
                zz0 zz0Var = (zz0) obj2;
                ((tu0) obj).getClass();
                long a = ((yy0) obj6).a();
                if ((a & 9223372034707292159L) == 9205357640488583168L) {
                    M = 0;
                } else {
                    long e = qc3.e(qc3.e(a, ((qc3) zf1Var.a()).a), j2);
                    Long l = a01Var.c;
                    if (l != null) {
                        long longValue = l.longValue();
                        vy3 vy3Var2 = (vy3) zz0Var.d.get(Long.valueOf(longValue));
                        if (vy3Var2 == null && (vy3Var2 = (vy3) zz0Var.c.get(Long.valueOf(longValue))) == null) {
                            ed5 ed5Var = (ed5) zz0Var.e.get(Long.valueOf(longValue));
                            if (ed5Var != null) {
                                vy3Var = ed5Var.a;
                            }
                        } else {
                            vy3Var = vy3Var2;
                        }
                        if (vy3Var != null || ((Number) reVar.d()).floatValue() == 0.0f) {
                            M = u42.M(e);
                        } else {
                            long e2 = qc3.e(vy3Var.c(), ((qc3) zf1Var.a()).a);
                            float intBitsToFloat2 = Float.intBitsToFloat((int) (j >> 32)) / 2.0f;
                            M = u42.M(a43.c(e, qc3.e(e2, (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L)) / 2.0f) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat2) << 32)), ((Number) reVar.d()).floatValue() * 0.33f));
                        }
                    }
                    vy3Var = null;
                    if (vy3Var != null) {
                    }
                    M = u42.M(e);
                }
                return new t82(M);
        }
    }

    public /* synthetic */ p95(yy0 yy0Var, zf1 zf1Var, long j, a01 a01Var, re reVar, long j2, zz0 zz0Var) {
        this.r = yy0Var;
        this.s = zf1Var;
        this.p = j;
        this.t = a01Var;
        this.u = reVar;
        this.q = j2;
        this.v = zz0Var;
    }
}
