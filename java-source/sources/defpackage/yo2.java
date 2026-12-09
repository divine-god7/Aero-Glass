package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class yo2 implements ui4 {
    public final /* synthetic */ bp2 a;
    public final /* synthetic */ vi4 b;

    public yo2(bp2 bp2Var, vi4 vi4Var) {
        this.a = bp2Var;
        this.b = vi4Var;
    }

    @Override // defpackage.ui4
    public final float a(float f, float f2) {
        float abs = Math.abs(f2);
        List list = this.a.h().l;
        int i = 0;
        if (!list.isEmpty()) {
            int size = list.size();
            int size2 = list.size();
            int i2 = 0;
            while (i < size2) {
                i2 += ((wo2) list.get(i)).k;
                i++;
            }
            i = i2 / size;
        }
        float f3 = abs - i;
        if (f3 < 0.0f) {
            f3 = 0.0f;
        }
        return Math.signum(f2) * f3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x009d, code lost:
    
        if (java.lang.Math.abs(r8) <= java.lang.Math.abs(r7)) goto L35;
     */
    @Override // defpackage.ui4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float b(float r17) {
        /*
            r16 = this;
            r0 = r16
            bp2 r1 = r0.a
            vo2 r2 = r1.h()
            java.util.List r2 = r2.l
            r3 = r2
            java.util.Collection r3 = (java.util.Collection) r3
            int r3 = r3.size()
            r4 = -8388608(0xffffffffff800000, float:-Infinity)
            r5 = 2139095040(0x7f800000, float:Infinity)
            r6 = 0
            r7 = r4
            r8 = r5
        L18:
            r9 = 0
            r10 = 1
            if (r6 >= r3) goto L81
            java.lang.Object r11 = r2.get(r6)
            wo2 r11 = (defpackage.wo2) r11
            if (r11 == 0) goto L26
            r12 = r11
            goto L27
        L26:
            r12 = 0
        L27:
            if (r12 == 0) goto L2e
            boolean r12 = r12.o
            if (r12 != r10) goto L2e
            goto L7e
        L2e:
            vo2 r10 = r1.h()
            li3 r12 = r10.p
            li3 r13 = defpackage.li3.o
            if (r12 != r13) goto L44
            long r12 = r10.i()
            r14 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r12 = r12 & r14
        L42:
            int r10 = (int) r12
            goto L4c
        L44:
            long r12 = r10.i()
            r10 = 32
            long r12 = r12 >> r10
            goto L42
        L4c:
            vo2 r12 = r1.h()
            int r12 = r12.m
            int r12 = -r12
            vo2 r13 = r1.h()
            int r13 = r13.q
            int r14 = r11.k
            int r11 = r11.j
            vo2 r15 = r1.h()
            int r15 = r15.o
            vi4 r15 = r0.b
            int r10 = r15.p(r10, r14, r12, r13)
            float r10 = (float) r10
            float r11 = (float) r11
            float r11 = r11 - r10
            int r10 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            if (r10 > 0) goto L75
            int r10 = (r11 > r7 ? 1 : (r11 == r7 ? 0 : -1))
            if (r10 <= 0) goto L75
            r7 = r11
        L75:
            int r9 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            if (r9 < 0) goto L7e
            int r9 = (r11 > r8 ? 1 : (r11 == r8 ? 0 : -1))
            if (r9 >= 0) goto L7e
            r8 = r11
        L7e:
            int r6 = r6 + 1
            goto L18
        L81:
            tm3 r0 = r1.f
            java.lang.Object r0 = r0.getValue()
            vo2 r0 = (defpackage.vo2) r0
            tu0 r0 = r0.i
            r1 = r17
            int r0 = defpackage.g37.a(r1, r0)
            if (r0 != 0) goto La0
            float r0 = java.lang.Math.abs(r8)
            float r1 = java.lang.Math.abs(r7)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 > 0) goto La9
            goto La2
        La0:
            if (r0 != r10) goto La4
        La2:
            r7 = r8
            goto La9
        La4:
            r1 = 2
            if (r0 != r1) goto La8
            goto La9
        La8:
            r7 = r9
        La9:
            int r0 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r0 != 0) goto Lae
            goto Lb2
        Lae:
            int r0 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r0 != 0) goto Lb3
        Lb2:
            return r9
        Lb3:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yo2.b(float):float");
    }
}
