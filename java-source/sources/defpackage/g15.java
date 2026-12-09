package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class g15 extends mb3 {
    public final i10 f;
    public zm4 g;

    public g15(x84 x84Var, n84 n84Var, tu0 tu0Var) {
        super(x84Var, n84Var, tu0Var);
        this.f = e44.g(Integer.MAX_VALUE, 6, null);
    }

    public static e15 h(i10 i10Var) {
        e15 e15Var = null;
        sb4 S = o35.S(new nb3(new c63(i10Var, (byte) 1), null));
        while (S.hasNext()) {
            e15 e15Var2 = (e15) S.next();
            if (e15Var != null) {
                e15Var2 = e15Var.a(e15Var2);
            }
            e15Var = e15Var2;
        }
        return e15Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x00d9, code lost:
    
        if (r18.b.f(r4, r3) != r9) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00db, code lost:
    
        return r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00b2, code lost:
    
        if (c(r1, r3) == r9) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(defpackage.x84 r19, defpackage.e15 r20, defpackage.pe0 r21) {
        /*
            r18 = this;
            r0 = r18
            r1 = r20
            r2 = r21
            boolean r3 = r2 instanceof defpackage.f15
            if (r3 == 0) goto L19
            r3 = r2
            f15 r3 = (defpackage.f15) r3
            int r4 = r3.t
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L19
            int r4 = r4 - r5
            r3.t = r4
            goto L1e
        L19:
            f15 r3 = new f15
            r3.<init>(r0, r2)
        L1e:
            java.lang.Object r2 = r3.r
            int r4 = r3.t
            r5 = 0
            c23 r6 = r0.e
            r7 = 2
            r8 = 1
            bi0 r9 = defpackage.bi0.o
            if (r4 == 0) goto L3f
            if (r4 == r8) goto L3a
            if (r4 != r7) goto L34
            defpackage.u42.R(r2)
            goto Ldc
        L34:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r0)
            return r5
        L3a:
            defpackage.u42.R(r2)
            goto Lb5
        L3f:
            defpackage.u42.R(r2)
            ez3 r2 = new ez3
            r2.<init>()
            r2.o = r1
            long r10 = r1.b
            long r12 = r1.a
            java.lang.Object r1 = r6.p
            b75 r1 = (defpackage.b75) r1
            r4 = 32
            long r14 = r12 >> r4
            int r14 = (int) r14
            float r14 = java.lang.Float.intBitsToFloat(r14)
            r1.a(r14, r10)
            java.lang.Object r1 = r6.q
            b75 r1 = (defpackage.b75) r1
            r14 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r12 = r12 & r14
            int r12 = (int) r12
            float r12 = java.lang.Float.intBitsToFloat(r12)
            r1.a(r12, r10)
            i10 r1 = r0.f
            e15 r1 = h(r1)
            if (r1 == 0) goto La5
            long r10 = r1.b
            long r12 = r1.a
            r20 = r4
            java.lang.Object r4 = r6.p
            b75 r4 = (defpackage.b75) r4
            r16 = r14
            long r14 = r12 >> r20
            int r14 = (int) r14
            float r14 = java.lang.Float.intBitsToFloat(r14)
            r4.a(r14, r10)
            java.lang.Object r4 = r6.q
            b75 r4 = (defpackage.b75) r4
            long r12 = r12 & r16
            int r12 = (int) r12
            float r12 = java.lang.Float.intBitsToFloat(r12)
            r4.a(r12, r10)
            java.lang.Object r4 = r2.o
            e15 r4 = (defpackage.e15) r4
            e15 r1 = r4.a(r1)
            r2.o = r1
        La5:
            y7 r1 = new y7
            r4 = r19
            r1.<init>(r0, r4, r2, r5)
            r3.t = r8
            java.lang.Object r1 = r0.c(r1, r3)
            if (r1 != r9) goto Lb5
            goto Ldb
        Lb5:
            java.lang.Object r1 = r6.p
            b75 r1 = (defpackage.b75) r1
            r2 = 2139095039(0x7f7fffff, float:3.4028235E38)
            float r1 = r1.c(r2)
            java.lang.Object r4 = r6.q
            b75 r4 = (defpackage.b75) r4
            float r2 = r4.c(r2)
            long r1 = defpackage.dm6.a(r1, r2)
            z65 r4 = new z65
            r4.<init>(r1)
            r3.t = r7
            pg1 r0 = r0.b
            java.lang.Object r0 = r0.f(r4, r3)
            if (r0 != r9) goto Ldc
        Ldb:
            return r9
        Ldc:
            t45 r0 = defpackage.t45.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g15.d(x84, e15, pe0):java.lang.Object");
    }

    public final boolean e(qs3 qs3Var) {
        boolean z;
        boolean z2;
        boolean z3;
        i10 i10Var;
        x84 x84Var;
        xs3 xs3Var = (xs3) v70.w0(qs3Var.a);
        if (xs3Var != null) {
            List c = xs3Var.c();
            int size = c.size();
            int i = 0;
            z3 = false;
            while (true) {
                i10Var = this.f;
                x84Var = this.a;
                if (i >= size) {
                    break;
                }
                pv1 pv1Var = (pv1) c.get(i);
                long j = pv1Var.d ^ (-9223372034707292160L);
                if (!(x84Var.j(x84Var.f(j)) == 0.0f)) {
                    z3 = !(i10Var.c(new e15(j, pv1Var.a, false)) instanceof g50) || z3;
                }
                i++;
            }
            z = true;
            z2 = false;
            long j2 = xs3Var.l ^ (-9223372034707292160L);
            boolean z4 = qs3Var.f == 12;
            if (!(x84Var.j(x84Var.f(j2)) == 0.0f) || z4) {
                if (!(i10Var.c(new e15(j2, xs3Var.b, z4)) instanceof g50) || z3) {
                    z3 = true;
                }
            }
            return (!z3 || this.d) ? z : z2;
        }
        z = true;
        z2 = false;
        z3 = z2;
        if (z3) {
        }
    }

    public final void f(qs3 qs3Var, rs3 rs3Var, long j) {
        int i = qs3Var.f;
        if (i == 10 || i == 11 || i == 12) {
            List list = qs3Var.a;
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (((xs3) list.get(i2)).l()) {
                    return;
                }
            }
            if (rs3Var == rs3.o && this.d) {
                e(qs3Var);
                mb3.a(qs3Var);
            }
            if (rs3Var == rs3.p && !this.d && e(qs3Var)) {
                mb3.a(qs3Var);
            }
        }
    }

    public final void g(ai0 ai0Var) {
        if (this.g == null) {
            this.g = kp0.M(ai0Var, null, new en0((Object) this, (ne0) null, (byte) 9), 3);
        }
    }
}
