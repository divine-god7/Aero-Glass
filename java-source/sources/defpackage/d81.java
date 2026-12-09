package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class d81 extends f53 implements xk2 {
    public mw0 C;
    public float D;

    @Override // defpackage.xk2
    public final j33 e(k33 k33Var, d33 d33Var, long j) {
        int j2;
        int h;
        int i;
        int i2;
        if (!od0.d(j) || this.C == mw0.o) {
            j2 = od0.j(j);
            h = od0.h(j);
        } else {
            int round = Math.round(od0.h(j) * this.D);
            int j3 = od0.j(j);
            j2 = od0.h(j);
            if (round < j3) {
                round = j3;
            }
            if (round <= j2) {
                j2 = round;
            }
            h = j2;
        }
        if (!od0.c(j) || this.C == mw0.p) {
            int i3 = od0.i(j);
            int g = od0.g(j);
            i = i3;
            i2 = g;
        } else {
            int round2 = Math.round(od0.g(j) * this.D);
            int i4 = od0.i(j);
            i = od0.g(j);
            if (round2 < i4) {
                round2 = i4;
            }
            if (round2 <= i) {
                i = round2;
            }
            i2 = i;
        }
        ar3 e = d33Var.e(pd0.a(j2, h, i, i2));
        return k33Var.z0(e.o, e.p, t31.o, new f6(e, (byte) 2));
    }
}
