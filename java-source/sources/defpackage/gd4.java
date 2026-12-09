package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class gd4 {
    public final yd4 a;
    public final yd4 b;

    public gd4(yd4 yd4Var, yd4 yd4Var2) {
        yd4Var.getClass();
        yd4Var2.getClass();
        this.a = yd4Var;
        this.b = yd4Var2;
    }

    public final double a() {
        Double b = this.a.b();
        if (b != null) {
            double doubleValue = b.doubleValue();
            if (0.0d <= doubleValue && doubleValue <= 1.0d) {
                return doubleValue;
            }
        }
        Double b2 = this.b.b();
        if (b2 != null) {
            double doubleValue2 = b2.doubleValue();
            if (0.0d <= doubleValue2 && doubleValue2 <= 1.0d) {
                return doubleValue2;
            }
        }
        return 1.0d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x004b, code lost:
    
        if (r5.b.c(r0) != r4) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004d, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0040, code lost:
    
        if (r5.a.c(r0) == r4) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.pe0 r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof defpackage.fd4
            if (r0 == 0) goto L13
            r0 = r6
            fd4 r0 = (defpackage.fd4) r0
            int r1 = r0.t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.t = r1
            goto L18
        L13:
            fd4 r0 = new fd4
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.r
            int r1 = r0.t
            r2 = 2
            r3 = 1
            bi0 r4 = defpackage.bi0.o
            if (r1 == 0) goto L35
            if (r1 == r3) goto L31
            if (r1 != r2) goto L2a
            defpackage.u42.R(r6)
            goto L4e
        L2a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r5)
            r5 = 0
            return r5
        L31:
            defpackage.u42.R(r6)
            goto L43
        L35:
            defpackage.u42.R(r6)
            r0.t = r3
            yd4 r6 = r5.a
            java.lang.Object r6 = r6.c(r0)
            if (r6 != r4) goto L43
            goto L4d
        L43:
            r0.t = r2
            yd4 r5 = r5.b
            java.lang.Object r5 = r5.c(r0)
            if (r5 != r4) goto L4e
        L4d:
            return r4
        L4e:
            t45 r5 = defpackage.t45.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gd4.b(pe0):java.lang.Object");
    }
}
