package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class uc4 {
    public static final double f = Math.random();
    public static final /* synthetic */ int g = 0;
    public final n81 a;
    public final v81 b;
    public final gd4 c;
    public final b51 d;
    public final rh0 e;

    public uc4(n81 n81Var, v81 v81Var, gd4 gd4Var, b51 b51Var, rh0 rh0Var) {
        n81Var.getClass();
        v81Var.getClass();
        gd4Var.getClass();
        b51Var.getClass();
        rh0Var.getClass();
        this.a = n81Var;
        this.b = v81Var;
        this.c = gd4Var;
        this.d = b51Var;
        this.e = rh0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x007b, code lost:
    
        if (r6.b(r0) == r5) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x007d, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0044, code lost:
    
        if (r7 == r5) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.pe0 r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof defpackage.tc4
            if (r0 == 0) goto L13
            r0 = r7
            tc4 r0 = (defpackage.tc4) r0
            int r1 = r0.t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.t = r1
            goto L18
        L13:
            tc4 r0 = new tc4
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.r
            int r1 = r0.t
            r2 = 2
            r3 = 1
            java.lang.String r4 = "FirebaseSessions"
            gd4 r6 = r6.c
            bi0 r5 = defpackage.bi0.o
            if (r1 == 0) goto L39
            if (r1 == r3) goto L35
            if (r1 != r2) goto L2e
            defpackage.u42.R(r7)
            goto L7e
        L2e:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r6)
            r6 = 0
            return r6
        L35:
            defpackage.u42.R(r7)
            goto L47
        L39:
            defpackage.u42.R(r7)
            g91 r7 = defpackage.g91.a
            r0.t = r3
            java.lang.Object r7 = r7.b(r0)
            if (r7 != r5) goto L47
            goto L7d
        L47:
            java.util.Map r7 = (java.util.Map) r7
            java.util.Collection r7 = r7.values()
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            boolean r1 = r7 instanceof java.util.Collection
            if (r1 == 0) goto L5d
            r1 = r7
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L5d
            goto Lb3
        L5d:
            java.util.Iterator r7 = r7.iterator()
        L61:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto Lb3
            java.lang.Object r1 = r7.next()
            li0 r1 = (defpackage.li0) r1
            tn0 r1 = r1.a
            boolean r1 = r1.b()
            if (r1 == 0) goto L61
            r0.t = r2
            java.lang.Object r7 = r6.b(r0)
            if (r7 != r5) goto L7e
        L7d:
            return r5
        L7e:
            yd4 r7 = r6.a
            java.lang.Boolean r7 = r7.a()
            if (r7 == 0) goto L8b
        L86:
            boolean r3 = r7.booleanValue()
            goto L94
        L8b:
            yd4 r7 = r6.b
            java.lang.Boolean r7 = r7.a()
            if (r7 == 0) goto L94
            goto L86
        L94:
            if (r3 != 0) goto L9e
            java.lang.String r6 = "Sessions SDK disabled through settings API. Events will not be sent."
            android.util.Log.d(r4, r6)
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            return r6
        L9e:
            double r0 = defpackage.uc4.f
            double r6 = r6.a()
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 > 0) goto Lab
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            return r6
        Lab:
            java.lang.String r6 = "Sessions SDK has dropped this session due to sampling."
            android.util.Log.d(r4, r6)
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            return r6
        Lb3:
            java.lang.String r6 = "Sessions SDK disabled through data collection. Events will not be sent."
            android.util.Log.d(r4, r6)
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uc4.a(pe0):java.lang.Object");
    }
}
