package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.LruCache;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class l14 implements s32 {
    public final k42 o;
    public final k5 p;
    public final ox4 q;
    public final th0 r;
    public final int s;
    public final LruCache t;
    public final tm3 u;

    public l14(k42 k42Var, k5 k5Var, ox4 ox4Var, s42 s42Var, Context context, th0 th0Var, ai0 ai0Var) {
        k42Var.getClass();
        k5Var.getClass();
        s42Var.getClass();
        ai0Var.getClass();
        this.o = k42Var;
        this.p = k5Var;
        this.q = ox4Var;
        this.r = th0Var;
        this.s = context.getResources().getDisplayMetrics().densityDpi;
        this.t = new LruCache(64);
        this.u = ux5.x(s42Var.b.o.getValue());
        kp0.M(ai0Var, null, new h9(s42Var, this, null, (byte) 15), 3);
        d57.a(context, new e6(this, (byte) 21));
    }

    public final Object a(rq4 rq4Var) {
        return kp0.Z(this.r, new j8(this, null, (byte) 13), rq4Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0068, code lost:
    
        if (r15 == r10) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // defpackage.s32
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(java.lang.String r12, defpackage.bk r13, int r14, defpackage.ne0 r15) {
        /*
            r11 = this;
            boolean r0 = r15 instanceof defpackage.i14
            if (r0 == 0) goto L13
            r0 = r15
            i14 r0 = (defpackage.i14) r0
            int r1 = r0.v
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.v = r1
            goto L1a
        L13:
            i14 r0 = new i14
            pe0 r15 = (defpackage.pe0) r15
            r0.<init>(r11, r15)
        L1a:
            java.lang.Object r15 = r0.t
            int r1 = r0.v
            r2 = 2
            r3 = 1
            r8 = 0
            bi0 r10 = defpackage.bi0.o
            if (r1 == 0) goto L3d
            if (r1 == r3) goto L34
            if (r1 != r2) goto L2d
            defpackage.u42.R(r15)
            goto L6b
        L2d:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r11)
            r11 = 0
            return r11
        L34:
            int r14 = r0.s
            java.lang.String r12 = r0.r
            defpackage.u42.R(r15)
            r5 = r11
            goto L5a
        L3d:
            defpackage.u42.R(r15)
            ib r4 = new ib
            r9 = 12
            r5 = r11
            r6 = r12
            r7 = r13
            r4.<init>(r5, r6, r7, r8, r9)
            r0.r = r6
            r0.s = r14
            r0.v = r3
            th0 r11 = r5.r
            java.lang.Object r15 = defpackage.kp0.Z(r11, r4, r0)
            if (r15 != r10) goto L59
            goto L6a
        L59:
            r12 = r6
        L5a:
            java.lang.String r15 = (java.lang.String) r15
            if (r15 == 0) goto L6e
            r0.r = r8
            r0.s = r14
            r0.v = r2
            java.lang.Object r15 = r5.g(r12, r15, r14, r0)
            if (r15 != r10) goto L6b
        L6a:
            return r10
        L6b:
            z8 r15 = (defpackage.z8) r15
            return r15
        L6e:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l14.c(java.lang.String, bk, int, ne0):java.lang.Object");
    }

    @Override // defpackage.s32
    public final Object d(String str, o9 o9Var) {
        return kp0.Z(this.r, new fj2(this, str, null, (byte) 8), o9Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // defpackage.s32
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(java.lang.String r12, java.lang.String r13, int r14, defpackage.ne0 r15) {
        /*
            r11 = this;
            boolean r0 = r15 instanceof defpackage.h14
            if (r0 == 0) goto L13
            r0 = r15
            h14 r0 = (defpackage.h14) r0
            int r1 = r0.t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.t = r1
            goto L1a
        L13:
            h14 r0 = new h14
            pe0 r15 = (defpackage.pe0) r15
            r0.<init>(r11, r15)
        L1a:
            java.lang.Object r15 = r0.r
            int r1 = r0.t
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L2e
            if (r1 != r2) goto L28
            defpackage.u42.R(r15)
            goto L55
        L28:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r11)
            return r3
        L2e:
            defpackage.u42.R(r15)
            n42 r9 = r11.h()
            r0.t = r2
            k42 r5 = r11.o
            if (r14 > 0) goto L40
            r5.getClass()
            r15 = r3
            goto L50
        L40:
            th0 r11 = r5.d
            j42 r4 = new j42
            r10 = 0
            r6 = r12
            r7 = r13
            r8 = r14
            r4.<init>(r5, r6, r7, r8, r9, r10)
            java.lang.Object r11 = defpackage.kp0.Z(r11, r4, r0)
            r15 = r11
        L50:
            bi0 r11 = defpackage.bi0.o
            if (r15 != r11) goto L55
            return r11
        L55:
            android.graphics.Bitmap r15 = (android.graphics.Bitmap) r15
            if (r15 == 0) goto L5f
            z8 r11 = new z8
            r11.<init>(r15)
            return r11
        L5f:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l14.g(java.lang.String, java.lang.String, int, ne0):java.lang.Object");
    }

    @Override // defpackage.s32
    public final n42 h() {
        return (n42) this.u.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // defpackage.s32
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object l(defpackage.xg4 r13, int r14, defpackage.ne0 r15) {
        /*
            r12 = this;
            boolean r0 = r15 instanceof defpackage.j14
            if (r0 == 0) goto L13
            r0 = r15
            j14 r0 = (defpackage.j14) r0
            int r1 = r0.u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.u = r1
            goto L1a
        L13:
            j14 r0 = new j14
            pe0 r15 = (defpackage.pe0) r15
            r0.<init>(r12, r15)
        L1a:
            java.lang.Object r15 = r0.s
            int r1 = r0.u
            android.util.LruCache r2 = r12.t
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L32
            if (r1 != r3) goto L2c
            i35 r12 = r0.r
            defpackage.u42.R(r15)
            goto L6a
        L2c:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r12)
            return r4
        L32:
            defpackage.u42.R(r15)
            if (r14 > 0) goto L38
            goto L6e
        L38:
            n42 r9 = r12.h()
            i35 r15 = new i35
            java.lang.Integer r1 = new java.lang.Integer
            r1.<init>(r14)
            r15.<init>(r13, r1, r9)
            java.lang.Object r1 = r2.get(r15)
            z8 r1 = (defpackage.z8) r1
            if (r1 == 0) goto L4f
            return r1
        L4f:
            k14 r5 = new k14
            r10 = 0
            r6 = r12
            r7 = r13
            r8 = r14
            r5.<init>(r6, r7, r8, r9, r10)
            r0.r = r15
            r0.u = r3
            th0 r12 = r6.r
            java.lang.Object r12 = defpackage.kp0.Z(r12, r5, r0)
            bi0 r13 = defpackage.bi0.o
            if (r12 != r13) goto L67
            return r13
        L67:
            r11 = r15
            r15 = r12
            r12 = r11
        L6a:
            z8 r15 = (defpackage.z8) r15
            if (r15 != 0) goto L6f
        L6e:
            return r4
        L6f:
            r2.put(r12, r15)
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l14.l(xg4, int, ne0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // defpackage.s32
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m(defpackage.bk r12, int r13, defpackage.ne0 r14) {
        /*
            r11 = this;
            boolean r0 = r14 instanceof defpackage.g14
            if (r0 == 0) goto L13
            r0 = r14
            g14 r0 = (defpackage.g14) r0
            int r1 = r0.t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.t = r1
            goto L1a
        L13:
            g14 r0 = new g14
            pe0 r14 = (defpackage.pe0) r14
            r0.<init>(r11, r14)
        L1a:
            java.lang.Object r14 = r0.r
            int r1 = r0.t
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L2e
            if (r1 != r2) goto L28
            defpackage.u42.R(r14)
            goto L64
        L28:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r11)
            return r3
        L2e:
            defpackage.u42.R(r14)
            n42 r9 = r11.h()
            r0.t = r2
            k42 r5 = r11.o
            r5.getClass()
            if (r13 > 0) goto L40
            r14 = r3
            goto L5f
        L40:
            java.lang.String r6 = defpackage.e44.J(r12, r13, r9)
            i42 r11 = r5.h
            java.lang.Object r11 = r11.get(r6)
            android.graphics.Bitmap r11 = (android.graphics.Bitmap) r11
            if (r11 == 0) goto L50
        L4e:
            r14 = r11
            goto L5f
        L50:
            th0 r11 = r5.d
            h42 r4 = new h42
            r10 = 0
            r7 = r12
            r8 = r13
            r4.<init>(r5, r6, r7, r8, r9, r10)
            java.lang.Object r11 = defpackage.kp0.Z(r11, r4, r0)
            goto L4e
        L5f:
            bi0 r11 = defpackage.bi0.o
            if (r14 != r11) goto L64
            return r11
        L64:
            android.graphics.Bitmap r14 = (android.graphics.Bitmap) r14
            if (r14 == 0) goto L6e
            z8 r11 = new z8
            r11.<init>(r14)
            return r11
        L6e:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l14.m(bk, int, ne0):java.lang.Object");
    }

    @Override // defpackage.s32
    public final z8 o(bk bkVar, int i) {
        bkVar.getClass();
        n42 h = h();
        k42 k42Var = this.o;
        k42Var.getClass();
        h.getClass();
        Bitmap bitmap = (Bitmap) k42Var.h.get(e44.J(bkVar, i, h));
        if (bitmap != null) {
            return new z8(bitmap);
        }
        return null;
    }
}
