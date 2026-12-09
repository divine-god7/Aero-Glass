package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class eh1 {
    public final /* synthetic */ byte a;
    public int b;
    public int c;
    public int d;
    public Object e;

    public /* synthetic */ eh1(int i, int i2, int i3, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = obj;
    }

    public static final void x(int i) {
        if ((i & 3) == 0) {
            return;
        }
        g24.f("Failed to parse the message.");
    }

    public static final void y(int i) {
        if ((i & 7) == 0) {
            return;
        }
        g24.f("Failed to parse the message.");
    }

    public ir5 A() {
        s(2);
        return ((lr5) this.e).x();
    }

    public void B(os5 os5Var) {
        int k;
        lr5 lr5Var = (lr5) this.e;
        int i = this.b & 7;
        if (i == 1) {
            do {
                os5Var.add(Double.valueOf(lr5Var.n()));
                if (lr5Var.c()) {
                    return;
                } else {
                    k = lr5Var.k();
                }
            } while (k == this.b);
            this.d = k;
            return;
        }
        if (i != 2) {
            g24.i();
            return;
        }
        int z = lr5Var.z();
        y(z);
        int d = lr5Var.d() + z;
        while (lr5Var.d() < d) {
            os5Var.add(Double.valueOf(lr5Var.n()));
        }
        w(d);
    }

    public void C(os5 os5Var) {
        int k;
        lr5 lr5Var = (lr5) this.e;
        int i = this.b & 7;
        if (i == 2) {
            int z = lr5Var.z();
            x(z);
            int d = lr5Var.d() + z;
            while (lr5Var.d() < d) {
                os5Var.add(Float.valueOf(lr5Var.o()));
            }
            w(d);
            return;
        }
        if (i != 5) {
            g24.i();
            return;
        }
        do {
            os5Var.add(Float.valueOf(lr5Var.o()));
            if (lr5Var.c()) {
                return;
            } else {
                k = lr5Var.k();
            }
        } while (k == this.b);
        this.d = k;
    }

    public void D(os5 os5Var) {
        int k;
        int i;
        lr5 lr5Var = (lr5) this.e;
        boolean z = os5Var instanceof us5;
        int i2 = this.b;
        if (z) {
            us5 us5Var = (us5) os5Var;
            int i3 = i2 & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    g24.i();
                    return;
                }
                int d = lr5Var.d() + lr5Var.z();
                while (lr5Var.d() < d) {
                    us5Var.f(lr5Var.p());
                }
                w(d);
                return;
            }
            do {
                us5Var.f(lr5Var.p());
                if (lr5Var.c()) {
                    return;
                } else {
                    i = lr5Var.k();
                }
            } while (i == this.b);
        } else {
            int i4 = i2 & 7;
            if (i4 != 0) {
                if (i4 != 2) {
                    g24.i();
                    return;
                }
                int d2 = lr5Var.d() + lr5Var.z();
                while (lr5Var.d() < d2) {
                    os5Var.add(Long.valueOf(lr5Var.p()));
                }
                w(d2);
                return;
            }
            do {
                os5Var.add(Long.valueOf(lr5Var.p()));
                if (lr5Var.c()) {
                    return;
                } else {
                    k = lr5Var.k();
                }
            } while (k == this.b);
            i = k;
        }
        this.d = i;
    }

    public ca4 a(int i) {
        return new ca4(g46.a((qv4) this.e, i), i, 1L);
    }

    public int b() {
        return this.d - this.c;
    }

    public void c(os5 os5Var) {
        int k;
        int i;
        lr5 lr5Var = (lr5) this.e;
        boolean z = os5Var instanceof us5;
        int i2 = this.b;
        if (z) {
            us5 us5Var = (us5) os5Var;
            int i3 = i2 & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    g24.i();
                    return;
                }
                int d = lr5Var.d() + lr5Var.z();
                while (lr5Var.d() < d) {
                    us5Var.f(lr5Var.q());
                }
                w(d);
                return;
            }
            do {
                us5Var.f(lr5Var.q());
                if (lr5Var.c()) {
                    return;
                } else {
                    i = lr5Var.k();
                }
            } while (i == this.b);
        } else {
            int i4 = i2 & 7;
            if (i4 != 0) {
                if (i4 != 2) {
                    g24.i();
                    return;
                }
                int d2 = lr5Var.d() + lr5Var.z();
                while (lr5Var.d() < d2) {
                    os5Var.add(Long.valueOf(lr5Var.q()));
                }
                w(d2);
                return;
            }
            do {
                os5Var.add(Long.valueOf(lr5Var.q()));
                if (lr5Var.c()) {
                    return;
                } else {
                    k = lr5Var.k();
                }
            } while (k == this.b);
            i = k;
        }
        this.d = i;
    }

    public void d(os5 os5Var) {
        int k;
        int i;
        lr5 lr5Var = (lr5) this.e;
        boolean z = os5Var instanceof es5;
        int i2 = this.b;
        if (z) {
            es5 es5Var = (es5) os5Var;
            int i3 = i2 & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    g24.i();
                    return;
                }
                int d = lr5Var.d() + lr5Var.z();
                while (lr5Var.d() < d) {
                    es5Var.f(lr5Var.r());
                }
                w(d);
                return;
            }
            do {
                es5Var.f(lr5Var.r());
                if (lr5Var.c()) {
                    return;
                } else {
                    i = lr5Var.k();
                }
            } while (i == this.b);
        } else {
            int i4 = i2 & 7;
            if (i4 != 0) {
                if (i4 != 2) {
                    g24.i();
                    return;
                }
                int d2 = lr5Var.d() + lr5Var.z();
                while (lr5Var.d() < d2) {
                    os5Var.add(Integer.valueOf(lr5Var.r()));
                }
                w(d2);
                return;
            }
            do {
                os5Var.add(Integer.valueOf(lr5Var.r()));
                if (lr5Var.c()) {
                    return;
                } else {
                    k = lr5Var.k();
                }
            } while (k == this.b);
            i = k;
        }
        this.d = i;
    }

    public void e(os5 os5Var) {
        int k;
        int i;
        lr5 lr5Var = (lr5) this.e;
        boolean z = os5Var instanceof us5;
        int i2 = this.b;
        if (z) {
            us5 us5Var = (us5) os5Var;
            int i3 = i2 & 7;
            if (i3 != 1) {
                if (i3 != 2) {
                    g24.i();
                    return;
                }
                int z2 = lr5Var.z();
                y(z2);
                int d = lr5Var.d() + z2;
                while (lr5Var.d() < d) {
                    us5Var.f(lr5Var.s());
                }
                w(d);
                return;
            }
            do {
                us5Var.f(lr5Var.s());
                if (lr5Var.c()) {
                    return;
                } else {
                    i = lr5Var.k();
                }
            } while (i == this.b);
        } else {
            int i4 = i2 & 7;
            if (i4 != 1) {
                if (i4 != 2) {
                    g24.i();
                    return;
                }
                int z3 = lr5Var.z();
                y(z3);
                int d2 = lr5Var.d() + z3;
                while (lr5Var.d() < d2) {
                    os5Var.add(Long.valueOf(lr5Var.s()));
                }
                w(d2);
                return;
            }
            do {
                os5Var.add(Long.valueOf(lr5Var.s()));
                if (lr5Var.c()) {
                    return;
                } else {
                    k = lr5Var.k();
                }
            } while (k == this.b);
            i = k;
        }
        this.d = i;
    }

    public void f(os5 os5Var) {
        int k;
        lr5 lr5Var = (lr5) this.e;
        boolean z = os5Var instanceof es5;
        int i = this.b;
        if (z) {
            es5 es5Var = (es5) os5Var;
            int i2 = i & 7;
            if (i2 == 2) {
                int z2 = lr5Var.z();
                x(z2);
                int d = lr5Var.d() + z2;
                while (lr5Var.d() < d) {
                    es5Var.f(lr5Var.t());
                }
                w(d);
                return;
            }
            if (i2 != 5) {
                g24.i();
                return;
            }
            do {
                es5Var.f(lr5Var.t());
                if (lr5Var.c()) {
                    return;
                } else {
                    k = lr5Var.k();
                }
            } while (k == this.b);
        } else {
            int i3 = i & 7;
            if (i3 == 2) {
                int z3 = lr5Var.z();
                x(z3);
                int d2 = lr5Var.d() + z3;
                while (lr5Var.d() < d2) {
                    os5Var.add(Integer.valueOf(lr5Var.t()));
                }
                w(d2);
                return;
            }
            if (i3 != 5) {
                g24.i();
                return;
            }
            do {
                os5Var.add(Integer.valueOf(lr5Var.t()));
                if (lr5Var.c()) {
                    return;
                } else {
                    k = lr5Var.k();
                }
            } while (k == this.b);
        }
        this.d = k;
    }

    public void g(os5 os5Var) {
        int k;
        lr5 lr5Var = (lr5) this.e;
        int i = this.b & 7;
        if (i == 0) {
            do {
                os5Var.add(Boolean.valueOf(lr5Var.u()));
                if (lr5Var.c()) {
                    return;
                } else {
                    k = lr5Var.k();
                }
            } while (k == this.b);
            this.d = k;
            return;
        }
        if (i != 2) {
            g24.i();
            return;
        }
        int d = lr5Var.d() + lr5Var.z();
        while (lr5Var.d() < d) {
            os5Var.add(Boolean.valueOf(lr5Var.u()));
        }
        w(d);
    }

    public void h(os5 os5Var, boolean z) {
        String v;
        int k;
        lr5 lr5Var = (lr5) this.e;
        if ((this.b & 7) != 2) {
            g24.i();
            return;
        }
        do {
            if (z) {
                s(2);
                v = lr5Var.w();
            } else {
                s(2);
                v = lr5Var.v();
            }
            os5Var.add(v);
            if (lr5Var.c()) {
                return;
            } else {
                k = lr5Var.k();
            }
        } while (k == this.b);
        this.d = k;
    }

    public void i(os5 os5Var, jt5 jt5Var, wr5 wr5Var) {
        int k;
        int i = this.b;
        if ((i & 7) != 2) {
            g24.i();
            return;
        }
        do {
            ds5 zza = jt5Var.zza();
            t(zza, jt5Var, wr5Var);
            jt5Var.h(zza);
            os5Var.add(zza);
            lr5 lr5Var = (lr5) this.e;
            if (lr5Var.c() || this.d != 0) {
                return;
            } else {
                k = lr5Var.k();
            }
        } while (k == i);
        this.d = k;
    }

    public void j(os5 os5Var, jt5 jt5Var, wr5 wr5Var) {
        int k;
        int i = this.b;
        if ((i & 7) != 3) {
            g24.i();
            return;
        }
        do {
            ds5 zza = jt5Var.zza();
            u(zza, jt5Var, wr5Var);
            jt5Var.h(zza);
            os5Var.add(zza);
            lr5 lr5Var = (lr5) this.e;
            if (lr5Var.c() || this.d != 0) {
                return;
            } else {
                k = lr5Var.k();
            }
        } while (k == i);
        this.d = k;
    }

    public void k(os5 os5Var) {
        int k;
        if ((this.b & 7) != 2) {
            g24.i();
            return;
        }
        do {
            os5Var.add(A());
            lr5 lr5Var = (lr5) this.e;
            if (lr5Var.c()) {
                return;
            } else {
                k = lr5Var.k();
            }
        } while (k == this.b);
        this.d = k;
    }

    public void l(os5 os5Var) {
        int k;
        int i;
        lr5 lr5Var = (lr5) this.e;
        boolean z = os5Var instanceof es5;
        int i2 = this.b;
        if (z) {
            es5 es5Var = (es5) os5Var;
            int i3 = i2 & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    g24.i();
                    return;
                }
                int d = lr5Var.d() + lr5Var.z();
                while (lr5Var.d() < d) {
                    es5Var.f(lr5Var.z());
                }
                w(d);
                return;
            }
            do {
                es5Var.f(lr5Var.z());
                if (lr5Var.c()) {
                    return;
                } else {
                    i = lr5Var.k();
                }
            } while (i == this.b);
        } else {
            int i4 = i2 & 7;
            if (i4 != 0) {
                if (i4 != 2) {
                    g24.i();
                    return;
                }
                int d2 = lr5Var.d() + lr5Var.z();
                while (lr5Var.d() < d2) {
                    os5Var.add(Integer.valueOf(lr5Var.z()));
                }
                w(d2);
                return;
            }
            do {
                os5Var.add(Integer.valueOf(lr5Var.z()));
                if (lr5Var.c()) {
                    return;
                } else {
                    k = lr5Var.k();
                }
            } while (k == this.b);
            i = k;
        }
        this.d = i;
    }

    public void m(os5 os5Var) {
        int k;
        int i;
        lr5 lr5Var = (lr5) this.e;
        boolean z = os5Var instanceof es5;
        int i2 = this.b;
        if (z) {
            es5 es5Var = (es5) os5Var;
            int i3 = i2 & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    g24.i();
                    return;
                }
                int d = lr5Var.d() + lr5Var.z();
                while (lr5Var.d() < d) {
                    es5Var.f(lr5Var.A());
                }
                w(d);
                return;
            }
            do {
                es5Var.f(lr5Var.A());
                if (lr5Var.c()) {
                    return;
                } else {
                    i = lr5Var.k();
                }
            } while (i == this.b);
        } else {
            int i4 = i2 & 7;
            if (i4 != 0) {
                if (i4 != 2) {
                    g24.i();
                    return;
                }
                int d2 = lr5Var.d() + lr5Var.z();
                while (lr5Var.d() < d2) {
                    os5Var.add(Integer.valueOf(lr5Var.A()));
                }
                w(d2);
                return;
            }
            do {
                os5Var.add(Integer.valueOf(lr5Var.A()));
                if (lr5Var.c()) {
                    return;
                } else {
                    k = lr5Var.k();
                }
            } while (k == this.b);
            i = k;
        }
        this.d = i;
    }

    public void n(os5 os5Var) {
        int k;
        lr5 lr5Var = (lr5) this.e;
        boolean z = os5Var instanceof es5;
        int i = this.b;
        if (z) {
            es5 es5Var = (es5) os5Var;
            int i2 = i & 7;
            if (i2 == 2) {
                int z2 = lr5Var.z();
                x(z2);
                int d = lr5Var.d() + z2;
                while (lr5Var.d() < d) {
                    es5Var.f(lr5Var.B());
                }
                w(d);
                return;
            }
            if (i2 != 5) {
                g24.i();
                return;
            }
            do {
                es5Var.f(lr5Var.B());
                if (lr5Var.c()) {
                    return;
                } else {
                    k = lr5Var.k();
                }
            } while (k == this.b);
        } else {
            int i3 = i & 7;
            if (i3 == 2) {
                int z3 = lr5Var.z();
                x(z3);
                int d2 = lr5Var.d() + z3;
                while (lr5Var.d() < d2) {
                    os5Var.add(Integer.valueOf(lr5Var.B()));
                }
                w(d2);
                return;
            }
            if (i3 != 5) {
                g24.i();
                return;
            }
            do {
                os5Var.add(Integer.valueOf(lr5Var.B()));
                if (lr5Var.c()) {
                    return;
                } else {
                    k = lr5Var.k();
                }
            } while (k == this.b);
        }
        this.d = k;
    }

    public void o(os5 os5Var) {
        int k;
        int i;
        lr5 lr5Var = (lr5) this.e;
        boolean z = os5Var instanceof us5;
        int i2 = this.b;
        if (z) {
            us5 us5Var = (us5) os5Var;
            int i3 = i2 & 7;
            if (i3 != 1) {
                if (i3 != 2) {
                    g24.i();
                    return;
                }
                int z2 = lr5Var.z();
                y(z2);
                int d = lr5Var.d() + z2;
                while (lr5Var.d() < d) {
                    us5Var.f(lr5Var.C());
                }
                w(d);
                return;
            }
            do {
                us5Var.f(lr5Var.C());
                if (lr5Var.c()) {
                    return;
                } else {
                    i = lr5Var.k();
                }
            } while (i == this.b);
        } else {
            int i4 = i2 & 7;
            if (i4 != 1) {
                if (i4 != 2) {
                    g24.i();
                    return;
                }
                int z3 = lr5Var.z();
                y(z3);
                int d2 = lr5Var.d() + z3;
                while (lr5Var.d() < d2) {
                    os5Var.add(Long.valueOf(lr5Var.C()));
                }
                w(d2);
                return;
            }
            do {
                os5Var.add(Long.valueOf(lr5Var.C()));
                if (lr5Var.c()) {
                    return;
                } else {
                    k = lr5Var.k();
                }
            } while (k == this.b);
            i = k;
        }
        this.d = i;
    }

    public void p(os5 os5Var) {
        int k;
        int i;
        lr5 lr5Var = (lr5) this.e;
        boolean z = os5Var instanceof es5;
        int i2 = this.b;
        if (z) {
            es5 es5Var = (es5) os5Var;
            int i3 = i2 & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    g24.i();
                    return;
                }
                int d = lr5Var.d() + lr5Var.z();
                while (lr5Var.d() < d) {
                    es5Var.f(lr5Var.D());
                }
                w(d);
                return;
            }
            do {
                es5Var.f(lr5Var.D());
                if (lr5Var.c()) {
                    return;
                } else {
                    i = lr5Var.k();
                }
            } while (i == this.b);
        } else {
            int i4 = i2 & 7;
            if (i4 != 0) {
                if (i4 != 2) {
                    g24.i();
                    return;
                }
                int d2 = lr5Var.d() + lr5Var.z();
                while (lr5Var.d() < d2) {
                    os5Var.add(Integer.valueOf(lr5Var.D()));
                }
                w(d2);
                return;
            }
            do {
                os5Var.add(Integer.valueOf(lr5Var.D()));
                if (lr5Var.c()) {
                    return;
                } else {
                    k = lr5Var.k();
                }
            } while (k == this.b);
            i = k;
        }
        this.d = i;
    }

    public void q(os5 os5Var) {
        int k;
        int i;
        lr5 lr5Var = (lr5) this.e;
        boolean z = os5Var instanceof us5;
        int i2 = this.b;
        if (z) {
            us5 us5Var = (us5) os5Var;
            int i3 = i2 & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    g24.i();
                    return;
                }
                int d = lr5Var.d() + lr5Var.z();
                while (lr5Var.d() < d) {
                    us5Var.f(lr5Var.E());
                }
                w(d);
                return;
            }
            do {
                us5Var.f(lr5Var.E());
                if (lr5Var.c()) {
                    return;
                } else {
                    i = lr5Var.k();
                }
            } while (i == this.b);
        } else {
            int i4 = i2 & 7;
            if (i4 != 0) {
                if (i4 != 2) {
                    g24.i();
                    return;
                }
                int d2 = lr5Var.d() + lr5Var.z();
                while (lr5Var.d() < d2) {
                    os5Var.add(Long.valueOf(lr5Var.E()));
                }
                w(d2);
                return;
            }
            do {
                os5Var.add(Long.valueOf(lr5Var.E()));
                if (lr5Var.c()) {
                    return;
                } else {
                    k = lr5Var.k();
                }
            } while (k == this.b);
            i = k;
        }
        this.d = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x007e, code lost:
    
        r12.put(r4, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0085, code lost:
    
        if (r1.b() != 0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0087, code lost:
    
        r1.a(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x008a, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0092, code lost:
    
        throw new defpackage.rs5("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0043 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0042 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void r(defpackage.ws5 r12, defpackage.ki0 r13, defpackage.wr5 r14) {
        /*
            r11 = this;
            r0 = 2
            r11.s(r0)
            java.lang.Object r1 = r11.e
            lr5 r1 = (defpackage.lr5) r1
            int r2 = r1.z()
            int r2 = r1.H(r2)
            java.lang.Object r3 = r13.r
            java.lang.String r4 = ""
            r5 = r3
        L15:
            int r6 = r11.z()     // Catch: java.lang.Throwable -> L49
            r7 = 2147483647(0x7fffffff, float:NaN)
            if (r6 == r7) goto L7e
            boolean r7 = r1.c()     // Catch: java.lang.Throwable -> L49
            if (r7 == 0) goto L25
            goto L7e
        L25:
            r7 = 1
            r8 = 0
            java.lang.String r9 = "Unable to parse map entry."
            if (r6 == r7) goto L5a
            if (r6 == r0) goto L4d
            boolean r6 = r1.c()     // Catch: java.lang.Throwable -> L49 defpackage.qs5 -> L4b
            if (r6 != 0) goto L3f
            int r6 = r11.b     // Catch: java.lang.Throwable -> L49 defpackage.qs5 -> L4b
            int r7 = r11.c     // Catch: java.lang.Throwable -> L49 defpackage.qs5 -> L4b
            if (r6 != r7) goto L3a
            goto L3f
        L3a:
            boolean r6 = r1.m(r6)     // Catch: java.lang.Throwable -> L49 defpackage.qs5 -> L4b
            goto L40
        L3f:
            r6 = r8
        L40:
            if (r6 == 0) goto L43
            goto L15
        L43:
            rs5 r6 = new rs5     // Catch: java.lang.Throwable -> L49 defpackage.qs5 -> L4b
            r6.<init>(r9)     // Catch: java.lang.Throwable -> L49 defpackage.qs5 -> L4b
            throw r6     // Catch: java.lang.Throwable -> L49 defpackage.qs5 -> L4b
        L49:
            r11 = move-exception
            goto L93
        L4b:
            r6 = move-exception
            goto L64
        L4d:
            java.lang.Object r6 = r13.q     // Catch: java.lang.Throwable -> L49 defpackage.qs5 -> L4b
            wt5 r6 = (defpackage.wt5) r6     // Catch: java.lang.Throwable -> L49 defpackage.qs5 -> L4b
            java.lang.Class r7 = r3.getClass()     // Catch: java.lang.Throwable -> L49 defpackage.qs5 -> L4b
            java.lang.Object r5 = r11.v(r6, r7, r14)     // Catch: java.lang.Throwable -> L49 defpackage.qs5 -> L4b
            goto L15
        L5a:
            java.lang.Object r6 = r13.p     // Catch: java.lang.Throwable -> L49 defpackage.qs5 -> L4b
            wt5 r6 = (defpackage.wt5) r6     // Catch: java.lang.Throwable -> L49 defpackage.qs5 -> L4b
            r7 = 0
            java.lang.Object r4 = r11.v(r6, r7, r7)     // Catch: java.lang.Throwable -> L49 defpackage.qs5 -> L4b
            goto L15
        L64:
            boolean r7 = r1.c()     // Catch: java.lang.Throwable -> L49
            if (r7 != 0) goto L75
            int r7 = r11.b     // Catch: java.lang.Throwable -> L49
            int r10 = r11.c     // Catch: java.lang.Throwable -> L49
            if (r7 != r10) goto L71
            goto L75
        L71:
            boolean r8 = r1.m(r7)     // Catch: java.lang.Throwable -> L49
        L75:
            if (r8 == 0) goto L78
            goto L15
        L78:
            rs5 r11 = new rs5     // Catch: java.lang.Throwable -> L49
            r11.<init>(r9, r6)     // Catch: java.lang.Throwable -> L49
            throw r11     // Catch: java.lang.Throwable -> L49
        L7e:
            r12.put(r4, r5)     // Catch: java.lang.Throwable -> L49
            int r11 = r1.b()     // Catch: java.lang.Throwable -> L49
            if (r11 != 0) goto L8b
            r1.a(r2)
            return
        L8b:
            rs5 r11 = new rs5     // Catch: java.lang.Throwable -> L49
            java.lang.String r12 = "While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length."
            r11.<init>(r12)     // Catch: java.lang.Throwable -> L49
            throw r11     // Catch: java.lang.Throwable -> L49
        L93:
            r1.a(r2)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eh1.r(ws5, ki0, wr5):void");
    }

    public void s(int i) {
        if ((this.b & 7) == i) {
            return;
        }
        g24.i();
    }

    public void t(Object obj, jt5 jt5Var, wr5 wr5Var) {
        lr5 lr5Var = (lr5) this.e;
        int F = lr5Var.F();
        lr5Var.i();
        int H = lr5Var.H(F);
        lr5Var.a++;
        jt5Var.e(obj, this, wr5Var);
        lr5Var.l(0);
        lr5Var.a--;
        if (lr5Var.b() == 0) {
            lr5Var.a(H);
        } else {
            g24.f("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    public String toString() {
        switch (this.a) {
            case u42.s /* 0 */:
                return "";
            case 1:
                int i = this.b;
                qv4 qv4Var = (qv4) this.e;
                u14 a = g46.a(qv4Var, i);
                int i2 = this.c;
                u14 a2 = g46.a(qv4Var, i2);
                int i3 = this.d;
                StringBuilder sb = new StringBuilder("SelectionInfo(id=1, range=(");
                sb.append(i);
                sb.append("-");
                sb.append(a);
                sb.append(",");
                sb.append(i2);
                sb.append("-");
                sb.append(a2);
                sb.append("), prevOffset=");
                return nt4.b(i3, ")", sb);
            default:
                return super.toString();
        }
    }

    public void u(Object obj, jt5 jt5Var, wr5 wr5Var) {
        lr5 lr5Var = (lr5) this.e;
        lr5Var.i();
        int i = this.c;
        this.c = ((this.b >>> 3) << 3) | 4;
        lr5Var.b++;
        try {
            jt5Var.e(obj, this, wr5Var);
            if (this.b == this.c) {
            } else {
                throw new rs5("Failed to parse the message.");
            }
        } finally {
            lr5Var.b--;
            this.c = i;
        }
    }

    public Object v(wt5 wt5Var, Class cls, wr5 wr5Var) {
        lr5 lr5Var = (lr5) this.e;
        wt5 wt5Var2 = wt5.q;
        switch (wt5Var.ordinal()) {
            case u42.s /* 0 */:
                s(1);
                return Double.valueOf(lr5Var.n());
            case 1:
                s(5);
                return Float.valueOf(lr5Var.o());
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                s(0);
                return Long.valueOf(lr5Var.q());
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                s(0);
                return Long.valueOf(lr5Var.p());
            case su3.LONG_FIELD_NUMBER /* 4 */:
                s(0);
                return Integer.valueOf(lr5Var.r());
            case 5:
                s(1);
                return Long.valueOf(lr5Var.s());
            case 6:
                s(5);
                return Integer.valueOf(lr5Var.t());
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                s(0);
                return Boolean.valueOf(lr5Var.u());
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                s(2);
                return lr5Var.w();
            case 9:
            default:
                kp.q("unsupported field type.");
                return null;
            case 10:
                s(2);
                jt5 a = gt5.b.a(cls);
                ds5 zza = a.zza();
                t(zza, a, wr5Var);
                a.h(zza);
                return zza;
            case 11:
                return A();
            case w17.c /* 12 */:
                s(0);
                return Integer.valueOf(lr5Var.z());
            case 13:
                s(0);
                return Integer.valueOf(lr5Var.A());
            case 14:
                s(5);
                return Integer.valueOf(lr5Var.B());
            case ho4.e /* 15 */:
                s(1);
                return Long.valueOf(lr5Var.C());
            case 16:
                s(0);
                return Integer.valueOf(lr5Var.D());
            case 17:
                s(0);
                return Long.valueOf(lr5Var.E());
        }
    }

    public void w(int i) {
        if (((lr5) this.e).d() == i) {
            return;
        }
        g24.f("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public int z() {
        int i = this.d;
        if (i != 0) {
            this.b = i;
            this.d = 0;
        } else {
            i = ((lr5) this.e).k();
            this.b = i;
        }
        if (i == 0 || i == this.c) {
            return Integer.MAX_VALUE;
        }
        return i >>> 3;
    }

    public /* synthetic */ eh1() {
        this.a = (byte) 0;
    }

    public eh1(lr5 lr5Var) {
        this.a = (byte) 3;
        this.d = 0;
        this.e = lr5Var;
        lr5Var.c = this;
    }
}
