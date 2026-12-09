package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public class ld0 {
    public final q80 a;
    public final q80 b;
    public final q80 c;
    public final float[] d;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ld0(defpackage.q80 r10, defpackage.q80 r11, int r12) {
        /*
            r9 = this;
            long r0 = r10.b
            r2 = 12884901888(0x300000000, double:6.365987373E-314)
            boolean r0 = defpackage.b33.F(r0, r2)
            if (r0 == 0) goto L12
            q80 r0 = defpackage.n63.g(r10)
            goto L13
        L12:
            r0 = r10
        L13:
            long r4 = r11.b
            boolean r1 = defpackage.b33.F(r4, r2)
            if (r1 == 0) goto L20
            q80 r1 = defpackage.n63.g(r11)
            goto L21
        L20:
            r1 = r11
        L21:
            float[] r4 = defpackage.ux5.h
            r5 = 3
            r6 = 0
            if (r12 != r5) goto L6d
            long r7 = r10.b
            boolean r12 = defpackage.b33.F(r7, r2)
            long r7 = r11.b
            boolean r2 = defpackage.b33.F(r7, r2)
            if (r12 == 0) goto L38
            if (r2 == 0) goto L38
            goto L6d
        L38:
            if (r12 != 0) goto L3c
            if (r2 == 0) goto L6d
        L3c:
            if (r12 == 0) goto L3f
            goto L40
        L3f:
            r10 = r11
        L40:
            g34 r10 = (defpackage.g34) r10
            bc5 r10 = r10.d
            if (r12 == 0) goto L4b
            float[] r12 = r10.a()
            goto L4c
        L4b:
            r12 = r4
        L4c:
            if (r2 == 0) goto L52
            float[] r4 = r10.a()
        L52:
            r10 = 0
            r2 = r12[r10]
            r3 = r4[r10]
            float r2 = r2 / r3
            r3 = 1
            r6 = r12[r3]
            r7 = r4[r3]
            float r6 = r6 / r7
            r7 = 2
            r12 = r12[r7]
            r4 = r4[r7]
            float r12 = r12 / r4
            float[] r4 = new float[r5]
            r4[r10] = r2
            r4[r3] = r6
            r4[r7] = r12
            r6 = r4
        L6d:
            r9.<init>(r11, r0, r1, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ld0.<init>(q80, q80, int):void");
    }

    public long a(long j) {
        float g = b80.g(j);
        float f = b80.f(j);
        float d = b80.d(j);
        float c = b80.c(j);
        q80 q80Var = this.b;
        long d2 = q80Var.d(g, f, d);
        float intBitsToFloat = Float.intBitsToFloat((int) (d2 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (d2 & 4294967295L));
        float e = q80Var.e(g, f, d);
        float[] fArr = this.d;
        if (fArr != null) {
            intBitsToFloat *= fArr[0];
            intBitsToFloat2 *= fArr[1];
            e *= fArr[2];
        }
        float f2 = intBitsToFloat;
        float f3 = intBitsToFloat2;
        return this.c.f(f2, f3, e, c, this.a);
    }

    public ld0(q80 q80Var, q80 q80Var2, q80 q80Var3, float[] fArr) {
        this.a = q80Var;
        this.b = q80Var2;
        this.c = q80Var3;
        this.d = fArr;
    }
}
