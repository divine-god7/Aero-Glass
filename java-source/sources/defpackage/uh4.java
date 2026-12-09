package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class uh4 extends f53 implements xk2 {
    public float C;
    public float D;
    public float E;
    public float F;
    public boolean G;

    @Override // defpackage.xk2
    public final int K(u03 u03Var, d33 d33Var, int i) {
        long e1 = e1(u03Var);
        if (od0.e(e1)) {
            return od0.g(e1);
        }
        if (!this.G) {
            i = pd0.g(i, e1);
        }
        return pd0.f(d33Var.j0(i), e1);
    }

    @Override // defpackage.xk2
    public final j33 e(k33 k33Var, d33 d33Var, long j) {
        int j2;
        int h;
        int i;
        int g;
        long a;
        long e1 = e1(k33Var);
        if (this.G) {
            a = pd0.e(j, e1);
        } else {
            if (Float.isNaN(this.C)) {
                j2 = od0.j(j);
                int h2 = od0.h(e1);
                if (j2 > h2) {
                    j2 = h2;
                }
            } else {
                j2 = od0.j(e1);
            }
            if (Float.isNaN(this.E)) {
                h = od0.h(j);
                int j3 = od0.j(e1);
                if (h < j3) {
                    h = j3;
                }
            } else {
                h = od0.h(e1);
            }
            if (Float.isNaN(this.D)) {
                i = od0.i(j);
                int g2 = od0.g(e1);
                if (i > g2) {
                    i = g2;
                }
            } else {
                i = od0.i(e1);
            }
            if (Float.isNaN(this.F)) {
                g = od0.g(j);
                int i2 = od0.i(e1);
                if (g < i2) {
                    g = i2;
                }
            } else {
                g = od0.g(e1);
            }
            a = pd0.a(j2, h, i, g);
        }
        ar3 e = d33Var.e(a);
        return k33Var.z0(e.o, e.p, t31.o, new f6(e, (byte) 6));
    }

    @Override // defpackage.xk2
    public final int e0(u03 u03Var, d33 d33Var, int i) {
        long e1 = e1(u03Var);
        if (od0.f(e1)) {
            return od0.h(e1);
        }
        if (!this.G) {
            i = pd0.f(i, e1);
        }
        return pd0.g(d33Var.V(i), e1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x003e, code lost:
    
        if (r4 != Integer.MAX_VALUE) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long e1(defpackage.k33 r7) {
        /*
            r6 = this;
            float r0 = r6.E
            boolean r0 = java.lang.Float.isNaN(r0)
            r1 = 2147483647(0x7fffffff, float:NaN)
            r2 = 0
            if (r0 != 0) goto L16
            float r0 = r6.E
            int r0 = r7.d0(r0)
            if (r0 >= 0) goto L17
            r0 = r2
            goto L17
        L16:
            r0 = r1
        L17:
            float r3 = r6.F
            boolean r3 = java.lang.Float.isNaN(r3)
            if (r3 != 0) goto L29
            float r3 = r6.F
            int r3 = r7.d0(r3)
            if (r3 >= 0) goto L2a
            r3 = r2
            goto L2a
        L29:
            r3 = r1
        L2a:
            float r4 = r6.C
            boolean r4 = java.lang.Float.isNaN(r4)
            if (r4 != 0) goto L41
            float r4 = r6.C
            int r4 = r7.d0(r4)
            if (r4 >= 0) goto L3b
            r4 = r2
        L3b:
            if (r4 <= r0) goto L3e
            r4 = r0
        L3e:
            if (r4 == r1) goto L41
            goto L42
        L41:
            r4 = r2
        L42:
            float r5 = r6.D
            boolean r5 = java.lang.Float.isNaN(r5)
            if (r5 != 0) goto L59
            float r6 = r6.D
            int r6 = r7.d0(r6)
            if (r6 >= 0) goto L53
            r6 = r2
        L53:
            if (r6 <= r3) goto L56
            r6 = r3
        L56:
            if (r6 == r1) goto L59
            r2 = r6
        L59:
            long r6 = defpackage.pd0.a(r4, r0, r2, r3)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uh4.e1(k33):long");
    }

    @Override // defpackage.xk2
    public final int g(u03 u03Var, d33 d33Var, int i) {
        long e1 = e1(u03Var);
        if (od0.f(e1)) {
            return od0.h(e1);
        }
        if (!this.G) {
            i = pd0.f(i, e1);
        }
        return pd0.g(d33Var.g0(i), e1);
    }

    @Override // defpackage.xk2
    public final int p(u03 u03Var, d33 d33Var, int i) {
        long e1 = e1(u03Var);
        if (od0.e(e1)) {
            return od0.g(e1);
        }
        if (!this.G) {
            i = pd0.g(i, e1);
        }
        return pd0.f(d33Var.g(i), e1);
    }
}
