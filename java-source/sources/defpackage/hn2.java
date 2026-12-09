package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class hn2 extends f53 implements xk2 {
    public static final fn2 F = new fn2();
    public in2 C;
    public j00 D;
    public li3 E;

    @Override // defpackage.xk2
    public final j33 e(k33 k33Var, d33 d33Var, long j) {
        ar3 e = d33Var.e(j);
        return k33Var.z0(e.o, e.p, t31.o, new f6(e, (byte) 3));
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0038, code lost:
    
        if (r4.E == defpackage.li3.o) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x003f, code lost:
    
        if (r4.E == defpackage.li3.p) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean e1(defpackage.dn2 r5, int r6) {
        /*
            r4 = this;
            r0 = 5
            boolean r0 = defpackage.to6.b(r6, r0)
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L3b
            r0 = 6
            boolean r0 = defpackage.to6.b(r6, r0)
            if (r0 == 0) goto L11
            goto L3b
        L11:
            r0 = 3
            boolean r0 = defpackage.to6.b(r6, r0)
            if (r0 != 0) goto L34
            r0 = 4
            boolean r0 = defpackage.to6.b(r6, r0)
            if (r0 == 0) goto L20
            goto L34
        L20:
            boolean r0 = defpackage.to6.b(r6, r2)
            if (r0 != 0) goto L42
            r0 = 2
            boolean r0 = defpackage.to6.b(r6, r0)
            if (r0 == 0) goto L2e
            goto L42
        L2e:
            java.lang.String r4 = "Lazy list does not support beyond bounds layout for the specified direction"
            defpackage.kp.w(r4)
            return r1
        L34:
            li3 r0 = r4.E
            li3 r3 = defpackage.li3.o
            if (r0 != r3) goto L42
            goto L59
        L3b:
            li3 r0 = r4.E
            li3 r3 = defpackage.li3.p
            if (r0 != r3) goto L42
            goto L59
        L42:
            boolean r6 = r4.f1(r6)
            if (r6 == 0) goto L54
            int r5 = r5.b
            in2 r4 = r4.C
            int r4 = r4.a()
            int r4 = r4 - r2
            if (r5 >= r4) goto L59
            goto L58
        L54:
            int r4 = r5.a
            if (r4 <= 0) goto L59
        L58:
            return r2
        L59:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hn2.e1(dn2, int):boolean");
    }

    public final boolean f1(int i) {
        if (to6.b(i, 1)) {
            return false;
        }
        if (to6.b(i, 2)) {
            return true;
        }
        if (to6.b(i, 5)) {
            return false;
        }
        if (to6.b(i, 6)) {
            return true;
        }
        if (to6.b(i, 3)) {
            int ordinal = x92.X(this).N.ordinal();
            if (ordinal == 0) {
                return false;
            }
            if (ordinal == 1) {
                return true;
            }
            kp.r();
            return false;
        }
        if (!to6.b(i, 4)) {
            kp.w("Lazy list does not support beyond bounds layout for the specified direction");
            return false;
        }
        int ordinal2 = x92.X(this).N.ordinal();
        if (ordinal2 == 0) {
            return true;
        }
        if (ordinal2 == 1) {
            return false;
        }
        kp.r();
        return false;
    }
}
