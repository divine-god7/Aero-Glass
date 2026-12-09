package defpackage;

import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class kt3 {
    public final int a;
    public final zf1 b;
    public final ReentrantLock c = new ReentrantLock();
    public int d;
    public boolean e;
    public final id0[] f;
    public final mb4 g;
    public final rp h;

    public kt3(int i, zf1 zf1Var) {
        this.a = i;
        this.b = zf1Var;
        this.f = new id0[i];
        int i2 = nb4.a;
        this.g = new mb4(i);
        this.h = new rp(i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x005e, code lost:
    
        r8.i(r4, r0.p);
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0081 A[Catch: all -> 0x00b4, TryCatch #1 {all -> 0x00b4, blocks: (B:13:0x007d, B:15:0x0081, B:17:0x0087, B:20:0x008e, B:21:0x00a8, B:25:0x00b6, B:26:0x00bd), top: B:12:0x007d, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b6 A[Catch: all -> 0x00b4, TRY_ENTER, TryCatch #1 {all -> 0x00b4, blocks: (B:13:0x007d, B:15:0x0081, B:17:0x0087, B:20:0x008e, B:21:0x00a8, B:25:0x00b6, B:26:0x00bd), top: B:12:0x007d, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.pe0 r8) {
        /*
            r7 = this;
            mb4 r0 = r7.g
            int r1 = r0.o
            rp r2 = r7.h
            boolean r3 = r8 instanceof defpackage.it3
            if (r3 == 0) goto L19
            r3 = r8
            it3 r3 = (defpackage.it3) r3
            int r4 = r3.t
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L19
            int r4 = r4 - r5
            r3.t = r4
            goto L1e
        L19:
            it3 r3 = new it3
            r3.<init>(r7, r8)
        L1e:
            java.lang.Object r8 = r3.r
            int r4 = r3.t
            r5 = 0
            r6 = 1
            if (r4 == 0) goto L32
            if (r4 != r6) goto L2c
            defpackage.u42.R(r8)
            goto L78
        L2c:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r7)
            return r5
        L32:
            defpackage.u42.R(r8)
            r3.t = r6
        L37:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r8 = defpackage.lb4.s
            int r8 = r8.getAndDecrement(r0)
            if (r8 > r1) goto L37
            t45 r4 = defpackage.t45.a
            bi0 r6 = defpackage.bi0.o
            if (r8 <= 0) goto L46
            goto L75
        L46:
            ne0 r8 = defpackage.n63.E(r3)
            x30 r8 = defpackage.b33.I(r8)
            boolean r3 = r0.a(r8)     // Catch: java.lang.Throwable -> Lc6
            if (r3 != 0) goto L6a
        L54:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r3 = defpackage.lb4.s     // Catch: java.lang.Throwable -> Lc6
            int r3 = r3.getAndDecrement(r0)     // Catch: java.lang.Throwable -> Lc6
            if (r3 > r1) goto L54
            if (r3 <= 0) goto L64
            dj1 r1 = r0.p     // Catch: java.lang.Throwable -> Lc6
            r8.i(r4, r1)     // Catch: java.lang.Throwable -> Lc6
            goto L6a
        L64:
            boolean r3 = r0.a(r8)     // Catch: java.lang.Throwable -> Lc6
            if (r3 == 0) goto L54
        L6a:
            java.lang.Object r8 = r8.t()
            if (r8 != r6) goto L71
            goto L72
        L71:
            r8 = r4
        L72:
            if (r8 != r6) goto L75
            r4 = r8
        L75:
            if (r4 != r6) goto L78
            return r6
        L78:
            java.util.concurrent.locks.ReentrantLock r8 = r7.c     // Catch: java.lang.Throwable -> Lb2
            r8.lock()     // Catch: java.lang.Throwable -> Lb2
            boolean r1 = r7.e     // Catch: java.lang.Throwable -> Lb4
            if (r1 != 0) goto Lb6
            boolean r1 = r2.isEmpty()     // Catch: java.lang.Throwable -> Lb4
            if (r1 == 0) goto La8
            int r1 = r7.d     // Catch: java.lang.Throwable -> Lb4
            int r3 = r7.a     // Catch: java.lang.Throwable -> Lb4
            if (r1 < r3) goto L8e
            goto La8
        L8e:
            id0 r1 = new id0     // Catch: java.lang.Throwable -> Lb4
            zf1 r3 = r7.b     // Catch: java.lang.Throwable -> Lb4
            java.lang.Object r3 = r3.a()     // Catch: java.lang.Throwable -> Lb4
            b54 r3 = (defpackage.b54) r3     // Catch: java.lang.Throwable -> Lb4
            r1.<init>(r3)     // Catch: java.lang.Throwable -> Lb4
            id0[] r3 = r7.f     // Catch: java.lang.Throwable -> Lb4
            int r4 = r7.d     // Catch: java.lang.Throwable -> Lb4
            int r5 = r4 + 1
            r7.d = r5     // Catch: java.lang.Throwable -> Lb4
            r3[r4] = r1     // Catch: java.lang.Throwable -> Lb4
            r2.addLast(r1)     // Catch: java.lang.Throwable -> Lb4
        La8:
            java.lang.Object r7 = r2.removeLast()     // Catch: java.lang.Throwable -> Lb4
            id0 r7 = (defpackage.id0) r7     // Catch: java.lang.Throwable -> Lb4
            r8.unlock()     // Catch: java.lang.Throwable -> Lb2
            return r7
        Lb2:
            r7 = move-exception
            goto Lc2
        Lb4:
            r7 = move-exception
            goto Lbe
        Lb6:
            java.lang.String r7 = "Connection pool is closed"
            r1 = 21
            defpackage.or4.g0(r1, r7)     // Catch: java.lang.Throwable -> Lb4
            throw r5     // Catch: java.lang.Throwable -> Lb4
        Lbe:
            r8.unlock()     // Catch: java.lang.Throwable -> Lb2
            throw r7     // Catch: java.lang.Throwable -> Lb2
        Lc2:
            r0.c()
            throw r7
        Lc6:
            r7 = move-exception
            r8.B()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kt3.a(pe0):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:9|(2:10|11)|12|13|14|(1:(1:38)(2:35|(1:37)))(1:16)|17|18|19|20|(3:22|23|(1:25)(10:27|12|13|14|(0)(0)|17|18|19|20|(2:28|29)(0)))(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0077, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0079, code lost:
    
        r13 = r13;
        r12 = r12;
        r1 = r0;
        r0 = r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0082 A[Catch: all -> 0x0086, TryCatch #0 {all -> 0x0086, blocks: (B:14:0x007e, B:16:0x0082, B:35:0x008a, B:38:0x0091), top: B:13:0x007e }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0055 A[Catch: all -> 0x0077, TRY_LEAVE, TryCatch #1 {all -> 0x0077, blocks: (B:20:0x003c, B:22:0x0055, B:28:0x006a, B:29:0x0071), top: B:19:0x003c }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006a A[Catch: all -> 0x0077, TRY_ENTER, TryCatch #1 {all -> 0x0077, blocks: (B:20:0x003c, B:22:0x0055, B:28:0x006a, B:29:0x0071), top: B:19:0x003c }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Type inference failed for: r1v11, types: [zf1] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0063 -> B:12:0x0065). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(long r10, defpackage.bd0 r12, defpackage.pe0 r13) {
        /*
            r9 = this;
            boolean r0 = r13 instanceof defpackage.jt3
            if (r0 == 0) goto L13
            r0 = r13
            jt3 r0 = (defpackage.jt3) r0
            int r1 = r0.w
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.w = r1
            goto L18
        L13:
            jt3 r0 = new jt3
            r0.<init>(r9, r13)
        L18:
            java.lang.Object r13 = r0.u
            int r1 = r0.w
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L34
            if (r1 != r2) goto L2e
            long r10 = r0.r
            ez3 r12 = r0.t
            zf1 r1 = r0.s
            defpackage.u42.R(r13)     // Catch: java.lang.Throwable -> L2c
            goto L65
        L2c:
            r13 = move-exception
            goto L79
        L2e:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r9)
            return r3
        L34:
            defpackage.u42.R(r13)
        L37:
            ez3 r13 = new ez3
            r13.<init>()
            p r1 = new p     // Catch: java.lang.Throwable -> L77
            r4 = 24
            r1.<init>(r13, r9, r3, r4)     // Catch: java.lang.Throwable -> L77
            r0.s = r12     // Catch: java.lang.Throwable -> L77
            r0.t = r13     // Catch: java.lang.Throwable -> L77
            r0.r = r10     // Catch: java.lang.Throwable -> L77
            r0.w = r2     // Catch: java.lang.Throwable -> L77
            long r4 = defpackage.w70.h0(r10)     // Catch: java.lang.Throwable -> L77
            r6 = 0
            int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r6 <= 0) goto L6a
            qy4 r6 = new qy4     // Catch: java.lang.Throwable -> L77
            r6.<init>(r4, r0)     // Catch: java.lang.Throwable -> L77
            java.lang.Object r1 = defpackage.wk6.b(r6, r1)     // Catch: java.lang.Throwable -> L77
            bi0 r4 = defpackage.bi0.o
            if (r1 != r4) goto L63
            return r4
        L63:
            r1 = r12
            r12 = r13
        L65:
            r13 = r12
            r12 = r1
            r1 = r0
            r0 = r3
            goto L7e
        L6a:
            py4 r1 = new py4     // Catch: java.lang.Throwable -> L77
            java.lang.String r4 = "Timed out immediately"
            r1.<init>(r4, r3)     // Catch: java.lang.Throwable -> L77
            throw r1     // Catch: java.lang.Throwable -> L77
        L72:
            r8 = r1
            r1 = r12
            r12 = r13
            r13 = r8
            goto L79
        L77:
            r1 = move-exception
            goto L72
        L79:
            r8 = r13
            r13 = r12
            r12 = r1
            r1 = r0
            r0 = r8
        L7e:
            boolean r4 = r0 instanceof defpackage.py4     // Catch: java.lang.Throwable -> L86
            if (r4 == 0) goto L88
            r12.a()     // Catch: java.lang.Throwable -> L86
            goto L8f
        L86:
            r10 = move-exception
            goto L92
        L88:
            if (r0 != 0) goto L91
            java.lang.Object r13 = r13.o     // Catch: java.lang.Throwable -> L86
            if (r13 == 0) goto L8f
            return r13
        L8f:
            r0 = r1
            goto L37
        L91:
            throw r0     // Catch: java.lang.Throwable -> L86
        L92:
            java.lang.Object r11 = r13.o
            id0 r11 = (defpackage.id0) r11
            if (r11 == 0) goto L9b
            r9.e(r11)
        L9b:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kt3.b(long, bd0, pe0):java.lang.Object");
    }

    public final void c() {
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            this.e = true;
            for (id0 id0Var : this.f) {
                if (id0Var != null) {
                    id0Var.close();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void d(StringBuilder sb) {
        rp rpVar = this.h;
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            ws2 x = w70.x();
            int i = rpVar.q;
            for (int i2 = 0; i2 < i; i2++) {
                x.add(rpVar.get(i2));
            }
            ws2 q = w70.q(x);
            sb.append('\t' + toString() + " (");
            sb.append("capacity=" + this.a + ", ");
            sb.append("permits=" + Math.max(cq.a.getIntVolatile(this.g, lb4.t), 0) + ", ");
            sb.append("queue=(size=" + q.b() + ")[" + v70.A0(q, null, null, null, null, 63) + ']');
            sb.append(")");
            sb.append('\n');
            id0[] id0VarArr = this.f;
            int length = id0VarArr.length;
            int i3 = 0;
            for (int i4 = 0; i4 < length; i4++) {
                id0 id0Var = id0VarArr[i4];
                i3++;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("\t\t[");
                sb2.append(i3);
                sb2.append("] - ");
                sb2.append(id0Var != null ? id0Var.o.toString() : null);
                sb.append(sb2.toString());
                sb.append('\n');
                if (id0Var != null) {
                    id0Var.f(sb);
                }
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void e(id0 id0Var) {
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            this.h.addLast(id0Var);
            reentrantLock.unlock();
            this.g.c();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
