package defpackage;

import android.content.res.Resources;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class if4 {
    public final Resources a;
    public final long b;
    public final float c;
    public final rh0 d;
    public final boolean e;
    public final pg1 f;
    public final LinkedHashMap g;

    public if4(Resources resources, long j, float f, rh0 rh0Var, boolean z, pg1 pg1Var) {
        resources.getClass();
        rh0Var.getClass();
        pg1Var.getClass();
        this.a = resources;
        this.b = j;
        this.c = f;
        this.d = rh0Var;
        this.e = z;
        this.f = pg1Var;
        this.g = new LinkedHashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0064 A[LOOP:0: B:11:0x005d->B:13:0x0064, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.ef4 r6, defpackage.pe0 r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof defpackage.gf4
            if (r0 == 0) goto L13
            r0 = r7
            gf4 r0 = (defpackage.gf4) r0
            int r1 = r0.u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.u = r1
            goto L18
        L13:
            gf4 r0 = new gf4
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.s
            int r1 = r0.u
            r2 = 0
            r3 = 1
            java.util.LinkedHashMap r4 = r5.g
            if (r1 == 0) goto L30
            if (r1 != r3) goto L2a
            ef4 r6 = r0.r
            defpackage.u42.R(r7)
            goto L58
        L2a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r5)
            return r2
        L30:
            defpackage.u42.R(r7)
            java.lang.Object r7 = r4.get(r6)
            ff4 r7 = (defpackage.ff4) r7
            if (r7 == 0) goto L42
            r4.remove(r6)
            r4.put(r6, r7)
            return r7
        L42:
            gy1 r7 = new gy1
            r1 = 29
            r7.<init>(r5, r6, r2, r1)
            r0.r = r6
            r0.u = r3
            rh0 r5 = r5.d
            java.lang.Object r7 = defpackage.kp0.Z(r5, r7, r0)
            bi0 r5 = defpackage.bi0.o
            if (r7 != r5) goto L58
            return r5
        L58:
            ff4 r7 = (defpackage.ff4) r7
            r4.put(r6, r7)
        L5d:
            int r5 = r4.size()
            r6 = 3
            if (r5 <= r6) goto L75
            java.util.Set r5 = r4.keySet()
            r5.getClass()
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.lang.Object r5 = defpackage.v70.u0(r5)
            r4.remove(r5)
            goto L5d
        L75:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.if4.a(ef4, pe0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0081 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.ef4 r7, defpackage.pe0 r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof defpackage.hf4
            if (r0 == 0) goto L13
            r0 = r8
            hf4 r0 = (defpackage.hf4) r0
            int r1 = r0.t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.t = r1
            goto L18
        L13:
            hf4 r0 = new hf4
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.r
            int r1 = r0.t
            r2 = 0
            r3 = 1
            long r4 = r6.b
            if (r1 == 0) goto L2e
            if (r1 != r3) goto L28
            defpackage.u42.R(r8)
            goto L64
        L28:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r6)
            return r2
        L2e:
            defpackage.u42.R(r8)
            boolean r8 = r7 instanceof defpackage.cf4
            android.content.res.Resources r1 = r6.a
            if (r8 == 0) goto L40
            cf4 r7 = (defpackage.cf4) r7
            d20 r6 = r7.a
            android.graphics.Bitmap r6 = r6.b(r4, r1)
            return r6
        L40:
            boolean r8 = r7 instanceof defpackage.df4
            if (r8 == 0) goto L82
            df4 r7 = (defpackage.df4) r7
            d20 r7 = r7.a
            if (r7 == 0) goto L52
            android.graphics.Bitmap r7 = r7.b(r4, r1)
            if (r7 != 0) goto L51
            goto L52
        L51:
            return r7
        L52:
            b92 r7 = new b92
            r7.<init>(r4)
            r0.t = r3
            pg1 r6 = r6.f
            java.lang.Object r8 = r6.f(r7, r0)
            bi0 r6 = defpackage.bi0.o
            if (r8 != r6) goto L64
            return r6
        L64:
            android.graphics.Bitmap r8 = (android.graphics.Bitmap) r8
            if (r8 != 0) goto L81
            r6 = 32
            long r6 = r4 >> r6
            int r6 = (int) r6
            r7 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r7 = r7 & r4
            int r7 = (int) r7
            android.graphics.Bitmap$Config r8 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r6 = android.graphics.Bitmap.createBitmap(r6, r7, r8)
            r7 = -16447993(0xffffffffff050607, float:-1.7681862E38)
            r6.eraseColor(r7)
            return r6
        L81:
            return r8
        L82:
            defpackage.g24.c()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.if4.b(ef4, pe0):java.lang.Object");
    }
}
