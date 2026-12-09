package defpackage;

import defpackage.e0;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class k extends wb1 implements Runnable {
    public static final /* synthetic */ int w = 0;
    public bt2 t;
    public Class u;
    public Object v;

    public k(bt2 bt2Var, Class cls, Object obj) {
        this.t = bt2Var;
        this.u = cls;
        this.v = obj;
    }

    @Override // defpackage.e0
    public final void m() {
        bt2 bt2Var = this.t;
        if ((bt2Var != null) & (this.valueField instanceof e0.a)) {
            bt2Var.cancel(x());
        }
        this.t = null;
        this.u = null;
        this.v = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0074  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r8 = this;
            bt2 r0 = r8.t
            java.lang.Class r1 = r8.u
            java.lang.Object r2 = r8.v
            r3 = 0
            r4 = 1
            if (r0 != 0) goto Lc
            r5 = r4
            goto Ld
        Lc:
            r5 = r3
        Ld:
            if (r1 != 0) goto L11
            r6 = r4
            goto L12
        L11:
            r6 = r3
        L12:
            r5 = r5 | r6
            if (r2 != 0) goto L16
            r3 = r4
        L16:
            r3 = r3 | r5
            if (r3 != 0) goto La4
            java.lang.Object r3 = r8.valueField
            boolean r3 = r3 instanceof e0.a
            if (r3 == 0) goto L21
            goto La4
        L21:
            r3 = 0
            r8.t = r3
            boolean r4 = r0 instanceof defpackage.l92     // Catch: java.lang.Throwable -> L30 java.util.concurrent.ExecutionException -> L32
            if (r4 == 0) goto L34
            r4 = r0
            l92 r4 = (defpackage.l92) r4     // Catch: java.lang.Throwable -> L30 java.util.concurrent.ExecutionException -> L32
            java.lang.Throwable r4 = r4.b()     // Catch: java.lang.Throwable -> L30 java.util.concurrent.ExecutionException -> L32
            goto L35
        L30:
            r4 = move-exception
            goto L3c
        L32:
            r4 = move-exception
            goto L3e
        L34:
            r4 = r3
        L35:
            if (r4 != 0) goto L3c
            java.lang.Object r5 = defpackage.ny6.a(r0)     // Catch: java.lang.Throwable -> L30 java.util.concurrent.ExecutionException -> L32
            goto L6e
        L3c:
            r5 = r3
            goto L6e
        L3e:
            java.lang.Throwable r5 = r4.getCause()
            if (r5 != 0) goto L6c
            java.lang.NullPointerException r5 = new java.lang.NullPointerException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Future type "
            r6.<init>(r7)
            java.lang.Class r7 = r0.getClass()
            r6.append(r7)
            java.lang.String r7 = " threw "
            r6.append(r7)
            java.lang.Class r4 = r4.getClass()
            r6.append(r4)
            java.lang.String r4 = " without a cause"
            r6.append(r4)
            java.lang.String r4 = r6.toString()
            r5.<init>(r4)
        L6c:
            r4 = r5
            goto L3c
        L6e:
            if (r4 != 0) goto L74
            r8.u(r5)
            return
        L74:
            boolean r1 = r1.isInstance(r4)
            if (r1 != 0) goto L7e
            r8.w(r0)
            return
        L7e:
            java.lang.Object r0 = r8.y(r2, r4)     // Catch: java.lang.Throwable -> L8a
            r8.u = r3
            r8.v = r3
            r8.z(r0)
            return
        L8a:
            r0 = move-exception
            boolean r1 = r0 instanceof java.lang.InterruptedException     // Catch: java.lang.Throwable -> L9e
            if (r1 == 0) goto L96
            java.lang.Thread r1 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L9e
            r1.interrupt()     // Catch: java.lang.Throwable -> L9e
        L96:
            r8.v(r0)     // Catch: java.lang.Throwable -> L9e
            r8.u = r3
            r8.v = r3
            return
        L9e:
            r0 = move-exception
            r8.u = r3
            r8.v = r3
            throw r0
        La4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k.run():void");
    }

    @Override // defpackage.e0
    public final String t() {
        String str;
        bt2 bt2Var = this.t;
        Class cls = this.u;
        Object obj = this.v;
        String t = super.t();
        if (bt2Var != null) {
            str = "inputFuture=[" + bt2Var + "], ";
        } else {
            str = "";
        }
        if (cls == null || obj == null) {
            if (t != null) {
                return str.concat(t);
            }
            return null;
        }
        return str + "exceptionType=[" + cls + "], fallback=[" + obj + "]";
    }

    public Object y(Object obj, Throwable th) {
        iq iqVar = (iq) obj;
        bt2 apply = iqVar.apply(th);
        uy5.e(apply, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", iqVar);
        return apply;
    }

    public void z(Object obj) {
        w((bt2) obj);
    }
}
