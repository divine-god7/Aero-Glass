package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class wx4 {
    public static final /* synthetic */ long b = cq.a.objectFieldOffset(wx4.class.getDeclaredField("_size$volatile"));
    private volatile /* synthetic */ int _size$volatile;
    public g51[] a;

    public final void a(g51 g51Var) {
        g51Var.d((h51) this);
        g51[] g51VarArr = this.a;
        if (g51VarArr == null) {
            g51VarArr = new g51[4];
            this.a = g51VarArr;
        } else if (b() >= g51VarArr.length) {
            g51VarArr = (g51[]) Arrays.copyOf(g51VarArr, b() * 2);
            this.a = g51VarArr;
        }
        int b2 = b();
        cq.a.putIntVolatile(this, b, b2 + 1);
        g51VarArr[b2] = g51Var;
        g51Var.p = b2;
        d(b2);
    }

    public final int b() {
        return cq.a.getIntVolatile(this, b);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0062, code lost:
    
        if (r5.compareTo(r6) < 0) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.g51 c(int r8) {
        /*
            r7 = this;
            g51[] r0 = r7.a
            r0.getClass()
            int r1 = r7.b()
            r2 = -1
            int r1 = r1 + r2
            sun.misc.Unsafe r3 = defpackage.cq.a
            long r4 = defpackage.wx4.b
            r3.putIntVolatile(r7, r4, r1)
            int r1 = r7.b()
            if (r8 >= r1) goto L7c
            int r1 = r7.b()
            r7.e(r8, r1)
            int r1 = r8 + (-1)
            int r1 = r1 / 2
            if (r8 <= 0) goto L3c
            r3 = r0[r8]
            r3.getClass()
            r4 = r0[r1]
            r4.getClass()
            int r3 = r3.compareTo(r4)
            if (r3 >= 0) goto L3c
            r7.e(r8, r1)
            r7.d(r1)
            goto L7c
        L3c:
            int r1 = r8 * 2
            int r3 = r1 + 1
            int r4 = r7.b()
            if (r3 < r4) goto L47
            goto L7c
        L47:
            g51[] r4 = r7.a
            r4.getClass()
            int r1 = r1 + 2
            int r5 = r7.b()
            if (r1 >= r5) goto L65
            r5 = r4[r1]
            r5.getClass()
            r6 = r4[r3]
            r6.getClass()
            int r5 = r5.compareTo(r6)
            if (r5 >= 0) goto L65
            goto L66
        L65:
            r1 = r3
        L66:
            r3 = r4[r8]
            r3.getClass()
            r4 = r4[r1]
            r4.getClass()
            int r3 = r3.compareTo(r4)
            if (r3 > 0) goto L77
            goto L7c
        L77:
            r7.e(r8, r1)
            r8 = r1
            goto L3c
        L7c:
            int r8 = r7.b()
            r8 = r0[r8]
            r8.getClass()
            r1 = 0
            r8.d(r1)
            r8.p = r2
            int r7 = r7.b()
            r0[r7] = r1
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wx4.c(int):g51");
    }

    public final void d(int i) {
        while (i > 0) {
            g51[] g51VarArr = this.a;
            g51VarArr.getClass();
            int i2 = (i - 1) / 2;
            g51 g51Var = g51VarArr[i2];
            g51Var.getClass();
            g51 g51Var2 = g51VarArr[i];
            g51Var2.getClass();
            if (g51Var.compareTo(g51Var2) <= 0) {
                return;
            }
            e(i, i2);
            i = i2;
        }
    }

    public final void e(int i, int i2) {
        g51[] g51VarArr = this.a;
        g51VarArr.getClass();
        g51 g51Var = g51VarArr[i2];
        g51Var.getClass();
        g51 g51Var2 = g51VarArr[i];
        g51Var2.getClass();
        g51VarArr[i] = g51Var;
        g51VarArr[i2] = g51Var2;
        g51Var.p = i;
        g51Var2.p = i2;
    }
}
