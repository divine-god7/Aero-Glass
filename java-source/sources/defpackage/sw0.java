package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class sw0 extends ks4 {
    public int q;

    public sw0(int i) {
        super(false, 0L);
        this.q = i;
    }

    public abstract ne0 c();

    public Throwable e(Object obj) {
        t90 t90Var = obj instanceof t90 ? (t90) obj : null;
        if (t90Var != null) {
            return t90Var.a;
        }
        return null;
    }

    public final void j(Throwable th) {
        b33.J(c().g(), new ei0("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public Object k() {
        return cq.a.getObjectVolatile(this, x30.w);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0040, code lost:
    
        r4 = (defpackage.yb2) r5.q(defpackage.c53.x);
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r11 = this;
            ne0 r0 = r11.c()     // Catch: java.lang.Throwable -> L1f defpackage.pw0 -> L22
            r0.getClass()     // Catch: java.lang.Throwable -> L1f defpackage.pw0 -> L22
            qw0 r0 = (defpackage.qw0) r0     // Catch: java.lang.Throwable -> L1f defpackage.pw0 -> L22
            pe0 r1 = r0.s     // Catch: java.lang.Throwable -> L1f defpackage.pw0 -> L22
            java.lang.Object r0 = r0.u     // Catch: java.lang.Throwable -> L1f defpackage.pw0 -> L22
            rh0 r2 = r1.g()     // Catch: java.lang.Throwable -> L1f defpackage.pw0 -> L22
            java.lang.Object r0 = defpackage.u42.W(r2, r0)     // Catch: java.lang.Throwable -> L1f defpackage.pw0 -> L22
            m04 r3 = defpackage.u42.o     // Catch: java.lang.Throwable -> L1f defpackage.pw0 -> L22
            r4 = 0
            if (r0 == r3) goto L25
            n45 r3 = defpackage.x92.k0(r1, r2, r0)     // Catch: java.lang.Throwable -> L1f defpackage.pw0 -> L22
            goto L26
        L1f:
            r0 = move-exception
            goto L8c
        L22:
            r0 = move-exception
            goto L90
        L25:
            r3 = r4
        L26:
            rh0 r5 = r1.g()     // Catch: java.lang.Throwable -> L49
            java.lang.Object r6 = r11.k()     // Catch: java.lang.Throwable -> L49
            java.lang.Throwable r7 = r11.e(r6)     // Catch: java.lang.Throwable -> L49
            if (r7 != 0) goto L4b
            int r8 = r11.q     // Catch: java.lang.Throwable -> L49
            r9 = 1
            if (r8 == r9) goto L3e
            r10 = 2
            if (r8 != r10) goto L3d
            goto L3e
        L3d:
            r9 = 0
        L3e:
            if (r9 == 0) goto L4b
            c53 r4 = defpackage.c53.x     // Catch: java.lang.Throwable -> L49
            ph0 r4 = r5.q(r4)     // Catch: java.lang.Throwable -> L49
            yb2 r4 = (defpackage.yb2) r4     // Catch: java.lang.Throwable -> L49
            goto L4b
        L49:
            r1 = move-exception
            goto L80
        L4b:
            if (r4 == 0) goto L62
            boolean r5 = r4.b()     // Catch: java.lang.Throwable -> L49
            if (r5 != 0) goto L62
            java.util.concurrent.CancellationException r4 = r4.s()     // Catch: java.lang.Throwable -> L49
            r11.b(r4)     // Catch: java.lang.Throwable -> L49
            k24 r4 = defpackage.u42.n(r4)     // Catch: java.lang.Throwable -> L49
            r1.h(r4)     // Catch: java.lang.Throwable -> L49
            goto L74
        L62:
            if (r7 == 0) goto L6d
            k24 r4 = new k24     // Catch: java.lang.Throwable -> L49
            r4.<init>(r7)     // Catch: java.lang.Throwable -> L49
            r1.h(r4)     // Catch: java.lang.Throwable -> L49
            goto L74
        L6d:
            java.lang.Object r4 = r11.f(r6)     // Catch: java.lang.Throwable -> L49
            r1.h(r4)     // Catch: java.lang.Throwable -> L49
        L74:
            if (r3 == 0) goto L7c
            boolean r1 = r3.n0()     // Catch: java.lang.Throwable -> L1f defpackage.pw0 -> L22
            if (r1 == 0) goto L9d
        L7c:
            defpackage.u42.L(r2, r0)     // Catch: java.lang.Throwable -> L1f defpackage.pw0 -> L22
            return
        L80:
            if (r3 == 0) goto L88
            boolean r3 = r3.n0()     // Catch: java.lang.Throwable -> L1f defpackage.pw0 -> L22
            if (r3 == 0) goto L8b
        L88:
            defpackage.u42.L(r2, r0)     // Catch: java.lang.Throwable -> L1f defpackage.pw0 -> L22
        L8b:
            throw r1     // Catch: java.lang.Throwable -> L1f defpackage.pw0 -> L22
        L8c:
            r11.j(r0)
            goto L9d
        L90:
            ne0 r11 = r11.c()
            rh0 r11 = r11.g()
            java.lang.Throwable r0 = r0.o
            defpackage.b33.J(r11, r0)
        L9d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sw0.run():void");
    }

    public void b(CancellationException cancellationException) {
    }

    public Object f(Object obj) {
        return obj;
    }
}
