package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class se1 implements aa3 {
    public boolean o;
    public Object p;

    /* JADX WARN: Multi-variable type inference failed */
    public se1(r25 r25Var, int i) {
        this.p = r25Var;
        this.o = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // defpackage.aa3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object V(long r4, long r6, defpackage.ne0 r8) {
        /*
            r3 = this;
            boolean r4 = r8 instanceof defpackage.l84
            if (r4 == 0) goto L13
            r4 = r8
            l84 r4 = (defpackage.l84) r4
            int r5 = r4.u
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r5 & r0
            if (r1 == 0) goto L13
            int r5 = r5 - r0
            r4.u = r5
            goto L1a
        L13:
            l84 r4 = new l84
            pe0 r8 = (defpackage.pe0) r8
            r4.<init>(r3, r8)
        L1a:
            java.lang.Object r5 = r4.s
            int r8 = r4.u
            r0 = 1
            if (r8 == 0) goto L30
            if (r8 != r0) goto L29
            long r6 = r4.r
            defpackage.u42.R(r5)
            goto L4f
        L29:
            java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r3)
            r3 = 0
            return r3
        L30:
            defpackage.u42.R(r5)
            boolean r5 = r3.o
            r1 = 0
            if (r5 == 0) goto L59
            java.lang.Object r3 = r3.p
            x84 r3 = (defpackage.x84) r3
            boolean r5 = r3.i
            if (r5 == 0) goto L42
            goto L55
        L42:
            r4.r = r6
            r4.u = r0
            java.lang.Object r5 = r3.a(r6, r4)
            bi0 r3 = defpackage.bi0.o
            if (r5 != r3) goto L4f
            return r3
        L4f:
            z65 r5 = (defpackage.z65) r5
            long r1 = r5.i()
        L55:
            long r1 = defpackage.z65.f(r6, r1)
        L59:
            z65 r3 = defpackage.z65.a(r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.se1.V(long, long, ne0):java.lang.Object");
    }

    @Override // defpackage.aa3
    public long X(int i, long j, long j2) {
        if (!this.o) {
            return 0L;
        }
        x84 x84Var = (x84) this.p;
        if (x84Var.a.b()) {
            return 0L;
        }
        return x84Var.i(x84Var.e(x84Var.a.e(x84Var.e(x84Var.h(j2)))));
    }
}
