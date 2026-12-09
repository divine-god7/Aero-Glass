package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ml3 implements ui4 {
    public final /* synthetic */ tl3 a;
    public final /* synthetic */ bn1 b;

    public ml3(tl3 tl3Var, bn1 bn1Var, ll3 ll3Var) {
        this.a = tl3Var;
        this.b = bn1Var;
    }

    @Override // defpackage.ui4
    public final float a(float f, float f2) {
        tl3 tl3Var = this.a;
        int m = tl3Var.m();
        tm3 tm3Var = tl3Var.m;
        int i = ((il3) tm3Var.getValue()).c + m;
        if (i == 0) {
            return 0.0f;
        }
        int i2 = tl3Var.e;
        if (f < 0.0f) {
            i2++;
        }
        int y = b33.y(((int) (f2 / i)) + i2, 0, tl3Var.l());
        tl3Var.m();
        int i3 = ((il3) tm3Var.getValue()).c;
        long j = i2;
        long j2 = j - 1;
        if (j2 < 0) {
            j2 = 0;
        }
        int i4 = (int) j2;
        long j3 = j + 1;
        if (j3 > 2147483647L) {
            j3 = 2147483647L;
        }
        int abs = Math.abs((b33.y(b33.y(y, i4, (int) j3), 0, tl3Var.l()) - i2) * i) - i;
        int i5 = abs >= 0 ? abs : 0;
        if (i5 == 0) {
            return i5;
        }
        return Math.signum(f) * i5;
    }

    @Override // defpackage.ui4
    public final float b(float f) {
        tl3 tl3Var = this.a;
        vi4 vi4Var = tl3Var.k().n;
        List list = tl3Var.k().a;
        int size = list.size();
        float f2 = Float.POSITIVE_INFINITY;
        float f3 = Float.NEGATIVE_INFINITY;
        for (int i = 0; i < size; i++) {
            m33 m33Var = (m33) list.get(i);
            int v = ux5.v(tl3Var.k());
            int i2 = -tl3Var.k().f;
            int i3 = tl3Var.k().d;
            int i4 = tl3Var.k().b;
            int i5 = m33Var.k;
            tl3Var.l();
            float p = i5 - vi4Var.p(v, i4, i2, i3);
            if (p <= 0.0f && p > f3) {
                f3 = p;
            }
            if (p >= 0.0f && p < f2) {
                f2 = p;
            }
        }
        if (f3 == Float.NEGATIVE_INFINITY) {
            f3 = f2;
        }
        if (f2 == Float.POSITIVE_INFINITY) {
            f2 = f3;
        }
        if (!tl3Var.c()) {
            if (u42.x(tl3Var, f)) {
                f3 = 0.0f;
                f2 = 0.0f;
            } else {
                f2 = 0.0f;
            }
        }
        if (!tl3Var.a()) {
            f3 = 0.0f;
            if (!u42.x(tl3Var, f)) {
                f2 = 0.0f;
            }
        }
        Float valueOf = Float.valueOf(f3);
        Float valueOf2 = Float.valueOf(f2);
        float floatValue = valueOf.floatValue();
        float floatValue2 = valueOf2.floatValue();
        float floatValue3 = ((Number) this.b.e(Float.valueOf(f), Float.valueOf(floatValue), Float.valueOf(floatValue2))).floatValue();
        if (floatValue3 != floatValue && floatValue3 != floatValue2 && floatValue3 != 0.0f) {
            k72.c("Final Snapping Offset Should Be one of " + floatValue + ", " + floatValue2 + " or 0.0");
        }
        if (floatValue3 == Float.POSITIVE_INFINITY || floatValue3 == Float.NEGATIVE_INFINITY) {
            return 0.0f;
        }
        return floatValue3;
    }
}
