package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class s02 implements ia1 {
    public final /* synthetic */ byte o = 0;
    public final /* synthetic */ y02 p;
    public final /* synthetic */ ez3 q;

    public s02(y02 y02Var, ez3 ez3Var) {
        this.p = y02Var;
        this.q = ez3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(defpackage.dm3 r7, defpackage.ne0 r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof defpackage.v02
            if (r0 == 0) goto L13
            r0 = r8
            v02 r0 = (defpackage.v02) r0
            int r1 = r0.u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.u = r1
            goto L18
        L13:
            v02 r0 = new v02
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.s
            int r1 = r0.u
            r2 = 0
            ez3 r3 = r6.q
            r4 = 1
            if (r1 == 0) goto L30
            if (r1 != r4) goto L2a
            nh r6 = r0.r
            defpackage.u42.R(r8)
            goto L5d
        L2a:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r6)
            return r2
        L30:
            defpackage.u42.R(r8)
            java.lang.Object r8 = r7.o
            nh r8 = (defpackage.nh) r8
            java.lang.Object r7 = r7.p
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            java.lang.Object r1 = r3.o
            r5 = r1
            nh r5 = (defpackage.nh) r5
            if (r7 == 0) goto L49
            if (r5 == r8) goto L49
            r2 = r1
        L49:
            nh r2 = (defpackage.nh) r2
            r0.r = r8
            r0.u = r4
            cu1 r7 = defpackage.y02.r
            y02 r6 = r6.p
            java.lang.Object r6 = r6.e(r8, r2, r0)
            bi0 r7 = defpackage.bi0.o
            if (r6 != r7) goto L5c
            return r7
        L5c:
            r6 = r8
        L5d:
            r3.o = r6
            t45 r6 = defpackage.t45.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s02.a(dm3, ne0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object b(java.util.Map r12, defpackage.ne0 r13) {
        /*
            r11 = this;
            boolean r0 = r13 instanceof defpackage.r02
            if (r0 == 0) goto L13
            r0 = r13
            r02 r0 = (defpackage.r02) r0
            int r1 = r0.w
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.w = r1
            goto L18
        L13:
            r02 r0 = new r02
            r0.<init>(r11, r13)
        L18:
            java.lang.Object r13 = r0.u
            int r1 = r0.w
            r2 = 1
            ez3 r3 = r11.q
            if (r1 == 0) goto L36
            if (r1 != r2) goto L2f
            java.util.Iterator r11 = r0.t
            y02 r12 = r0.s
            java.util.Map r1 = r0.r
            defpackage.u42.R(r13)
            r5 = r12
            r12 = r1
            goto L7f
        L2f:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r11)
            r11 = 0
            return r11
        L36:
            defpackage.u42.R(r13)
            java.util.Set r13 = r12.keySet()
            java.lang.Object r1 = r3.o
            java.util.Map r1 = (java.util.Map) r1
            java.util.Set r1 = r1.keySet()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.LinkedHashSet r13 = defpackage.ld4.Q(r13, r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r13 = r13.iterator()
        L54:
            boolean r4 = r13.hasNext()
            if (r4 == 0) goto L77
            java.lang.Object r4 = r13.next()
            r5 = r4
            dm3 r5 = (defpackage.dm3) r5
            java.lang.Object r6 = r12.get(r5)
            java.lang.Object r7 = r3.o
            java.util.Map r7 = (java.util.Map) r7
            java.lang.Object r5 = r7.get(r5)
            boolean r5 = defpackage.x92.j(r6, r5)
            if (r5 != 0) goto L54
            r1.add(r4)
            goto L54
        L77:
            java.util.Iterator r13 = r1.iterator()
            y02 r11 = r11.p
            r5 = r11
            r11 = r13
        L7f:
            boolean r13 = r11.hasNext()
            if (r13 == 0) goto Lcb
            java.lang.Object r13 = r11.next()
            dm3 r13 = (defpackage.dm3) r13
            java.lang.Object r1 = r13.o
            r6 = r1
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r13 = r13.p
            java.lang.Number r13 = (java.lang.Number) r13
            long r8 = r13.longValue()
            java.lang.Long r13 = new java.lang.Long
            r13.<init>(r8)
            dm3 r1 = new dm3
            r1.<init>(r6, r13)
            java.lang.Object r13 = r12.get(r1)
            java.util.Set r13 = (java.util.Set) r13
            if (r13 != 0) goto Lac
            x31 r13 = defpackage.x31.o
        Lac:
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            java.util.List r7 = defpackage.v70.I0(r13)
            th0 r13 = r5.f
            q02 r4 = new q02
            r10 = 0
            r4.<init>(r5, r6, r7, r8, r10)
            r0.r = r12
            r0.s = r5
            r0.t = r11
            r0.w = r2
            java.lang.Object r13 = defpackage.kp0.Z(r13, r4, r0)
            bi0 r1 = defpackage.bi0.o
            if (r13 != r1) goto L7f
            return r1
        Lcb:
            r3.o = r12
            t45 r11 = defpackage.t45.a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s02.b(java.util.Map, ne0):java.lang.Object");
    }

    @Override // defpackage.ia1
    public final /* bridge */ /* synthetic */ Object m(Object obj, ne0 ne0Var) {
        switch (this.o) {
            case u42.s /* 0 */:
                return b((Map) obj, ne0Var);
            default:
                return a((dm3) obj, ne0Var);
        }
    }

    public s02(ez3 ez3Var, y02 y02Var) {
        this.q = ez3Var;
        this.p = y02Var;
    }
}
