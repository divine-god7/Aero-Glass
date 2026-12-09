package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class u43 extends f53 implements lc0, xk2 {
    public LinkedHashMap C;

    @Override // defpackage.xk2
    public final j33 e(k33 k33Var, d33 d33Var, long j) {
        float f = ((ey0) x92.s(this, i92.c)).o;
        if (f < 0.0f) {
            f = 0.0f;
        }
        ar3 e = d33Var.e(j);
        boolean z = this.B && !Float.isNaN(f) && ey0.a(f, 0.0f) > 0;
        int d0 = !Float.isNaN(f) ? k33Var.d0(f) : 0;
        int i = e.o;
        if (z) {
            i = Math.max(i, d0);
        }
        int i2 = e.p;
        if (z) {
            i2 = Math.max(i2, d0);
        }
        if (z) {
            LinkedHashMap linkedHashMap = this.C;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap(2);
                this.C = linkedHashMap;
            }
            j75 j75Var = i92.b;
            int round = Math.round((d0 - e.o) / 2.0f);
            if (round < 0) {
                round = 0;
            }
            linkedHashMap.put(j75Var, Integer.valueOf(round));
            b22 b22Var = i92.a;
            int round2 = Math.round((d0 - e.p) / 2.0f);
            linkedHashMap.put(b22Var, Integer.valueOf(round2 >= 0 ? round2 : 0));
        }
        Map map = this.C;
        if (map == null) {
            map = t31.o;
        }
        return k33Var.z0(i, i2, map, new b82(i, e, i2));
    }
}
