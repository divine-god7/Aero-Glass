package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class n72 extends cb3 {
    public static final aa r0;
    public final tr4 p0;
    public m72 q0;

    static {
        aa g = x92.g();
        int i = b80.m;
        g.e(b80.e);
        g.l(1.0f);
        g.m(1);
        r0 = g;
    }

    public n72(gl2 gl2Var) {
        super(gl2Var);
        tr4 tr4Var = new tr4();
        tr4Var.r = 0;
        this.p0 = tr4Var;
        tr4Var.v = this;
        this.q0 = gl2Var.v != null ? new m72(this) : null;
    }

    @Override // defpackage.u03
    public final int A0(i4 i4Var) {
        m72 m72Var = this.q0;
        if (m72Var != null) {
            return m72Var.A0(i4Var);
        }
        h33 h33Var = this.I.U.p;
        hl2 hl2Var = h33Var.L;
        if (!h33Var.A) {
            if (h33Var.t.d == cl2.o) {
                hl2Var.f = true;
                if (hl2Var.b) {
                    h33Var.J = true;
                    h33Var.K = true;
                }
            } else {
                hl2Var.g = true;
            }
        }
        n72 p = h33Var.p();
        boolean z = p.C;
        p.C = true;
        h33Var.r();
        p.C = z;
        Integer num = (Integer) hl2Var.i.get(i4Var);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }

    @Override // defpackage.d33
    public final int V(int i) {
        return this.I.t().v(i);
    }

    @Override // defpackage.d33
    public final ar3 e(long j) {
        x0(j);
        gl2 gl2Var = this.I;
        z83 z = gl2Var.z();
        Object[] objArr = z.o;
        int i = z.q;
        for (int i2 = 0; i2 < i; i2++) {
            ((gl2) objArr[i2]).U.p.z = el2.q;
        }
        E1(gl2Var.K.c(this, gl2Var.m(), j));
        v1();
        return this;
    }

    @Override // defpackage.cb3
    public final void f1() {
        if (this.q0 == null) {
            this.q0 = new m72(this);
        }
    }

    @Override // defpackage.d33
    public final int g(int i) {
        return this.I.t().s(i);
    }

    @Override // defpackage.d33
    public final int g0(int i) {
        return this.I.t().t(i);
    }

    @Override // defpackage.cb3
    public final w03 i1() {
        return this.q0;
    }

    @Override // defpackage.d33
    public final int j0(int i) {
        return this.I.t().u(i);
    }

    @Override // defpackage.cb3
    public final f53 k1() {
        return this.p0;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x003a  */
    @Override // defpackage.cb3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void r1(defpackage.bb3 r12, long r13, defpackage.tv1 r15, int r16, boolean r17) {
        /*
            r11 = this;
            gl2 r0 = r11.I
            boolean r1 = r12.n(r0)
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L34
            boolean r1 = r11.M1(r13)
            if (r1 == 0) goto L16
            r9 = r16
            r10 = r17
        L14:
            r3 = r2
            goto L38
        L16:
            r9 = r16
            boolean r1 = defpackage.gt3.b(r9, r2)
            if (r1 == 0) goto L36
            long r4 = r11.j1()
            float r11 = r11.c1(r13, r4)
            int r11 = java.lang.Float.floatToRawIntBits(r11)
            r1 = 2147483647(0x7fffffff, float:NaN)
            r11 = r11 & r1
            r1 = 2139095040(0x7f800000, float:Infinity)
            if (r11 >= r1) goto L36
            r10 = r3
            goto L14
        L34:
            r9 = r16
        L36:
            r10 = r17
        L38:
            if (r3 == 0) goto L7e
            int r11 = r15.q
            z83 r0 = r0.y()
            java.lang.Object[] r1 = r0.o
            int r0 = r0.q
            int r0 = r0 - r2
        L45:
            if (r0 < 0) goto L7c
            r2 = r1[r0]
            r5 = r2
            gl2 r5 = (defpackage.gl2) r5
            boolean r2 = r5.J()
            if (r2 == 0) goto L77
            r4 = r12
            r6 = r13
            r8 = r15
            r4.h(r5, r6, r8, r9, r10)
            long r2 = r15.b()
            float r6 = defpackage.fu6.b(r2)
            r7 = 0
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r6 >= 0) goto L77
            boolean r6 = defpackage.fu6.d(r2)
            if (r6 == 0) goto L77
            boolean r2 = defpackage.fu6.c(r2)
            if (r2 != 0) goto L77
            boolean r2 = r12.m(r15, r5)
            if (r2 == 0) goto L7c
        L77:
            int r0 = r0 + (-1)
            r9 = r16
            goto L45
        L7c:
            r15.q = r11
        L7e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n72.r1(bb3, long, tv1, int, boolean):void");
    }

    @Override // defpackage.ar3
    public final void u0(long j, float f, bg1 bg1Var) {
        B1(j, f, bg1Var);
        if (this.B) {
            return;
        }
        this.I.U.p.J0();
    }
}
