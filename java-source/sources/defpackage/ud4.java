package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ud4 {
    public final ny4 a;
    public final eo0 b;
    public final AtomicReference c;

    public ud4(rh0 rh0Var, ny4 ny4Var, eo0 eo0Var) {
        rh0Var.getClass();
        ny4Var.getClass();
        eo0Var.getClass();
        this.a = ny4Var;
        this.b = eo0Var;
        this.c = new AtomicReference();
        kp0.M(n63.c(rh0Var), null, new sd4(this, null, (byte) 0), 3);
    }

    public final hc4 a() {
        AtomicReference atomicReference = this.c;
        if (atomicReference.get() == null) {
            Object N = u42.N(p31.o, new sd4(this, null, (byte) 1));
            while (!atomicReference.compareAndSet(null, N) && atomicReference.get() == null) {
            }
        }
        Object obj = atomicReference.get();
        obj.getClass();
        return (hc4) obj;
    }

    public final boolean b() {
        Long l = a().e;
        Integer num = a().d;
        if (l == null || num == null) {
            return true;
        }
        this.a.getClass();
        return ny4.a().c - l.longValue() >= ((long) num.intValue());
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(1:10)(2:16|17))(4:18|19|20|(1:22))|11|12|13))|25|6|7|(0)(0)|11|12|13) */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0043, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0044, code lost:
    
        android.util.Log.w("FirebaseSessions", "Failed to update config values: " + r4);
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(defpackage.hc4 r5, defpackage.pe0 r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof defpackage.td4
            if (r0 == 0) goto L13
            r0 = r6
            td4 r0 = (defpackage.td4) r0
            int r1 = r0.t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.t = r1
            goto L18
        L13:
            td4 r0 = new td4
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.r
            int r1 = r0.t
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L2c
            if (r1 != r3) goto L26
            defpackage.u42.R(r6)     // Catch: java.io.IOException -> L43
            goto L57
        L26:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r4)
            return r2
        L2c:
            defpackage.u42.R(r6)
            eo0 r4 = r4.b     // Catch: java.io.IOException -> L43
            j8 r6 = new j8     // Catch: java.io.IOException -> L43
            r1 = 15
            r6.<init>(r5, r2, r1)     // Catch: java.io.IOException -> L43
            r0.t = r3     // Catch: java.io.IOException -> L43
            java.lang.Object r4 = r4.a(r6, r0)     // Catch: java.io.IOException -> L43
            bi0 r5 = defpackage.bi0.o
            if (r4 != r5) goto L57
            return r5
        L43:
            r4 = move-exception
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Failed to update config values: "
            r5.<init>(r6)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            java.lang.String r5 = "FirebaseSessions"
            android.util.Log.w(r5, r4)
        L57:
            t45 r4 = defpackage.t45.a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ud4.c(hc4, pe0):java.lang.Object");
    }
}
