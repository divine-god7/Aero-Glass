package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class nh4 implements e92 {
    public final m93 a = new m93();
    public final n13 b = new n13((byte) 2);
    public final po0 c = new po0(new mh4(2, null), (byte) 3);

    public nh4(String str) {
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x005d, code lost:
    
        if (r8 != r5) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005f, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0050, code lost:
    
        if (r8 == r5) goto L25;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Type inference failed for: r6v0, types: [nh4] */
    /* JADX WARN: Type inference failed for: r6v1, types: [k93] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v4, types: [k93] */
    /* JADX WARN: Type inference failed for: r6v9 */
    @Override // defpackage.e92
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.bg1 r7, defpackage.pe0 r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof defpackage.kh4
            if (r0 == 0) goto L13
            r0 = r8
            kh4 r0 = (defpackage.kh4) r0
            int r1 = r0.v
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.v = r1
            goto L18
        L13:
            kh4 r0 = new kh4
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.t
            int r1 = r0.v
            r2 = 2
            r3 = 1
            r4 = 0
            bi0 r5 = defpackage.bi0.o
            if (r1 == 0) goto L41
            if (r1 == r3) goto L37
            if (r1 != r2) goto L31
            java.lang.Object r6 = r0.r
            k93 r6 = (defpackage.k93) r6
            defpackage.u42.R(r8)     // Catch: java.lang.Throwable -> L2f
            goto L60
        L2f:
            r7 = move-exception
            goto L64
        L31:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r6)
            return r4
        L37:
            m93 r6 = r0.s
            java.lang.Object r7 = r0.r
            bg1 r7 = (defpackage.bg1) r7
            defpackage.u42.R(r8)
            goto L53
        L41:
            defpackage.u42.R(r8)
            r0.r = r7
            m93 r6 = r6.a
            r0.s = r6
            r0.v = r3
            java.lang.Object r8 = r6.b(r0)
            if (r8 != r5) goto L53
            goto L5f
        L53:
            r0.r = r6     // Catch: java.lang.Throwable -> L2f
            r0.s = r4     // Catch: java.lang.Throwable -> L2f
            r0.v = r2     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r8 = r7.k(r0)     // Catch: java.lang.Throwable -> L2f
            if (r8 != r5) goto L60
        L5f:
            return r5
        L60:
            r6.e(r4)
            return r8
        L64:
            r6.e(r4)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nh4.a(bg1, pe0):java.lang.Object");
    }

    @Override // defpackage.e92
    public final Object b(pe0 pe0Var) {
        return new Integer(((AtomicInteger) this.b.o).get());
    }

    @Override // defpackage.e92
    public final Object c(dp0 dp0Var) {
        return new Integer(((AtomicInteger) this.b.o).incrementAndGet());
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    @Override // defpackage.e92
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(defpackage.pg1 r6, defpackage.pe0 r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof defpackage.lh4
            if (r0 == 0) goto L13
            r0 = r7
            lh4 r0 = (defpackage.lh4) r0
            int r1 = r0.v
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.v = r1
            goto L18
        L13:
            lh4 r0 = new lh4
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.t
            int r1 = r0.v
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2c
            boolean r5 = r0.s
            m93 r6 = r0.r
            defpackage.u42.R(r7)     // Catch: java.lang.Throwable -> L2a
            goto L52
        L2a:
            r7 = move-exception
            goto L5d
        L2c:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r5)
            return r3
        L32:
            defpackage.u42.R(r7)
            m93 r5 = r5.a
            boolean r7 = r5.f()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r7)     // Catch: java.lang.Throwable -> L58
            r0.r = r5     // Catch: java.lang.Throwable -> L58
            r0.s = r7     // Catch: java.lang.Throwable -> L58
            r0.v = r2     // Catch: java.lang.Throwable -> L58
            java.lang.Object r6 = r6.f(r1, r0)     // Catch: java.lang.Throwable -> L58
            bi0 r0 = defpackage.bi0.o
            if (r6 != r0) goto L4e
            return r0
        L4e:
            r4 = r6
            r6 = r5
            r5 = r7
            r7 = r4
        L52:
            if (r5 == 0) goto L57
            r6.e(r3)
        L57:
            return r7
        L58:
            r6 = move-exception
            r4 = r6
            r6 = r5
            r5 = r7
            r7 = r4
        L5d:
            if (r5 == 0) goto L62
            r6.e(r3)
        L62:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nh4.d(pg1, pe0):java.lang.Object");
    }

    @Override // defpackage.e92
    public final ha1 e() {
        return this.c;
    }
}
