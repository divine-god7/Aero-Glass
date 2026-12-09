package defpackage;

import android.os.Trace;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class bp2 implements q84 {
    public static final f44 y = ux5.w(new se0(27), new qf2((byte) 23));
    public final cq0 a;
    public boolean b;
    public vo2 c;
    public boolean d;
    public final sm2 e;
    public final tm3 f;
    public final u73 g;
    public float h;
    public boolean i;
    public final pq0 j;
    public final boolean k;
    public gl2 l;
    public final wm2 m;
    public final aw n;
    public final fi o;
    public final j00 p;
    public final eo2 q;
    public final qs1 r;
    public final bo2 s;
    public final w83 t;
    public final tm3 u;
    public final tm3 v;
    public final w83 w;
    public final c23 x;

    public bp2(int i, int i2) {
        cq0 cq0Var = new cq0();
        cq0Var.a = -1;
        cq0Var.c = -1;
        this.a = cq0Var;
        this.e = new sm2(i, i2, (byte) 1);
        this.f = new tm3(dp2.a, c53.y);
        this.g = new u73();
        this.j = new pq0(new iz1(this, (byte) 13));
        this.k = true;
        this.m = new wm2(this, (byte) 1);
        this.n = new aw();
        this.o = new fi((byte) 1);
        this.p = new j00((byte) 1);
        this.q = new eo2(new y5(this, i));
        this.r = new qs1(this);
        this.s = new bo2();
        this.t = ux5.k();
        Boolean bool = Boolean.FALSE;
        this.u = ux5.x(bool);
        this.v = ux5.x(bool);
        this.w = ux5.k();
        this.x = new c23((byte) 13);
    }

    public static Object j(bp2 bp2Var, int i, rq4 rq4Var) {
        bp2Var.getClass();
        Object d = bp2Var.d(b93.o, new eh2(bp2Var, i, null, (byte) 2), rq4Var);
        return d == bi0.o ? d : t45.a;
    }

    @Override // defpackage.q84
    public final boolean a() {
        return ((Boolean) this.v.getValue()).booleanValue();
    }

    @Override // defpackage.q84
    public final boolean b() {
        return this.j.b();
    }

    @Override // defpackage.q84
    public final boolean c() {
        return ((Boolean) this.u.getValue()).booleanValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0067, code lost:
    
        if (r6.j.d(r7, r8, r0) != r5) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0069, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0058, code lost:
    
        if (r6.n.j(r0) == r5) goto L23;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // defpackage.q84
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(defpackage.b93 r7, defpackage.pg1 r8, defpackage.pe0 r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof defpackage.ap2
            if (r0 == 0) goto L13
            r0 = r9
            ap2 r0 = (defpackage.ap2) r0
            int r1 = r0.v
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.v = r1
            goto L18
        L13:
            ap2 r0 = new ap2
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.t
            int r1 = r0.v
            r2 = 0
            r3 = 2
            r4 = 1
            bi0 r5 = defpackage.bi0.o
            if (r1 == 0) goto L3c
            if (r1 == r4) goto L31
            if (r1 != r3) goto L2b
            defpackage.u42.R(r9)
            goto L6a
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r6)
            return r2
        L31:
            rq4 r7 = r0.s
            r8 = r7
            pg1 r8 = (defpackage.pg1) r8
            b93 r7 = r0.r
            defpackage.u42.R(r9)
            goto L5b
        L3c:
            defpackage.u42.R(r9)
            tm3 r9 = r6.f
            java.lang.Object r9 = r9.getValue()
            vo2 r1 = defpackage.dp2.a
            if (r9 != r1) goto L5b
            r0.r = r7
            r9 = r8
            rq4 r9 = (defpackage.rq4) r9
            r0.s = r9
            r0.v = r4
            aw r9 = r6.n
            java.lang.Object r9 = r9.j(r0)
            if (r9 != r5) goto L5b
            goto L69
        L5b:
            r0.r = r2
            r0.s = r2
            r0.v = r3
            pq0 r6 = r6.j
            java.lang.Object r6 = r6.d(r7, r8, r0)
            if (r6 != r5) goto L6a
        L69:
            return r5
        L6a:
            t45 r6 = defpackage.t45.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bp2.d(b93, pg1, pe0):java.lang.Object");
    }

    @Override // defpackage.q84
    public final float e(float f) {
        return this.j.e(f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object, t45] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(int r6, defpackage.pe0 r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof defpackage.zo2
            if (r0 == 0) goto L13
            r0 = r7
            zo2 r0 = (defpackage.zo2) r0
            int r1 = r0.t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.t = r1
            goto L18
        L13:
            zo2 r0 = new zo2
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.r
            int r1 = r0.t
            r2 = 0
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L2f
            if (r1 != r4) goto L29
            defpackage.u42.R(r7)     // Catch: java.lang.Throwable -> L27
            goto L46
        L27:
            r6 = move-exception
            goto L4b
        L29:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r5)
            return r2
        L2f:
            defpackage.u42.R(r7)
            r5.i = r4     // Catch: java.lang.Throwable -> L27
            mm r7 = new mm     // Catch: java.lang.Throwable -> L27
            r7.<init>(r5, r6, r2)     // Catch: java.lang.Throwable -> L27
            r0.t = r4     // Catch: java.lang.Throwable -> L27
            b93 r6 = defpackage.b93.o     // Catch: java.lang.Throwable -> L27
            java.lang.Object r6 = r5.d(r6, r7, r0)     // Catch: java.lang.Throwable -> L27
            bi0 r7 = defpackage.bi0.o
            if (r6 != r7) goto L46
            return r7
        L46:
            r5.i = r3
            t45 r5 = defpackage.t45.a
            return r5
        L4b:
            r5.i = r3
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bp2.f(int, pe0):java.lang.Object");
    }

    public final void g(vo2 vo2Var, boolean z, boolean z2) {
        float f;
        long j;
        List list = vo2Var.l;
        int i = vo2Var.o;
        int i2 = vo2Var.b;
        wo2 wo2Var = vo2Var.a;
        this.q.e = list.size();
        c23 c23Var = this.x;
        sm2 sm2Var = this.e;
        if (!z && this.b) {
            this.c = vo2Var;
            xi4 x = x92.x();
            bg1 e = x != null ? x.e() : null;
            xi4 I = x92.I(x);
            try {
                if (!(((Number) ((gg) c23Var.q).p.getValue()).floatValue() == 0.0f) && wo2Var != null && wo2Var.a == sm2Var.b.h() && i2 == sm2Var.c.h()) {
                    c23Var.C();
                }
                return;
            } finally {
                x92.Z(x, I, e);
            }
        }
        if (z) {
            this.b = true;
        }
        this.v.setValue(Boolean.valueOf(((wo2Var != null ? wo2Var.a : 0) == 0 && i2 == 0) ? false : true));
        this.u.setValue(Boolean.valueOf(vo2Var.c));
        this.h -= vo2Var.d;
        this.f.setValue(vo2Var);
        if (z2) {
            sm2Var.getClass();
            if (i2 < 0.0f) {
                k72.c("scrollOffset should be non-negative");
            }
            sm2Var.c.i(i2);
        } else {
            wo2 wo2Var2 = (wo2) v70.w0(list);
            wo2 wo2Var3 = (wo2) v70.D0(list);
            if (wo2Var2 != null) {
                f = 0.0f;
                j = wo2Var2.a;
            } else {
                f = 0.0f;
                j = -1;
            }
            Trace.setCounter("firstVisibleItem:index", j);
            Trace.setCounter("lastVisibleItem:index", wo2Var3 != null ? wo2Var3.a : -1L);
            sm2Var.getClass();
            sm2Var.e = wo2Var != null ? wo2Var.g : null;
            if (sm2Var.d || i > 0) {
                sm2Var.d = true;
                if (i2 < f) {
                    k72.c("scrollOffset should be non-negative");
                }
                sm2Var.a(wo2Var != null ? wo2Var.a : 0, i2);
            }
            if (this.k) {
                cq0 cq0Var = this.a;
                int i3 = cq0Var.a;
                boolean z3 = cq0Var.b;
                if (i3 != -1 && !list.isEmpty() && i3 != cq0.a(vo2Var, z3)) {
                    cq0Var.a = -1;
                    do2 do2Var = (do2) cq0Var.e;
                    if (do2Var != null) {
                        do2Var.cancel();
                    }
                    cq0Var.e = null;
                }
                int i4 = cq0Var.c;
                if (i4 != -1 && cq0Var.d != f && i4 != i && !list.isEmpty()) {
                    int a = cq0.a(vo2Var, cq0Var.d < f);
                    if (a >= 0 && a < i) {
                        cq0Var.a = a;
                        cq0Var.e = qs1.o(this.r, a);
                    }
                }
                cq0Var.c = i;
            }
        }
        if (z) {
            c23Var.E(vo2Var.f, vo2Var.i, vo2Var.h);
        }
    }

    public final vo2 h() {
        return (vo2) this.f.getValue();
    }

    public final void i(float f, vo2 vo2Var) {
        do2 do2Var;
        do2 do2Var2;
        if (this.k) {
            boolean isEmpty = vo2Var.l.isEmpty();
            cq0 cq0Var = this.a;
            if (!isEmpty) {
                boolean z = f < 0.0f;
                int a = cq0.a(vo2Var, z);
                if (a >= 0 && a < vo2Var.o) {
                    if (a != cq0Var.a) {
                        if (cq0Var.b != z) {
                            cq0Var.a = -1;
                            do2 do2Var3 = (do2) cq0Var.e;
                            if (do2Var3 != null) {
                                do2Var3.cancel();
                            }
                            cq0Var.e = null;
                        }
                        cq0Var.b = z;
                        cq0Var.a = a;
                        cq0Var.e = qs1.o(this.r, a);
                    }
                    List list = vo2Var.l;
                    if (z) {
                        wo2 wo2Var = (wo2) v70.C0(list);
                        if (((wo2Var.j + wo2Var.k) + vo2Var.r) - vo2Var.n < (-f) && (do2Var2 = (do2) cq0Var.e) != null) {
                            do2Var2.a();
                        }
                    } else if (vo2Var.m - ((wo2) v70.v0(list)).j < f && (do2Var = (do2) cq0Var.e) != null) {
                        do2Var.a();
                    }
                }
            }
            cq0Var.d = f;
        }
    }

    public final void k(int i) {
        sm2 sm2Var = this.e;
        if (sm2Var.b.h() != i || sm2Var.c.h() != 0) {
            fi fiVar = this.o;
            fiVar.g();
            fiVar.c = null;
        }
        sm2Var.a(i, 0);
        sm2Var.e = null;
        gl2 gl2Var = this.l;
        if (gl2Var != null) {
            gl2Var.k();
        }
    }
}
