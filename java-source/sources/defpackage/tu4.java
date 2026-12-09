package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class tu4 {
    public boolean A;
    public final o45 a;
    public vp2 d;
    public zf1 f;
    public b70 g;
    public ai0 h;
    public rr3 i;
    public vu1 j;
    public qc1 k;
    public final tm3 l;
    public final tm3 m;
    public long n;
    public aw4 o;
    public long p;
    public final tm3 q;
    public final tm3 r;
    public int s;
    public bv4 t;
    public h77 u;
    public aw4 v;
    public final tm3 w;
    public final q72 x;
    public final ru4 y;
    public final h77 z;
    public kx3 b = mh6.a;
    public bg1 c = new c84(28);
    public final tm3 e = ux5.x(new bv4(7, 0, (String) null));

    public tu4(o45 o45Var) {
        this.a = o45Var;
        Boolean bool = Boolean.TRUE;
        this.l = ux5.x(bool);
        this.m = ux5.x(bool);
        this.n = 0L;
        this.p = 0L;
        this.q = ux5.x(null);
        this.r = ux5.x(null);
        this.s = -1;
        this.t = new bv4(7, 0L, (String) null);
        this.w = ux5.x(Boolean.FALSE);
        q72 q72Var = new q72((byte) 25);
        q72Var.q = x05.o;
        this.x = q72Var;
        this.y = new ru4(this);
        this.z = new h77(this);
    }

    public static bv4 b(rg rgVar, long j) {
        return new bv4(rgVar, j, (aw4) null);
    }

    public final zm4 a(boolean z) {
        ai0 ai0Var = this.h;
        ne0 ne0Var = null;
        if (ai0Var != null) {
            return kp0.M(ai0Var, null, new rs2(this, z, ne0Var, (byte) 2), 1);
        }
        return null;
    }

    public final void c() {
        ai0 ai0Var = this.h;
        if (ai0Var != null) {
            kp0.M(ai0Var, null, new ej((Object) this, (ne0) null, (byte) 18), 1);
        }
    }

    public final void d(qc3 qc3Var) {
        int e;
        if (!aw4.c(l().b)) {
            vp2 vp2Var = this.d;
            rv4 d = vp2Var != null ? vp2Var.d() : null;
            if (qc3Var == null || d == null) {
                e = aw4.e(l().b);
            } else {
                kx3 kx3Var = this.b;
                e = d.b(true, qc3Var.a);
                kx3Var.b(e);
            }
            bv4 a = bv4.a(l(), null, im4.a(e, e), 5);
            this.c.k(a);
            this.v = new aw4(a.b);
        }
        r((qc3Var == null || l().a.p.length() <= 0) ? nu1.o : nu1.q);
        u(false);
    }

    public final void e(boolean z) {
        qc1 qc1Var;
        vp2 vp2Var = this.d;
        if (vp2Var != null && !vp2Var.b() && (qc1Var = this.k) != null) {
            qc1.b(qc1Var);
        }
        this.t = l();
        u(z);
        r(nu1.p);
    }

    public final dm3 f() {
        String str;
        aw4 aw4Var;
        rg k = k();
        if (k == null || (str = k.p) == null || (aw4Var = this.v) == null) {
            return null;
        }
        long j = aw4Var.a;
        int i = (int) (j >> 32);
        this.b.a(i);
        int i2 = (int) (j & 4294967295L);
        this.b.a(i2);
        return new dm3(str, new aw4(im4.a(i, i2)));
    }

    public final qc3 g() {
        return (qc3) this.r.getValue();
    }

    public final boolean h() {
        return ((Boolean) this.l.getValue()).booleanValue();
    }

    public final boolean i() {
        return ((Boolean) this.m.getValue()).booleanValue();
    }

    public final long j(boolean z) {
        rv4 d;
        long j;
        vp2 vp2Var = this.d;
        if (vp2Var == null || (d = vp2Var.d()) == null) {
            return 9205357640488583168L;
        }
        qv4 qv4Var = d.a;
        r63 r63Var = qv4Var.b;
        rg k = k();
        if (k == null) {
            return 9205357640488583168L;
        }
        if (!x92.j(k.p, qv4Var.a.a.p)) {
            return 9205357640488583168L;
        }
        bv4 l = l();
        if (z) {
            long j2 = l.b;
            int i = aw4.c;
            j = j2 >> 32;
        } else {
            long j3 = l.b;
            int i2 = aw4.c;
            j = j3 & 4294967295L;
        }
        int i3 = (int) j;
        this.b.a(i3);
        boolean g = aw4.g(l().b);
        long j4 = qv4Var.c;
        if (r63Var.d(i3) >= r63Var.f) {
            return 9205357640488583168L;
        }
        boolean z2 = qv4Var.a(((!z || g) && (z || !g)) ? Math.max(i3 + (-1), 0) : i3) == qv4Var.i(i3);
        r63Var.l(i3);
        int length = ((rg) r63Var.a.b).p.length();
        ArrayList arrayList = r63Var.h;
        hm3 hm3Var = (hm3) arrayList.get(i3 == length ? w70.G(arrayList) : ec.a(i3, arrayList));
        ca caVar = hm3Var.a;
        int d2 = hm3Var.d(i3);
        ov4 ov4Var = caVar.d;
        return (Float.floatToRawIntBits(b33.x(r63Var.b(r8), 0.0f, (int) (j4 & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits(b33.x(z2 ? ov4Var.i(d2, false) : ov4Var.j(d2, false), 0.0f, (int) (j4 >> 32))) << 32);
    }

    public final rg k() {
        vp2 vp2Var = this.d;
        if (vp2Var != null) {
            return vp2Var.a.a;
        }
        return null;
    }

    public final bv4 l() {
        return (bv4) this.e.getValue();
    }

    public final void m() {
        zm4 zm4Var;
        xt4 xt4Var = (xt4) this.x.p;
        if (xt4Var == null || (zm4Var = xt4Var.I) == null) {
            return;
        }
        zm4Var.e(null);
        xt4Var.I = null;
    }

    public final void n(aw4 aw4Var) {
        rg k;
        String str;
        ai0 ai0Var;
        if (aw4Var == null) {
            return;
        }
        long j = aw4Var.a;
        rr3 rr3Var = this.i;
        if (rr3Var == null || (k = k()) == null || (str = k.p) == null) {
            return;
        }
        kx3 kx3Var = this.b;
        int i = (int) (j >> 32);
        kx3Var.a(i);
        int i2 = (int) (j & 4294967295L);
        kx3Var.a(i2);
        long a = im4.a(i, i2);
        if (str.length() <= 0 || aw4.c(a) || (ai0Var = this.h) == null) {
            return;
        }
        kp0.M(ai0Var, null, new xd0(rr3Var, str, a, aw4Var, this, kx3Var, null), 3);
    }

    public final void o() {
        ai0 ai0Var = this.h;
        if (ai0Var != null) {
            kp0.M(ai0Var, null, new mu4(this, null, (byte) 1), 1);
        }
    }

    public final void p(qc3 qc3Var) {
        this.r.setValue(qc3Var);
    }

    public final void q(lu1 lu1Var) {
        this.q.setValue(lu1Var);
    }

    public final void r(nu1 nu1Var) {
        vp2 vp2Var = this.d;
        if (vp2Var != null) {
            if (vp2Var.a() == nu1Var) {
                vp2Var = null;
            }
            if (vp2Var != null) {
                vp2Var.k.setValue(nu1Var);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0027, code lost:
    
        if (((java.lang.Boolean) r4.q.getValue()).booleanValue() == false) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void s() {
        /*
            r6 = this;
            xi4 r0 = defpackage.x92.x()
            r1 = 0
            if (r0 == 0) goto Lc
            bg1 r2 = r0.e()
            goto Ld
        Lc:
            r2 = r1
        Ld:
            xi4 r3 = defpackage.x92.I(r0)
            boolean r4 = r6.i()     // Catch: java.lang.Throwable -> L6f
            if (r4 == 0) goto L71
            vp2 r4 = r6.d     // Catch: java.lang.Throwable -> L6f
            if (r4 == 0) goto L2a
            tm3 r4 = r4.q     // Catch: java.lang.Throwable -> L6f
            java.lang.Object r4 = r4.getValue()     // Catch: java.lang.Throwable -> L6f
            java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch: java.lang.Throwable -> L6f
            boolean r4 = r4.booleanValue()     // Catch: java.lang.Throwable -> L6f
            if (r4 != 0) goto L2a
            goto L71
        L2a:
            defpackage.x92.Z(r0, r3, r2)
            q72 r6 = r6.x
            java.lang.Object r0 = r6.q
            x05 r0 = (defpackage.x05) r0
            x05 r2 = defpackage.x05.o
            if (r0 == r2) goto L38
            goto L3d
        L38:
            java.lang.String r0 = "ToolbarRequester is not initialized."
            defpackage.k72.c(r0)
        L3d:
            java.lang.Object r6 = r6.p
            xt4 r6 = (defpackage.xt4) r6
            if (r6 == 0) goto L6e
            boolean r0 = r6.B
            if (r0 == 0) goto L6e
            zm4 r0 = r6.I
            r2 = 1
            if (r0 == 0) goto L53
            boolean r0 = r0.b()
            if (r0 != r2) goto L53
            goto L6e
        L53:
            t11 r0 = defpackage.st4.b
            java.lang.Object r0 = defpackage.x92.s(r6, r0)
            rt4 r0 = (defpackage.rt4) r0
            if (r0 != 0) goto L5e
            goto L6e
        L5e:
            ai0 r3 = r6.S0()
            nd r4 = new nd
            r5 = 6
            r4.<init>(r6, r0, r1, r5)
            zm4 r0 = defpackage.kp0.M(r3, r1, r4, r2)
            r6.I = r0
        L6e:
            return
        L6f:
            r6 = move-exception
            goto L75
        L71:
            defpackage.x92.Z(r0, r3, r2)
            return
        L75:
            defpackage.x92.Z(r0, r3, r2)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tu4.s():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(defpackage.pe0 r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof defpackage.su4
            if (r0 == 0) goto L13
            r0 = r5
            su4 r0 = (defpackage.su4) r0
            int r1 = r0.u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.u = r1
            goto L18
        L13:
            su4 r0 = new su4
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.s
            int r1 = r0.u
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L2e
            if (r1 != r3) goto L28
            tu4 r4 = r0.r
            defpackage.u42.R(r5)
            goto L5c
        L28:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r4)
            return r2
        L2e:
            defpackage.u42.R(r5)
            b70 r5 = r4.g
            if (r5 == 0) goto L7d
            r0.r = r4
            r0.u = r3
            boolean r0 = r5 instanceof defpackage.r5
            if (r0 == 0) goto L67
            r5 r5 = (defpackage.r5) r5
            f44 r5 = r5.a
            android.content.ClipboardManager r5 = r5.r()
            android.content.ClipDescription r5 = r5.getPrimaryClipDescription()
            if (r5 != 0) goto L4d
            r5 = 0
            goto L53
        L4d:
            java.lang.String r0 = "text/*"
            boolean r5 = r5.hasMimeType(r0)
        L53:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            bi0 r0 = defpackage.bi0.o
            if (r5 != r0) goto L5c
            return r0
        L5c:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            r5.getClass()
            tm3 r4 = r4.w
            r4.setValue(r5)
            goto L7d
        L67:
            java.lang.Class r4 = r5.getClass()
            o60 r4 = defpackage.fz3.a(r4)
            java.lang.String r4 = r4.b()
            java.lang.String r5 = "Extracting native reference is only supported from androidx.compose.ui.platform.AndroidClipboard instances but received "
            java.lang.String r4 = defpackage.nt4.c(r5, r4)
            defpackage.k64.a(r4)
            return r2
        L7d:
            t45 r4 = defpackage.t45.a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tu4.t(pe0):java.lang.Object");
    }

    public final void u(boolean z) {
        vp2 vp2Var = this.d;
        if (vp2Var != null) {
            vp2Var.l.setValue(Boolean.valueOf(z));
        }
        if (z) {
            s();
        } else {
            m();
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r8v2 h77, still in use, count: 2, list:
          (r8v2 h77) from 0x008a: MOVE (r29v1 h77) = (r8v2 h77) (LINE:139)
          (r8v2 h77) from 0x0074: MOVE (r29v3 h77) = (r8v2 h77) (LINE:117)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:91)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:57)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:447)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    public final long v(defpackage.bv4 r28, long r29, boolean r31, boolean r32, defpackage.g24 r33, boolean r34, defpackage.wu1 r35) {
        /*
            Method dump skipped, instructions count: 788
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tu4.v(bv4, long, boolean, boolean, g24, boolean, wu1):long");
    }
}
