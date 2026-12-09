package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class xm1 implements i33 {
    public final /* synthetic */ vy3 a;
    public final /* synthetic */ w83 b;
    public final /* synthetic */ w83 c;
    public final /* synthetic */ pm3 d;

    public xm1(vy3 vy3Var, w83 w83Var, w83 w83Var2, pm3 pm3Var) {
        this.a = vy3Var;
        this.b = w83Var;
        this.c = w83Var2;
        this.d = pm3Var;
    }

    @Override // defpackage.i33
    public final j33 c(k33 k33Var, List list, long j) {
        list.getClass();
        int i = ym1.c;
        int d0 = k33Var.d0(10.0f);
        int min = Math.min(k33Var.d0(320.0f), od0.h(j) - (d0 * 2));
        if (min < 0) {
            min = 0;
        }
        d33 d33Var = (d33) v70.H0(list);
        if (min < 0) {
            j72.a("width must be >= 0");
        }
        ar3 e = d33Var.e(pd0.h(min, min, 0, Integer.MAX_VALUE));
        w83 w83Var = this.b;
        vy3 j2 = this.a.j(-Float.intBitsToFloat((int) (((qc3) w83Var.getValue()).a >> 32)), -Float.intBitsToFloat((int) (((qc3) w83Var.getValue()).a & 4294967295L)));
        float f = j2.d;
        int W = b33.W(Float.intBitsToFloat((int) (j2.c() >> 32)) - (min / 2.0f));
        int h = (od0.h(j) - d0) - min;
        if (h < d0) {
            h = d0;
        }
        int y = b33.y(W, d0, h);
        int d02 = k33Var.d0(2.0f);
        Boolean valueOf = Boolean.valueOf(((((float) od0.g(j)) - f) - ((float) d02)) - ((float) d0) >= ((float) e.p));
        w83 w83Var2 = this.c;
        w83Var2.setValue(valueOf);
        this.d.i(Float.intBitsToFloat((int) (j2.c() >> 32)) - y);
        return k33Var.z0(od0.h(j), od0.g(j), t31.o, new wm1(e, y, ((Boolean) w83Var2.getValue()).booleanValue() ? b33.W(f) + d02 : (b33.W(j2.b) - d02) - e.p, (byte) 0));
    }
}
