package defpackage;

import android.graphics.Bitmap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class p72 {
    public volatile Bitmap a;
    public final int b;
    public final int c;

    public p72(Bitmap bitmap) {
        o35.t(bitmap);
        this.a = bitmap;
        this.b = bitmap.getWidth();
        this.c = bitmap.getHeight();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.p72 a(android.graphics.Bitmap r18) {
        /*
            long r0 = android.os.SystemClock.elapsedRealtime()
            p72 r2 = new p72
            r3 = r18
            r2.<init>(r3)
            int r4 = r3.getHeight()
            int r5 = r3.getWidth()
            int r3 = r3.getAllocationByteCount()
            java.lang.Class<tu6> r6 = defpackage.tu6.class
            monitor-enter(r6)
            lt6 r7 = new lt6     // Catch: java.lang.Throwable -> Ld7
            r7.<init>()     // Catch: java.lang.Throwable -> Ld7
            monitor-enter(r6)     // Catch: java.lang.Throwable -> Ld7
            ru6 r8 = defpackage.tu6.a     // Catch: java.lang.Throwable -> L2d
            r9 = 0
            if (r8 != 0) goto L30
            ru6 r8 = new ru6     // Catch: java.lang.Throwable -> L2d
            r8.<init>(r9)     // Catch: java.lang.Throwable -> L2d
            defpackage.tu6.a = r8     // Catch: java.lang.Throwable -> L2d
            goto L30
        L2d:
            r0 = move-exception
            goto Ld3
        L30:
            java.lang.Object r7 = r8.e(r7)     // Catch: java.lang.Throwable -> L2d
            bu6 r7 = (defpackage.bu6) r7     // Catch: java.lang.Throwable -> L2d
            monitor-exit(r6)     // Catch: java.lang.Throwable -> Ld7
            monitor-exit(r6)
            long r10 = android.os.SystemClock.elapsedRealtime()
            long r10 = r10 - r0
            bk6 r0 = defpackage.bk6.p
            t67 r1 = r7.e
            long r12 = android.os.SystemClock.elapsedRealtime()
            java.util.HashMap r6 = r7.i
            java.lang.Object r8 = r6.get(r0)
            if (r8 != 0) goto L4e
            goto L61
        L4e:
            java.lang.Object r8 = r6.get(r0)
            java.lang.Long r8 = (java.lang.Long) r8
            long r14 = r8.longValue()
            long r14 = r12 - r14
            r16 = 30000(0x7530, double:1.4822E-319)
            int r8 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r8 > 0) goto L61
            return r2
        L61:
            java.lang.Long r8 = java.lang.Long.valueOf(r12)
            r6.put(r0, r8)
            q71 r0 = new q71
            r0.<init>()
            si6 r6 = defpackage.si6.p
            r0.c = r6
            jj6 r6 = defpackage.jj6.p
            r0.b = r6
            r6 = 2147483647(0x7fffffff, float:NaN)
            r3 = r3 & r6
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r0.d = r3
            r3 = r4 & r6
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r0.f = r3
            r3 = r5 & r6
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r0.e = r3
            r3 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            long r3 = r3 & r10
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            r0.a = r3
            java.lang.Integer r3 = java.lang.Integer.valueOf(r9)
            r0.g = r3
            pj6 r3 = new pj6
            r3.<init>(r0)
            ki0 r0 = new ki0
            r4 = 28
            r0.<init>(r4, r9)
            r0.r = r3
            lx5 r3 = new lx5
            r3.<init>(r0)
            boolean r0 = r1.j()
            if (r0 == 0) goto Lc1
            java.lang.Object r0 = r1.h()
            java.lang.String r0 = (java.lang.String) r0
            goto Lc9
        Lc1:
            nq2 r0 = defpackage.nq2.c
            java.lang.String r1 = r7.g
            java.lang.String r0 = r0.a(r1)
        Lc9:
            d14 r1 = new d14
            r1.<init>(r7, r3, r0)
            r0 = 1
            defpackage.x06.a(r0, r1)
            return r2
        Ld3:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L2d
            throw r0     // Catch: java.lang.Throwable -> Ld7
        Ld5:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> Ld7
            throw r0
        Ld7:
            r0 = move-exception
            goto Ld5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p72.a(android.graphics.Bitmap):p72");
    }
}
