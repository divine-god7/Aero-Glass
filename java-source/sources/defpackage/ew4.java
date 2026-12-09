package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ew4 extends m53 {
    public final String a;
    public final iw4 b;
    public final od1 c;
    public final int d;
    public final boolean e;
    public final int f;
    public final int g;

    public ew4(String str, iw4 iw4Var, od1 od1Var, int i, boolean z, int i2, int i3) {
        this.a = str;
        this.b = iw4Var;
        this.c = od1Var;
        this.d = i;
        this.e = z;
        this.f = i2;
        this.g = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ew4)) {
            return false;
        }
        ew4 ew4Var = (ew4) obj;
        return x92.j(this.a, ew4Var.a) && x92.j(this.b, ew4Var.b) && x92.j(this.c, ew4Var.c) && this.d == ew4Var.d && this.e == ew4Var.e && this.f == ew4Var.f && this.g == ew4Var.g;
    }

    @Override // defpackage.m53
    public final f53 h() {
        hw4 hw4Var = new hw4();
        hw4Var.C = this.a;
        hw4Var.D = this.b;
        hw4Var.E = this.c;
        hw4Var.F = this.d;
        hw4Var.G = this.e;
        hw4Var.H = this.f;
        hw4Var.I = this.g;
        return hw4Var;
    }

    public final int hashCode() {
        return (((yk2.c(ru3.c(this.d, (this.c.hashCode() + yk2.d(this.b, this.a.hashCode() * 31, 31)) * 31, 31), 31, this.e) + this.f) * 31) + this.g) * 31;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    @Override // defpackage.m53
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i(defpackage.f53 r11) {
        /*
            r10 = this;
            hw4 r11 = (defpackage.hw4) r11
            r11.getClass()
            iw4 r0 = r11.D
            r1 = 0
            r2 = 1
            iw4 r3 = r10.b
            if (r3 == r0) goto L1a
            kk4 r4 = r3.a
            kk4 r0 = r0.a
            boolean r0 = r4.b(r0)
            if (r0 == 0) goto L18
            goto L1d
        L18:
            r0 = r2
            goto L1e
        L1a:
            r3.getClass()
        L1d:
            r0 = r1
        L1e:
            java.lang.String r4 = r11.C
            java.lang.String r5 = r10.a
            boolean r4 = defpackage.x92.j(r4, r5)
            if (r4 == 0) goto L29
            goto L2f
        L29:
            r11.C = r5
            r1 = 0
            r11.M = r1
            r1 = r2
        L2f:
            iw4 r4 = r11.D
            boolean r4 = r4.c(r3)
            r4 = r4 ^ r2
            r11.D = r3
            int r3 = r11.I
            int r5 = r10.g
            if (r3 == r5) goto L41
            r11.I = r5
            r4 = r2
        L41:
            int r3 = r11.H
            int r5 = r10.f
            if (r3 == r5) goto L4a
            r11.H = r5
            r4 = r2
        L4a:
            boolean r3 = r11.G
            boolean r5 = r10.e
            if (r3 == r5) goto L53
            r11.G = r5
            r4 = r2
        L53:
            od1 r3 = r11.E
            od1 r5 = r10.c
            boolean r3 = defpackage.x92.j(r3, r5)
            if (r3 != 0) goto L60
            r11.E = r5
            r4 = r2
        L60:
            int r3 = r11.F
            int r10 = r10.d
            if (r3 != r10) goto L68
            r2 = r4
            goto L6a
        L68:
            r11.F = r10
        L6a:
            if (r1 != 0) goto L6e
            if (r2 == 0) goto L9a
        L6e:
            km3 r10 = r11.e1()
            java.lang.String r3 = r11.C
            iw4 r4 = r11.D
            od1 r5 = r11.E
            int r6 = r11.F
            boolean r7 = r11.G
            int r8 = r11.H
            int r9 = r11.I
            r10.a = r3
            r10.b = r4
            r10.c = r5
            r10.d = r6
            r10.e = r7
            r10.f = r8
            r10.g = r9
            long r3 = r10.s
            r5 = 2
            long r3 = r3 << r5
            r5 = 2
            long r3 = r3 | r5
            r10.s = r3
            r10.c()
        L9a:
            boolean r10 = r11.B
            if (r10 != 0) goto L9f
            goto Lb9
        L9f:
            if (r1 != 0) goto La7
            if (r0 == 0) goto Laa
            fw4 r10 = r11.L
            if (r10 == 0) goto Laa
        La7:
            defpackage.b33.M(r11)
        Laa:
            if (r1 != 0) goto Lae
            if (r2 == 0) goto Lb4
        Lae:
            defpackage.x92.E(r11)
            defpackage.o35.P(r11)
        Lb4:
            if (r0 == 0) goto Lb9
            defpackage.o35.P(r11)
        Lb9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ew4.i(f53):void");
    }
}
