package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class hq0 implements aa3 {
    public final tl3 o;
    public final li3 p;
    public final pk2 q;

    public hq0(tl3 tl3Var, li3 li3Var, pk2 pk2Var) {
        this.o = tl3Var;
        this.p = li3Var;
        this.q = pk2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009c  */
    @Override // defpackage.aa3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long F0(int r13, long r14) {
        /*
            r12 = this;
            r0 = 1
            if (r13 != r0) goto Lbe
            tl3 r13 = r12.o
            kl3 r1 = r13.d
            pq0 r2 = r13.k
            kl3 r3 = r13.d
            pm3 r1 = r1.c
            float r1 = r1.h()
            float r1 = java.lang.Math.abs(r1)
            double r4 = (double) r1
            r6 = 4517329193108106637(0x3eb0c6f7a0b5ed8d, double:1.0E-6)
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 <= 0) goto Lbe
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r1 = 32
            li3 r6 = r12.p
            li3 r7 = defpackage.li3.p
            if (r6 != r7) goto L34
            long r8 = r14 >> r1
        L2e:
            int r8 = (int) r8
            float r8 = java.lang.Float.intBitsToFloat(r8)
            goto L37
        L34:
            long r8 = r14 & r4
            goto L2e
        L37:
            float r8 = java.lang.Math.abs(r8)
            r9 = 0
            int r8 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1))
            if (r8 <= 0) goto Lbe
            il3 r8 = r13.k()
            pm3 r10 = r3.c
            float r10 = r10.h()
            int r13 = r13.m()
            float r13 = (float) r13
            float r10 = r10 * r13
            int r13 = r8.b
            int r8 = r8.c
            int r13 = r13 + r8
            float r13 = (float) r13
            pm3 r8 = r3.c
            float r8 = r8.h()
            float r8 = java.lang.Math.signum(r8)
            float r8 = -r8
            float r13 = r13 * r8
            float r13 = r13 + r10
            pm3 r3 = r3.c
            float r3 = r3.h()
            int r3 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
            if (r3 <= 0) goto L70
            r11 = r10
            r10 = r13
            r13 = r11
        L70:
            if (r6 != r7) goto L7a
            long r8 = r14 >> r1
        L74:
            int r3 = (int) r8
            float r3 = java.lang.Float.intBitsToFloat(r3)
            goto L7d
        L7a:
            long r8 = r14 & r4
            goto L74
        L7d:
            float r13 = defpackage.b33.x(r3, r10, r13)
            if (r6 != r7) goto L92
            pk2 r12 = r12.q
            pk2 r3 = defpackage.pk2.p
            if (r12 != r3) goto L8a
            goto L8b
        L8a:
            r0 = 0
        L8b:
            if (r0 == 0) goto L92
            float r12 = r2.e(r13)
            goto L98
        L92:
            float r12 = -r13
            float r12 = r2.e(r12)
            float r12 = -r12
        L98:
            if (r6 != r7) goto L9c
            r13 = r12
            goto La3
        L9c:
            long r2 = r14 >> r1
            int r13 = (int) r2
            float r13 = java.lang.Float.intBitsToFloat(r13)
        La3:
            li3 r0 = defpackage.li3.o
            if (r6 != r0) goto La8
            goto Lae
        La8:
            long r14 = r14 & r4
            int r12 = (int) r14
            float r12 = java.lang.Float.intBitsToFloat(r12)
        Lae:
            int r13 = java.lang.Float.floatToRawIntBits(r13)
            long r13 = (long) r13
            int r12 = java.lang.Float.floatToRawIntBits(r12)
            long r2 = (long) r12
            long r12 = r13 << r1
            long r14 = r2 & r4
            long r12 = r12 | r14
            return r12
        Lbe:
            r12 = 0
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hq0.F0(int, long):long");
    }

    @Override // defpackage.aa3
    public final Object V(long j, long j2, ne0 ne0Var) {
        return z65.a(this.p == li3.o ? z65.b(j2, 0.0f, 0.0f, 2) : z65.b(j2, 0.0f, 0.0f, 1));
    }

    @Override // defpackage.aa3
    public final long X(int i, long j, long j2) {
        if (i != 2) {
            return 0L;
        }
        if (Float.intBitsToFloat((int) (this.p == li3.p ? j2 >> 32 : 4294967295L & j2)) == 0.0f) {
            return 0L;
        }
        throw new CancellationException("Scroll cancelled");
    }
}
