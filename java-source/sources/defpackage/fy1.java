package defpackage;

import android.app.KeyguardManager;
import android.content.Context;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class fy1 extends rq4 implements pg1 {
    public KeyguardManager s;
    public byte t;
    public final /* synthetic */ int u;
    public final /* synthetic */ int v;
    public final /* synthetic */ boolean w;
    public final /* synthetic */ re x;
    public final /* synthetic */ Context y;
    public final /* synthetic */ be5 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fy1(int i, int i2, boolean z, re reVar, Context context, be5 be5Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.u = i;
        this.v = i2;
        this.w = z;
        this.x = reVar;
        this.y = context;
        this.z = be5Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((fy1) r((ne0) obj2, (ai0) obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        return new fy1(this.u, this.v, this.w, this.x, this.y, this.z, ne0Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x00bd, code lost:
    
        if (defpackage.re.a(r11.x, r0, r2, null, null, r11, 12) == r8) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00bf, code lost:
    
        return r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a1, code lost:
    
        if (defpackage.w70.y(450, r11) == r8) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0071, code lost:
    
        if (defpackage.e44.B(r9, r10, r11) == r8) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x004b, code lost:
    
        if (r11.x.e(r11, r0) == r8) goto L36;
     */
    @Override // defpackage.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.Object r12) {
        /*
            r11 = this;
            byte r0 = r11.t
            r1 = 5
            r2 = 4
            r3 = 3
            r4 = 0
            r6 = 2
            r7 = 1
            bi0 r8 = defpackage.bi0.o
            if (r0 == 0) goto L30
            if (r0 == r7) goto L2c
            if (r0 == r6) goto L26
            if (r0 == r3) goto L26
            if (r0 == r2) goto L21
            if (r0 != r1) goto L1b
            defpackage.u42.R(r12)
            goto Lc0
        L1b:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r0)
            return r4
        L21:
            defpackage.u42.R(r12)
            goto La4
        L26:
            android.app.KeyguardManager r0 = r11.s
            defpackage.u42.R(r12)
            goto L74
        L2c:
            defpackage.u42.R(r12)
            goto L4f
        L30:
            defpackage.u42.R(r12)
            int r0 = r11.u
            int r9 = r11.v
            if (r0 <= r9) goto Lc0
            boolean r0 = r11.w
            if (r0 != 0) goto Lc0
            java.lang.Float r0 = new java.lang.Float
            r9 = 0
            r0.<init>(r9)
            r11.t = r7
            re r9 = r11.x
            java.lang.Object r0 = r9.e(r11, r0)
            if (r0 != r8) goto L4f
            goto Lbf
        L4f:
            android.content.Context r0 = r11.y
            java.lang.Class<android.app.KeyguardManager> r9 = android.app.KeyguardManager.class
            java.lang.Object r0 = r0.getSystemService(r9)
            android.app.KeyguardManager r0 = (android.app.KeyguardManager) r0
            hw1 r9 = new hw1
            be5 r10 = r11.z
            r9.<init>(r10, r7)
            po0 r9 = defpackage.o35.W(r9)
            iw1 r10 = new iw1
            r10.<init>(r6, r4, r3)
            r11.s = r0
            r11.t = r6
            java.lang.Object r6 = defpackage.e44.B(r9, r10, r11)
            if (r6 != r8) goto L74
            goto Lbf
        L74:
            if (r0 == 0) goto L97
            boolean r6 = r0.isKeyguardLocked()
            if (r6 != r7) goto L97
            jq1 r6 = new jq1
            r9 = 10
            r6.<init>(r9)
            r11.s = r0
            r11.t = r3
            rh0 r9 = r11.p
            r9.getClass()
            md r9 = defpackage.n63.x(r9)
            java.lang.Object r6 = r9.a(r11, r6)
            if (r6 != r8) goto L74
            goto Lbf
        L97:
            r11.s = r4
            r11.t = r2
            r2 = 450(0x1c2, double:2.223E-321)
            java.lang.Object r0 = defpackage.w70.y(r2, r11)
            if (r0 != r8) goto La4
            goto Lbf
        La4:
            java.lang.Float r0 = new java.lang.Float
            r2 = 1065353216(0x3f800000, float:1.0)
            r0.<init>(r2)
            lm4 r2 = defpackage.qy1.d
            r11.s = r4
            r11.t = r1
            r1 = r0
            re r0 = r11.x
            r3 = 0
            r4 = 0
            r6 = 12
            r5 = r11
            java.lang.Object r0 = defpackage.re.a(r0, r1, r2, r3, r4, r5, r6)
            if (r0 != r8) goto Lc0
        Lbf:
            return r8
        Lc0:
            t45 r0 = defpackage.t45.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fy1.t(java.lang.Object):java.lang.Object");
    }
}
