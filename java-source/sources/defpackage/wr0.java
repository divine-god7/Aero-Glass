package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class wr0 implements Iterator, uc2 {
    public int o = -1;
    public int p;
    public int q;
    public w82 r;
    public int s;
    public final /* synthetic */ xr0 t;

    public wr0(xr0 xr0Var) {
        this.t = xr0Var;
        int y = b33.y(0, 0, xr0Var.a.length());
        this.p = y;
        this.q = y;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001a, code lost:
    
        if (r7 < r4) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a() {
        /*
            r8 = this;
            xr0 r0 = r8.t
            java.lang.CharSequence r1 = r0.a
            int r2 = r8.q
            r3 = 0
            if (r2 >= 0) goto Lf
            r8.o = r3
            r0 = 0
            r8.r = r0
            return
        Lf:
            int r4 = r0.b
            r5 = -1
            r6 = 1
            if (r4 <= 0) goto L1c
            int r7 = r8.s
            int r7 = r7 + r6
            r8.s = r7
            if (r7 >= r4) goto L22
        L1c:
            int r4 = r1.length()
            if (r2 <= r4) goto L36
        L22:
            w82 r0 = new w82
            int r2 = r8.p
            r1.getClass()
            int r1 = r1.length()
            int r1 = r1 - r6
            r0.<init>(r2, r1, r6)
            r8.r = r0
            r8.q = r5
            goto L7b
        L36:
            pg1 r0 = r0.c
            int r2 = r8.q
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object r0 = r0.f(r1, r2)
            dm3 r0 = (defpackage.dm3) r0
            if (r0 != 0) goto L5a
            w82 r0 = new w82
            int r2 = r8.p
            r1.getClass()
            int r1 = r1.length()
            int r1 = r1 - r6
            r0.<init>(r2, r1, r6)
            r8.r = r0
            r8.q = r5
            goto L7b
        L5a:
            java.lang.Object r1 = r0.o
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            java.lang.Object r0 = r0.p
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            int r2 = r8.p
            w82 r2 = defpackage.b33.g0(r2, r1)
            r8.r = r2
            int r1 = r1 + r0
            r8.p = r1
            if (r0 != 0) goto L78
            r3 = r6
        L78:
            int r1 = r1 + r3
            r8.q = r1
        L7b:
            r8.o = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wr0.a():void");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.o == -1) {
            a();
        }
        return this.o == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.o == -1) {
            a();
        }
        if (this.o == 0) {
            kp.u();
            return null;
        }
        w82 w82Var = this.r;
        w82Var.getClass();
        this.r = null;
        this.o = -1;
        return w82Var;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
