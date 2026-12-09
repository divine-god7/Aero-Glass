package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class mb3 {
    public final x84 a;
    public final pg1 b;
    public tu0 c;
    public boolean d;
    public final c23 e = new c23((byte) 8);

    public mb3(x84 x84Var, pg1 pg1Var, tu0 tu0Var) {
        this.a = x84Var;
        this.b = pg1Var;
        this.c = tu0Var;
    }

    public static void a(qs3 qs3Var) {
        List list = qs3Var.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ((xs3) list.get(i)).a();
        }
    }

    public final void b(tu0 tu0Var) {
        this.c = tu0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(defpackage.pg1 r5, defpackage.pe0 r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof defpackage.lb3
            if (r0 == 0) goto L13
            r0 = r6
            lb3 r0 = (defpackage.lb3) r0
            int r1 = r0.t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.t = r1
            goto L18
        L13:
            lb3 r0 = new lb3
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.r
            int r1 = r0.t
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L2c
            if (r1 != r3) goto L26
            defpackage.u42.R(r6)
            goto L4d
        L26:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r4)
            return r2
        L2c:
            defpackage.u42.R(r6)
            r4.d = r3
            gy1 r6 = new gy1
            r1 = 16
            r6.<init>(r4, r5, r2, r1)
            r0.t = r3
            yp4 r5 = new yp4
            rh0 r1 = r0.p
            r1.getClass()
            r5.<init>(r0, r1)
            java.lang.Object r5 = defpackage.wn4.k(r5, r3, r5, r6)
            bi0 r6 = defpackage.bi0.o
            if (r5 != r6) goto L4d
            return r6
        L4d:
            r5 = 0
            r4.d = r5
            t45 r4 = defpackage.t45.a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mb3.c(pg1, pe0):java.lang.Object");
    }
}
