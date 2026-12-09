package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class j02 implements ia1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ y02 p;

    public /* synthetic */ j02(y02 y02Var, byte b) {
        this.o = b;
        this.p = y02Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(defpackage.jz1 r8, defpackage.ne0 r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof defpackage.l02
            if (r0 == 0) goto L13
            r0 = r9
            l02 r0 = (defpackage.l02) r0
            int r1 = r0.u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.u = r1
            goto L18
        L13:
            l02 r0 = new l02
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.s
            int r1 = r0.u
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L2e
            if (r1 != r3) goto L28
            kn4 r7 = r0.r
            defpackage.u42.R(r9)
            goto L4d
        L28:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r7)
            return r2
        L2e:
            defpackage.u42.R(r9)
            y02 r7 = r7.p
            kn4 r9 = r7.j
            th0 r1 = r7.f
            v10 r4 = new v10
            r5 = 4
            r4.<init>(r8, r7, r2, r5)
            r0.r = r9
            r0.u = r3
            java.lang.Object r7 = defpackage.kp0.Z(r1, r4, r0)
            bi0 r8 = defpackage.bi0.o
            if (r7 != r8) goto L4a
            return r8
        L4a:
            r6 = r9
            r9 = r7
            r7 = r6
        L4d:
            r7.j(r9)
            t45 r7 = defpackage.t45.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j02.a(jz1, ne0):java.lang.Object");
    }

    @Override // defpackage.ia1
    public final Object m(Object obj, ne0 ne0Var) {
        switch (this.o) {
            case u42.s /* 0 */:
                this.p.l.j((jz1) obj);
                return t45.a;
            default:
                return a((jz1) obj, ne0Var);
        }
    }
}
