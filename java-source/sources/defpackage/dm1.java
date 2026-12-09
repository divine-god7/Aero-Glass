package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class dm1 implements i33 {
    public final /* synthetic */ q45 a;
    public final /* synthetic */ vy3 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ float[] d;

    public dm1(q45 q45Var, vy3 vy3Var, boolean z, float[] fArr) {
        this.a = q45Var;
        this.b = vy3Var;
        this.c = z;
        this.d = fArr;
    }

    @Override // defpackage.i33
    public final j33 c(k33 k33Var, List list, final long j) {
        list.getClass();
        final float D = k33Var.D(fm1.b);
        q45 q45Var = this.a;
        final float b = q45Var.b(k33Var) + D;
        final float g = (od0.g(j) - q45Var.a(k33Var)) - D;
        int W = b33.W(g - b);
        if (W < 0) {
            W = 0;
        }
        final ar3 e = ((d33) v70.H0(list)).e(od0.a(j, 0, 0, 0, Math.min(od0.g(j), W), 2));
        int h = od0.h(j);
        int g2 = od0.g(j);
        final vy3 vy3Var = this.b;
        final boolean z = this.c;
        final float[] fArr = this.d;
        return k33Var.z0(h, g2, t31.o, new bg1() { // from class: cm1
            @Override // defpackage.bg1
            public final Object k(Object obj) {
                zq3 zq3Var = (zq3) obj;
                zq3Var.getClass();
                ok2 c = zq3Var.c();
                long j2 = 0;
                if (c != null) {
                    if (!c.e0()) {
                        c = null;
                    }
                    if (c != null) {
                        j2 = c.j(0L);
                    }
                }
                vy3 k = vy3.this.k(j2 ^ (-9223372034707292160L));
                float intBitsToFloat = Float.intBitsToFloat((int) (k.c() >> 32));
                ar3 ar3Var = e;
                float f = intBitsToFloat - (ar3Var.o / 2.0f);
                float h2 = od0.h(j) - ar3Var.o;
                float f2 = D;
                float f3 = h2 - f2;
                if (f3 < f2) {
                    f3 = f2;
                }
                float x = b33.x(f, f2, f3);
                float f4 = k.d + f2;
                boolean z2 = z;
                float f5 = g;
                if (z2 || ar3Var.p + f4 > f5) {
                    float f6 = k.b - f2;
                    float f7 = ar3Var.p;
                    float f8 = f6 - f7;
                    float f9 = f5 - f7;
                    float f10 = b;
                    if (f9 < f10) {
                        f9 = f10;
                    }
                    f4 = b33.x(f8, f10, f9);
                }
                float x2 = b33.x((Float.intBitsToFloat((int) (k.c() >> 32)) - x) / ar3Var.o, 0.0f, 1.0f);
                float[] fArr2 = fArr;
                fArr2[0] = x2;
                fArr2[1] = b33.x((Float.intBitsToFloat((int) (k.c() & 4294967295L)) - f4) / ar3Var.p, 0.0f, 1.0f);
                zq3.i(zq3Var, ar3Var, b33.W(x), b33.W(f4));
                return t45.a;
            }
        });
    }
}
