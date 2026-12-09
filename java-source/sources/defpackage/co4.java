package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class co4 {
    public final zb0 a;
    public final hc2 b;
    public final pl5 c;
    public final co4[] d;
    public boolean e;
    public String f;
    public String g;

    public co4(zb0 zb0Var, hc2 hc2Var, pl5 pl5Var, co4[] co4VarArr) {
        zb0Var.getClass();
        this.a = zb0Var;
        this.b = hc2Var;
        this.c = pl5Var;
        this.d = co4VarArr;
        int ordinal = pl5Var.ordinal();
        if (co4VarArr != null) {
            co4 co4Var = co4VarArr[ordinal];
            if (co4Var == null && co4Var == this) {
                return;
            }
            co4VarArr[ordinal] = this;
        }
    }

    public final co4 a(yb4 yb4Var) {
        co4 co4Var;
        yb4Var.getClass();
        hc2 hc2Var = this.b;
        pl5 c = wo6.c(hc2Var, yb4Var);
        char c2 = c.o;
        zb0 zb0Var = this.a;
        zb0Var.c(c2);
        zb0Var.o = true;
        String str = this.f;
        if (str != null) {
            String str2 = this.g;
            if (str2 == null) {
                str2 = yb4Var.b();
            }
            zb0Var.b();
            zb0Var.d(str);
            zb0Var.c(':');
            j(str2);
            this.f = null;
            this.g = null;
        }
        if (this.c == c) {
            return this;
        }
        co4[] co4VarArr = this.d;
        return (co4VarArr == null || (co4Var = co4VarArr[c.ordinal()]) == null) ? new co4(zb0Var, hc2Var, c, co4VarArr) : co4Var;
    }

    public final void b(yb4 yb4Var, int i) {
        yb4Var.getClass();
        int ordinal = this.c.ordinal();
        zb0 zb0Var = this.a;
        boolean z = true;
        if (ordinal == 1) {
            if (!zb0Var.o) {
                zb0Var.c(',');
            }
            zb0Var.b();
            return;
        }
        if (ordinal == 2) {
            if (zb0Var.o) {
                this.e = true;
                zb0Var.b();
                return;
            }
            if (i % 2 == 0) {
                zb0Var.c(',');
                zb0Var.b();
            } else {
                zb0Var.c(':');
                zb0Var.e();
                z = false;
            }
            this.e = z;
            return;
        }
        if (ordinal != 3) {
            if (!zb0Var.o) {
                zb0Var.c(',');
            }
            zb0Var.b();
            u26.b(this.b, yb4Var);
            j(yb4Var.e(i));
            zb0Var.c(':');
            zb0Var.e();
            return;
        }
        if (i == 0) {
            this.e = true;
        }
        if (i == 1) {
            zb0Var.c(',');
            zb0Var.e();
            this.e = false;
        }
    }

    public final void c(int i) {
        if (this.e) {
            j(String.valueOf(i));
        } else {
            ((v90) this.a.p).q(String.valueOf(i));
        }
    }

    public final void d(long j) {
        if (this.e) {
            j(String.valueOf(j));
        } else {
            ((v90) this.a.p).q(String.valueOf(j));
        }
    }

    public final void e(yb4 yb4Var, int i, long j) {
        yb4Var.getClass();
        b(yb4Var, i);
        d(j);
    }

    public final void f() {
        zb0 zb0Var = this.a;
        zb0Var.getClass();
        ((v90) zb0Var.p).q("null");
    }

    public final void g(yb4 yb4Var, int i, bd2 bd2Var, Object obj) {
        yb4Var.getClass();
        bd2Var.getClass();
        yb4Var.getClass();
        bd2Var.getClass();
        b(yb4Var, i);
        if (bd2Var.c().h()) {
            i(bd2Var, obj);
        } else if (obj == null) {
            f();
        } else {
            i(bd2Var, obj);
        }
    }

    public final void h(yb4 yb4Var, int i, bd2 bd2Var, Object obj) {
        yb4Var.getClass();
        bd2Var.getClass();
        b(yb4Var, i);
        i(bd2Var, obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i(defpackage.bd2 r5, java.lang.Object r6) {
        /*
            r4 = this;
            r5.getClass()
            hc2 r0 = r4.b
            ki0 r0 = r0.a
            java.lang.Object r1 = r0.p
            n60 r1 = (defpackage.n60) r1
            int r1 = r1.ordinal()
            if (r1 == 0) goto L5f
            r2 = 1
            if (r1 == r2) goto L1c
            r0 = 2
            if (r1 != r0) goto L18
            goto L5f
        L18:
            defpackage.g24.c()
            return
        L1c:
            yb4 r1 = r5.c()
            j46 r1 = r1.c()
            uo4 r2 = defpackage.uo4.b
            boolean r2 = defpackage.x92.j(r1, r2)
            if (r2 != 0) goto L34
            uo4 r2 = defpackage.uo4.e
            boolean r1 = defpackage.x92.j(r1, r2)
            if (r1 == 0) goto L5f
        L34:
            yb4 r1 = r5.c()
            r1.getClass()
            java.util.List r1 = r1.getAnnotations()
            java.util.Iterator r1 = r1.iterator()
        L43:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L5a
            java.lang.Object r2 = r1.next()
            java.lang.annotation.Annotation r2 = (java.lang.annotation.Annotation) r2
            boolean r3 = r2 instanceof defpackage.ic2
            if (r3 == 0) goto L43
            ic2 r2 = (defpackage.ic2) r2
            java.lang.String r0 = r2.discriminator()
            goto L60
        L5a:
            java.lang.Object r0 = r0.r
            java.lang.String r0 = (java.lang.String) r0
            goto L60
        L5f:
            r0 = 0
        L60:
            if (r0 == 0) goto L6e
            yb4 r1 = r5.c()
            java.lang.String r1 = r1.b()
            r4.f = r0
            r4.g = r1
        L6e:
            r5.d(r4, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.co4.i(bd2, java.lang.Object):void");
    }

    public final void j(String str) {
        str.getClass();
        this.a.d(str);
    }

    public final void k(yb4 yb4Var) {
        yb4Var.getClass();
        zb0 zb0Var = this.a;
        zb0Var.getClass();
        zb0Var.o = false;
        zb0Var.c(this.c.p);
    }

    public final boolean l(yb4 yb4Var) {
        return false;
    }
}
