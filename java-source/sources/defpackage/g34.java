package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class g34 extends q80 {
    public static final kp r = new kp(26);
    public final bc5 d;
    public final float e;
    public final float f;
    public final m15 g;
    public final float[] h;
    public final float[] i;
    public final float[] j;
    public final ay0 k;
    public final f34 l;
    public final c34 m;
    public final ay0 n;
    public final f34 o;
    public final c34 p;
    public final boolean q;

    /* JADX WARN: Code restructure failed: missing block: B:29:0x01d9, code lost:
    
        if ((((r23 - r11) * r1) - ((r1 - r13) * r3)) >= 0.0f) goto L40;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r26v0 */
    /* JADX WARN: Type inference failed for: r26v1 */
    /* JADX WARN: Type inference failed for: r26v3 */
    /* JADX WARN: Type inference failed for: r44v1 */
    /* JADX WARN: Type inference failed for: r44v2 */
    /* JADX WARN: Type inference failed for: r44v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public g34(java.lang.String r36, float[] r37, defpackage.bc5 r38, float[] r39, defpackage.ay0 r40, defpackage.ay0 r41, float r42, float r43, defpackage.m15 r44, int r45) {
        /*
            Method dump skipped, instructions count: 635
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g34.<init>(java.lang.String, float[], bc5, float[], ay0, ay0, float, float, m15, int):void");
    }

    @Override // defpackage.q80
    public final float a(int i) {
        return this.f;
    }

    @Override // defpackage.q80
    public final float b(int i) {
        return this.e;
    }

    @Override // defpackage.q80
    public final boolean c() {
        return this.q;
    }

    @Override // defpackage.q80
    public final long d(float f, float f2, float f3) {
        double d = f;
        c34 c34Var = this.p;
        float c = (float) c34Var.c(d);
        float c2 = (float) c34Var.c(f2);
        float c3 = (float) c34Var.c(f3);
        float[] fArr = this.i;
        if (fArr.length < 9) {
            return 0L;
        }
        float f4 = (fArr[6] * c3) + (fArr[3] * c2) + (fArr[0] * c);
        float f5 = (fArr[7] * c3) + (fArr[4] * c2) + (fArr[1] * c);
        return (Float.floatToRawIntBits(f4) << 32) | (4294967295L & Float.floatToRawIntBits(f5));
    }

    @Override // defpackage.q80
    public final float e(float f, float f2, float f3) {
        double d = f;
        c34 c34Var = this.p;
        float c = (float) c34Var.c(d);
        float c2 = (float) c34Var.c(f2);
        float c3 = (float) c34Var.c(f3);
        float[] fArr = this.i;
        return (fArr[8] * c3) + (fArr[5] * c2) + (fArr[2] * c);
    }

    @Override // defpackage.q80
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || g34.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        g34 g34Var = (g34) obj;
        if (Float.compare(g34Var.e, this.e) != 0 || Float.compare(g34Var.f, this.f) != 0 || !x92.j(this.d, g34Var.d) || !Arrays.equals(this.h, g34Var.h)) {
            return false;
        }
        m15 m15Var = g34Var.g;
        m15 m15Var2 = this.g;
        if (m15Var2 != null) {
            return x92.j(m15Var2, m15Var);
        }
        if (m15Var == null) {
            return true;
        }
        if (x92.j(this.k, g34Var.k)) {
            return x92.j(this.n, g34Var.n);
        }
        return false;
    }

    @Override // defpackage.q80
    public final long f(float f, float f2, float f3, float f4, q80 q80Var) {
        float[] fArr = this.j;
        float f5 = (fArr[6] * f3) + (fArr[3] * f2) + (fArr[0] * f);
        float f6 = (fArr[7] * f3) + (fArr[4] * f2) + (fArr[1] * f);
        float f7 = (fArr[8] * f3) + (fArr[5] * f2) + (fArr[2] * f);
        c34 c34Var = this.m;
        return x92.a((float) c34Var.c(f5), (float) c34Var.c(f6), (float) c34Var.c(f7), f4, q80Var);
    }

    @Override // defpackage.q80
    public final int hashCode() {
        int hashCode = (Arrays.hashCode(this.h) + ((this.d.hashCode() + (super.hashCode() * 31)) * 31)) * 31;
        float f = this.e;
        int floatToIntBits = (hashCode + (f == 0.0f ? 0 : Float.floatToIntBits(f))) * 31;
        float f2 = this.f;
        int floatToIntBits2 = (floatToIntBits + (f2 == 0.0f ? 0 : Float.floatToIntBits(f2))) * 31;
        m15 m15Var = this.g;
        int hashCode2 = floatToIntBits2 + (m15Var != null ? m15Var.hashCode() : 0);
        if (m15Var != null) {
            return hashCode2;
        }
        return this.n.hashCode() + ((this.k.hashCode() + (hashCode2 * 31)) * 31);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public g34(java.lang.String r19, float[] r20, defpackage.bc5 r21, final defpackage.m15 r22, int r23) {
        /*
            r18 = this;
            r9 = r22
            double r0 = r9.a
            r2 = -4609434218613702656(0xc008000000000000, double:-3.0)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r5 = 0
            r6 = 1
            if (r4 != 0) goto Le
            r4 = r6
            goto Lf
        Le:
            r4 = r5
        Lf:
            double r7 = r9.g
            double r10 = r9.f
            r12 = -4611686018427387904(0xc000000000000000, double:-2.0)
            r14 = 0
            if (r4 == 0) goto L22
            e34 r4 = new e34
            r16 = r2
            r2 = 4
            r4.<init>()
            goto L44
        L22:
            r16 = r2
            int r2 = (r0 > r12 ? 1 : (r0 == r12 ? 0 : -1))
            if (r2 != 0) goto L2f
            e34 r4 = new e34
            r2 = 5
            r4.<init>()
            goto L44
        L2f:
            int r2 = (r10 > r14 ? 1 : (r10 == r14 ? 0 : -1))
            if (r2 != 0) goto L3e
            int r2 = (r7 > r14 ? 1 : (r7 == r14 ? 0 : -1))
            if (r2 != 0) goto L3e
            e34 r4 = new e34
            r2 = 6
            r4.<init>()
            goto L44
        L3e:
            e34 r4 = new e34
            r2 = 7
            r4.<init>()
        L44:
            int r2 = (r0 > r16 ? 1 : (r0 == r16 ? 0 : -1))
            if (r2 != 0) goto L4f
            e34 r0 = new e34
            r0.<init>()
        L4d:
            r6 = r0
            goto L6f
        L4f:
            int r0 = (r0 > r12 ? 1 : (r0 == r12 ? 0 : -1))
            if (r0 != 0) goto L59
            e34 r0 = new e34
            r0.<init>()
            goto L4d
        L59:
            int r0 = (r10 > r14 ? 1 : (r10 == r14 ? 0 : -1))
            if (r0 != 0) goto L68
            int r0 = (r7 > r14 ? 1 : (r7 == r14 ? 0 : -1))
            if (r0 != 0) goto L68
            e34 r0 = new e34
            r1 = 2
            r0.<init>()
            goto L4d
        L68:
            e34 r0 = new e34
            r1 = 3
            r0.<init>()
            goto L4d
        L6f:
            r7 = 0
            r8 = 1065353216(0x3f800000, float:1.0)
            r5 = r4
            r4 = 0
            r0 = r18
            r1 = r19
            r2 = r20
            r3 = r21
            r10 = r23
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g34.<init>(java.lang.String, float[], bc5, m15, int):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public g34(java.lang.String r18, float[] r19, defpackage.bc5 r20, final double r21, float r23, float r24, int r25) {
        /*
            r17 = this;
            r1 = r21
            r3 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            kp r3 = defpackage.g34.r
            if (r0 != 0) goto Lc
            r11 = r3
            goto L13
        Lc:
            d34 r4 = new d34
            r5 = 0
            r4.<init>()
            r11 = r4
        L13:
            if (r0 != 0) goto L17
        L15:
            r12 = r3
            goto L1e
        L17:
            d34 r3 = new d34
            r0 = 1
            r3.<init>()
            goto L15
        L1e:
            m15 r15 = new m15
            r7 = 0
            r9 = 0
            r3 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r5 = 0
            r0 = r15
            r0.<init>(r1, r3, r5, r7, r9)
            r10 = 0
            r6 = r17
            r7 = r18
            r8 = r19
            r9 = r20
            r13 = r23
            r14 = r24
            r16 = r25
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g34.<init>(java.lang.String, float[], bc5, double, float, float, int):void");
    }
}
