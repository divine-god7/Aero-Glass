package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class kk4 implements ng {
    public final cv4 a;
    public final long b;
    public final qe1 c;
    public final me1 d;
    public final ne1 e;
    public final pd1 f;
    public final String g;
    public final long h;
    public final jx i;
    public final dv4 j;
    public final du2 k;
    public final long l;
    public final yt4 m;
    public final mf4 n;
    public final ux5 o;

    public kk4(long j, long j2, qe1 qe1Var, me1 me1Var, ne1 ne1Var, pd1 pd1Var, String str, long j3, jx jxVar, dv4 dv4Var, du2 du2Var, long j4, yt4 yt4Var, mf4 mf4Var, int i) {
        this((i & 1) != 0 ? b80.l : j, (i & 2) != 0 ? lw4.c : j2, (i & 4) != 0 ? null : qe1Var, (i & 8) != 0 ? null : me1Var, (i & 16) != 0 ? null : ne1Var, (i & 32) != 0 ? null : pd1Var, (i & 64) != 0 ? null : str, (i & 128) != 0 ? lw4.c : j3, (i & 256) != 0 ? null : jxVar, (i & 512) != 0 ? null : dv4Var, (i & 1024) != 0 ? null : du2Var, (i & 2048) != 0 ? b80.l : j4, (i & 4096) != 0 ? null : yt4Var, (i & 8192) != 0 ? null : mf4Var);
    }

    public final boolean a(kk4 kk4Var) {
        if (this == kk4Var) {
            return true;
        }
        if (!lw4.a(this.b, kk4Var.b) || !x92.j(this.c, kk4Var.c) || !x92.j(this.d, kk4Var.d) || !x92.j(this.e, kk4Var.e) || !x92.j(this.f, kk4Var.f) || !x92.j(this.g, kk4Var.g) || !lw4.a(this.h, kk4Var.h) || !x92.j(this.i, kk4Var.i) || !x92.j(this.j, kk4Var.j) || !x92.j(this.k, kk4Var.k)) {
            return false;
        }
        long j = kk4Var.l;
        int i = b80.m;
        return g45.a(this.l, j);
    }

    public final boolean b(kk4 kk4Var) {
        return x92.j(this.a, kk4Var.a) && x92.j(this.m, kk4Var.m) && x92.j(this.n, kk4Var.n) && x92.j(this.o, kk4Var.o);
    }

    public final kk4 c(kk4 kk4Var) {
        if (kk4Var == null) {
            return this;
        }
        cv4 cv4Var = kk4Var.a;
        return lk4.a(this, cv4Var.c(), cv4Var.j(), cv4Var.l(), kk4Var.b, kk4Var.c, kk4Var.d, kk4Var.e, kk4Var.f, kk4Var.g, kk4Var.h, kk4Var.i, kk4Var.j, kk4Var.k, kk4Var.l, kk4Var.m, kk4Var.n, kk4Var.o);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kk4)) {
            return false;
        }
        kk4 kk4Var = (kk4) obj;
        return a(kk4Var) && b(kk4Var);
    }

    public final int hashCode() {
        cv4 cv4Var = this.a;
        long c = cv4Var.c();
        int i = b80.m;
        int hashCode = Long.hashCode(c) * 31;
        w00 j = cv4Var.j();
        int hashCode2 = (Float.hashCode(cv4Var.l()) + ((hashCode + (j != null ? j.hashCode() : 0)) * 31)) * 31;
        mw4[] mw4VarArr = lw4.b;
        int b = yk2.b(hashCode2, 31, this.b);
        qe1 qe1Var = this.c;
        int i2 = (b + (qe1Var != null ? qe1Var.o : 0)) * 31;
        me1 me1Var = this.d;
        int hashCode3 = (i2 + (me1Var != null ? Integer.hashCode(me1Var.a) : 0)) * 31;
        ne1 ne1Var = this.e;
        int hashCode4 = (hashCode3 + (ne1Var != null ? Integer.hashCode(ne1Var.a) : 0)) * 31;
        pd1 pd1Var = this.f;
        int hashCode5 = (hashCode4 + (pd1Var != null ? pd1Var.hashCode() : 0)) * 31;
        String str = this.g;
        int b2 = yk2.b((hashCode5 + (str != null ? str.hashCode() : 0)) * 31, 31, this.h);
        jx jxVar = this.i;
        int hashCode6 = (b2 + (jxVar != null ? Float.hashCode(jxVar.a) : 0)) * 31;
        dv4 dv4Var = this.j;
        int hashCode7 = (hashCode6 + (dv4Var != null ? dv4Var.hashCode() : 0)) * 31;
        du2 du2Var = this.k;
        int b3 = yk2.b((hashCode7 + (du2Var != null ? du2Var.o.hashCode() : 0)) * 31, 31, this.l);
        yt4 yt4Var = this.m;
        int i3 = (b3 + (yt4Var != null ? yt4Var.a : 0)) * 31;
        mf4 mf4Var = this.n;
        int hashCode8 = (i3 + (mf4Var != null ? mf4Var.hashCode() : 0)) * 961;
        ux5 ux5Var = this.o;
        return hashCode8 + (ux5Var != null ? ux5Var.hashCode() : 0);
    }

    public final String toString() {
        cv4 cv4Var = this.a;
        String h = b80.h(cv4Var.c());
        w00 j = cv4Var.j();
        float l = cv4Var.l();
        String e = lw4.e(this.b);
        String e2 = lw4.e(this.h);
        String h2 = b80.h(this.l);
        StringBuilder sb = new StringBuilder("SpanStyle(color=");
        sb.append(h);
        sb.append(", brush=");
        sb.append(j);
        sb.append(", alpha=");
        sb.append(l);
        sb.append(", fontSize=");
        sb.append(e);
        sb.append(", fontWeight=");
        sb.append(this.c);
        sb.append(", fontStyle=");
        sb.append(this.d);
        sb.append(", fontSynthesis=");
        sb.append(this.e);
        sb.append(", fontFamily=");
        sb.append(this.f);
        sb.append(", fontFeatureSettings=");
        ru3.y(sb, this.g, ", letterSpacing=", e2, ", baselineShift=");
        sb.append(this.i);
        sb.append(", textGeometricTransform=");
        sb.append(this.j);
        sb.append(", localeList=");
        sb.append(this.k);
        sb.append(", background=");
        sb.append(h2);
        sb.append(", textDecoration=");
        sb.append(this.m);
        sb.append(", shadow=");
        sb.append(this.n);
        sb.append(", platformStyle=null, drawStyle=");
        sb.append(this.o);
        sb.append(")");
        return sb.toString();
    }

    public kk4(cv4 cv4Var, long j, qe1 qe1Var, me1 me1Var, ne1 ne1Var, pd1 pd1Var, String str, long j2, jx jxVar, dv4 dv4Var, du2 du2Var, long j3, yt4 yt4Var, mf4 mf4Var, ux5 ux5Var) {
        this.a = cv4Var;
        this.b = j;
        this.c = qe1Var;
        this.d = me1Var;
        this.e = ne1Var;
        this.f = pd1Var;
        this.g = str;
        this.h = j2;
        this.i = jxVar;
        this.j = dv4Var;
        this.k = du2Var;
        this.l = j3;
        this.m = yt4Var;
        this.n = mf4Var;
        this.o = ux5Var;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public kk4(long r23, long r25, defpackage.qe1 r27, defpackage.me1 r28, defpackage.ne1 r29, defpackage.pd1 r30, java.lang.String r31, long r32, defpackage.jx r34, defpackage.dv4 r35, defpackage.du2 r36, long r37, defpackage.yt4 r39, defpackage.mf4 r40) {
        /*
            r22 = this;
            r0 = r23
            r2 = 16
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto Lf
            u80 r2 = new u80
            r2.<init>(r0)
        Ld:
            r4 = r2
            goto L12
        Lf:
            g70 r2 = defpackage.g70.J
            goto Ld
        L12:
            r21 = 0
            r3 = r22
            r5 = r25
            r7 = r27
            r8 = r28
            r9 = r29
            r10 = r30
            r11 = r31
            r12 = r32
            r14 = r34
            r15 = r35
            r16 = r36
            r17 = r37
            r19 = r39
            r20 = r40
            r3.<init>(r4, r5, r7, r8, r9, r10, r11, r12, r14, r15, r16, r17, r19, r20, r21)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kk4.<init>(long, long, qe1, me1, ne1, pd1, java.lang.String, long, jx, dv4, du2, long, yt4, mf4):void");
    }
}
