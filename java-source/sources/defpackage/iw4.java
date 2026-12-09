package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class iw4 {
    public static final iw4 d = new iw4(0, 0, null, null, 0, 0, 0, 16777215);
    public final kk4 a;
    public final lm3 b;
    public final yr3 c;

    public iw4(long j, long j2, qe1 qe1Var, pd1 pd1Var, long j3, int i, long j4, int i2) {
        this(new kk4((i2 & 1) != 0 ? b80.l : j, (i2 & 2) != 0 ? lw4.c : j2, (i2 & 4) != 0 ? null : qe1Var, null, null, (i2 & 32) != 0 ? null : pd1Var, null, (i2 & 128) != 0 ? lw4.c : j3, null, null, null, b80.l, null, null), new lm3((32768 & i2) != 0 ? 0 : i, 0, (i2 & 131072) != 0 ? lw4.c : j4, null, null, null, 0, 0, null), null);
    }

    public static iw4 a(iw4 iw4Var, long j, long j2, qe1 qe1Var, pd1 pd1Var, long j3, mf4 mf4Var, long j4, yr2 yr2Var, int i, int i2) {
        long j5;
        long j6;
        yr3 yr3Var = b33.a;
        long c = (i2 & 1) != 0 ? iw4Var.a.a.c() : j;
        long j7 = (i2 & 2) != 0 ? iw4Var.a.b : j2;
        qe1 qe1Var2 = (i2 & 4) != 0 ? iw4Var.a.c : qe1Var;
        kk4 kk4Var = iw4Var.a;
        me1 me1Var = kk4Var.d;
        ne1 ne1Var = kk4Var.e;
        pd1 pd1Var2 = (i2 & 32) != 0 ? kk4Var.f : pd1Var;
        String str = (i2 & 64) != 0 ? kk4Var.g : "tnum";
        long j8 = (i2 & 128) != 0 ? kk4Var.h : j3;
        jx jxVar = kk4Var.i;
        dv4 dv4Var = kk4Var.j;
        du2 du2Var = kk4Var.k;
        long j9 = kk4Var.l;
        yt4 yt4Var = kk4Var.m;
        mf4 mf4Var2 = (i2 & 8192) != 0 ? kk4Var.n : mf4Var;
        ux5 ux5Var = kk4Var.o;
        lm3 lm3Var = iw4Var.b;
        int i3 = lm3Var.a;
        int i4 = (i2 & 65536) != 0 ? lm3Var.b : 1;
        if ((i2 & 131072) != 0) {
            j5 = j9;
            j6 = lm3Var.c;
        } else {
            j5 = j9;
            j6 = j4;
        }
        ev4 ev4Var = lm3Var.d;
        yr3 yr3Var2 = (i2 & 524288) != 0 ? iw4Var.c : yr3Var;
        yr2 yr2Var2 = (i2 & 1048576) != 0 ? lm3Var.f : yr2Var;
        int i5 = (i2 & 2097152) != 0 ? lm3Var.g : i;
        int i6 = (i2 & 4194304) != 0 ? lm3Var.h : 2;
        yv4 yv4Var = lm3Var.i;
        int i7 = i4;
        long c2 = kk4Var.a.c();
        int i8 = b80.m;
        return new iw4(new kk4(g45.a(c, c2) ? kk4Var.a : c != 16 ? new u80(c) : g70.J, j7, qe1Var2, me1Var, ne1Var, pd1Var2, str, j8, jxVar, dv4Var, du2Var, j5, yt4Var, mf4Var2, ux5Var), new lm3(i3, i7, j6, ev4Var, yr3Var2 != null ? yr3Var2.a : null, yr2Var2, i5, i6, yv4Var), yr3Var2);
    }

    public static iw4 d(iw4 iw4Var, long j, long j2, long j3, int i, long j4, int i2) {
        long j5 = (i2 & 2) != 0 ? lw4.c : j2;
        long j6 = (i2 & 128) != 0 ? lw4.c : j3;
        long j7 = b80.l;
        int i3 = (32768 & i2) != 0 ? 0 : i;
        long j8 = (i2 & 131072) != 0 ? lw4.c : j4;
        kk4 a = lk4.a(iw4Var.a, j, null, Float.NaN, j5, null, null, null, null, null, j6, null, null, null, j7, null, null, null);
        lm3 a2 = mm3.a(iw4Var.b, i3, 0, j8, null, null, null, 0, 0, null);
        return (iw4Var.a == a && iw4Var.b == a2) ? iw4Var : new iw4(a, a2);
    }

    public final long b() {
        return this.a.a.c();
    }

    public final boolean c(iw4 iw4Var) {
        if (this != iw4Var) {
            return x92.j(this.b, iw4Var.b) && this.a.a(iw4Var.a);
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iw4)) {
            return false;
        }
        iw4 iw4Var = (iw4) obj;
        return x92.j(this.a, iw4Var.a) && x92.j(this.b, iw4Var.b) && x92.j(this.c, iw4Var.c);
    }

    public final int hashCode() {
        int hashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        yr3 yr3Var = this.c;
        return hashCode + (yr3Var != null ? yr3Var.hashCode() : 0);
    }

    public final String toString() {
        String h = b80.h(b());
        kk4 kk4Var = this.a;
        w00 j = kk4Var.a.j();
        float l = kk4Var.a.l();
        String e = lw4.e(kk4Var.b);
        qe1 qe1Var = kk4Var.c;
        me1 me1Var = kk4Var.d;
        ne1 ne1Var = kk4Var.e;
        pd1 pd1Var = kk4Var.f;
        String str = kk4Var.g;
        String e2 = lw4.e(kk4Var.h);
        jx jxVar = kk4Var.i;
        dv4 dv4Var = kk4Var.j;
        du2 du2Var = kk4Var.k;
        String h2 = b80.h(kk4Var.l);
        yt4 yt4Var = kk4Var.m;
        mf4 mf4Var = kk4Var.n;
        ux5 ux5Var = kk4Var.o;
        lm3 lm3Var = this.b;
        String a = vs4.a(lm3Var.a);
        String a2 = bu4.a(lm3Var.b);
        String e3 = lw4.e(lm3Var.c);
        ev4 ev4Var = lm3Var.d;
        yr2 yr2Var = lm3Var.f;
        String a3 = tr2.a(lm3Var.g);
        String a4 = c32.a(lm3Var.h);
        yv4 yv4Var = lm3Var.i;
        StringBuilder sb = new StringBuilder("TextStyle(color=");
        sb.append(h);
        sb.append(", brush=");
        sb.append(j);
        sb.append(", alpha=");
        sb.append(l);
        sb.append(", fontSize=");
        sb.append(e);
        sb.append(", fontWeight=");
        sb.append(qe1Var);
        sb.append(", fontStyle=");
        sb.append(me1Var);
        sb.append(", fontSynthesis=");
        sb.append(ne1Var);
        sb.append(", fontFamily=");
        sb.append(pd1Var);
        sb.append(", fontFeatureSettings=");
        ru3.y(sb, str, ", letterSpacing=", e2, ", baselineShift=");
        sb.append(jxVar);
        sb.append(", textGeometricTransform=");
        sb.append(dv4Var);
        sb.append(", localeList=");
        sb.append(du2Var);
        sb.append(", background=");
        sb.append(h2);
        sb.append(", textDecoration=");
        sb.append(yt4Var);
        sb.append(", shadow=");
        sb.append(mf4Var);
        sb.append(", drawStyle=");
        sb.append(ux5Var);
        sb.append(", textAlign=");
        sb.append(a);
        sb.append(", textDirection=");
        ru3.y(sb, a2, ", lineHeight=", e3, ", textIndent=");
        sb.append(ev4Var);
        sb.append(", platformStyle=");
        sb.append(this.c);
        sb.append(", lineHeightStyle=");
        sb.append(yr2Var);
        sb.append(", lineBreak=");
        sb.append(a3);
        sb.append(", hyphens=");
        sb.append(a4);
        sb.append(", textMotion=");
        sb.append(yv4Var);
        sb.append(")");
        return sb.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public iw4(defpackage.kk4 r3, defpackage.lm3 r4) {
        /*
            r2 = this;
            r3.getClass()
            mr3 r0 = r4.e
            if (r0 != 0) goto L9
            r0 = 0
            goto Lf
        L9:
            yr3 r1 = new yr3
            r1.<init>(r0)
            r0 = r1
        Lf:
            r2.<init>(r3, r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iw4.<init>(kk4, lm3):void");
    }

    public iw4(kk4 kk4Var, lm3 lm3Var, yr3 yr3Var) {
        this.a = kk4Var;
        this.b = lm3Var;
        this.c = yr3Var;
    }
}
