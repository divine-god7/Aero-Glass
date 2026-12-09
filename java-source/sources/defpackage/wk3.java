package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class wk3 implements s00 {
    public final tl3 b;
    public final s00 c;
    public final pk2 d;

    public wk3(tl3 tl3Var, s00 s00Var, pk2 pk2Var) {
        this.b = tl3Var;
        this.c = s00Var;
        this.d = pk2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0010, code lost:
    
        if ((r11 + r12) > r13) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x001b, code lost:
    
        if (r11 <= 1.0f) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
    
        r3 = true;
     */
    @Override // defpackage.s00
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float a(float r11, float r12, float r13) {
        /*
            r10 = this;
            s00 r0 = r10.c
            float r0 = r0.a(r11, r12, r13)
            r1 = 0
            int r2 = (r11 > r1 ? 1 : (r11 == r1 ? 0 : -1))
            r3 = 0
            r4 = 1
            if (r2 <= 0) goto L14
            float r11 = r11 + r12
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 <= 0) goto L1e
        L12:
            r3 = r4
            goto L1e
        L14:
            float r11 = r11 + r12
            java.util.Map r12 = defpackage.m85.a
            r12 = 1065353216(0x3f800000, float:1.0)
            int r11 = (r11 > r12 ? 1 : (r11 == r12 ? 0 : -1))
            if (r11 > 0) goto L1e
            goto L12
        L1e:
            float r11 = java.lang.Math.abs(r0)
            int r11 = (r11 > r1 ? 1 : (r11 == r1 ? 0 : -1))
            pk2 r12 = defpackage.pk2.p
            li3 r2 = defpackage.li3.p
            pk2 r4 = r10.d
            r5 = -1082130432(0xffffffffbf800000, float:-1.0)
            tl3 r10 = r10.b
            if (r11 != 0) goto L31
            goto L69
        L31:
            if (r3 == 0) goto L69
            if (r4 != r12) goto L46
            il3 r11 = r10.k()
            li3 r11 = r11.e
            if (r11 != r2) goto L46
            int r11 = r10.f
            int r11 = -r11
            int r12 = r10.n()
            int r12 = r12 + r11
            goto L48
        L46:
            int r12 = r10.f
        L48:
            float r11 = (float) r12
            float r11 = r11 * r5
        L4a:
            int r12 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r12 <= 0) goto L59
            int r12 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
            if (r12 >= 0) goto L59
            int r12 = r10.n()
            float r12 = (float) r12
            float r11 = r11 + r12
            goto L4a
        L59:
            int r12 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r12 >= 0) goto L68
            int r12 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
            if (r12 <= 0) goto L68
            int r12 = r10.n()
            float r12 = (float) r12
            float r11 = r11 - r12
            goto L59
        L68:
            return r11
        L69:
            int r11 = r10.f
            tm3 r0 = r10.E
            int r11 = java.lang.Math.abs(r11)
            double r6 = (double) r11
            r8 = 4517329193108106637(0x3eb0c6f7a0b5ed8d, double:1.0E-6)
            int r11 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r11 >= 0) goto L7c
            return r1
        L7c:
            if (r4 != r12) goto L8f
            il3 r11 = r10.k()
            li3 r11 = r11.e
            if (r11 != r2) goto L8f
            int r11 = r10.f
            int r11 = -r11
            int r1 = r10.n()
            int r1 = r1 + r11
            goto L91
        L8f:
            int r1 = r10.f
        L91:
            float r11 = (float) r1
            float r11 = r11 * r5
            if (r4 != r12) goto Lb1
            il3 r12 = r10.k()
            li3 r12 = r12.e
            if (r12 != r2) goto Lb1
            java.lang.Object r12 = r0.getValue()
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 == 0) goto Laa
            goto Lc2
        Laa:
            int r10 = r10.n()
        Lae:
            float r10 = (float) r10
            float r11 = r11 + r10
            goto Lc2
        Lb1:
            java.lang.Object r12 = r0.getValue()
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 == 0) goto Lc2
            int r10 = r10.n()
            goto Lae
        Lc2:
            float r10 = -r13
            float r10 = defpackage.b33.x(r11, r10, r13)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wk3.a(float, float, float):float");
    }
}
