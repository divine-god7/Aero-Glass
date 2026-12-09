package defpackage;

import java.nio.charset.Charset;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class r70 {
    public int a;
    public int b;
    public int c;
    public final Object d;

    public r70(q70 q70Var) {
        this.c = 0;
        Charset charset = k92.a;
        this.d = q70Var;
        q70Var.p = this;
    }

    public static void A(int i) {
        if ((i & 3) != 0) {
            throw new fa2("Failed to parse the message.");
        }
    }

    public static void B(int i) {
        if ((i & 7) != 0) {
            throw new fa2("Failed to parse the message.");
        }
    }

    public int a() {
        int i = this.c;
        if (i != 0) {
            this.a = i;
            this.c = 0;
        } else {
            i = ((q70) this.d).z();
            this.a = i;
        }
        if (i == 0 || i == this.b) {
            return Integer.MAX_VALUE;
        }
        return i >>> 3;
    }

    public int b(int i) {
        return ((ei3) this.d).i[this.b + i];
    }

    public Object c(int i) {
        return ((ei3) this.d).k[this.c + i];
    }

    public void d(Object obj, z64 z64Var, y51 y51Var) {
        int i = this.b;
        this.b = ((this.a >>> 3) << 3) | 4;
        try {
            z64Var.h(obj, this, y51Var);
            if (this.a == this.b) {
            } else {
                throw new fa2("Failed to parse the message.");
            }
        } finally {
            this.b = i;
        }
    }

    public void e(Object obj, z64 z64Var, y51 y51Var) {
        q70 q70Var = (q70) this.d;
        int A = q70Var.A();
        if (q70Var.o >= 100) {
            throw new fa2("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int j = q70Var.j(A);
        q70Var.o++;
        z64Var.h(obj, this, y51Var);
        q70Var.a(0);
        q70Var.o--;
        q70Var.i(j);
    }

    public void f(x0 x0Var) {
        int z;
        q70 q70Var = (q70) this.d;
        int i = this.a & 7;
        if (i == 0) {
            do {
                ((sw3) x0Var).add(Boolean.valueOf(q70Var.k()));
                if (q70Var.d()) {
                    return;
                } else {
                    z = q70Var.z();
                }
            } while (z == this.a);
            this.c = z;
            return;
        }
        if (i != 2) {
            throw fa2.b();
        }
        int c = q70Var.c() + q70Var.A();
        do {
            ((sw3) x0Var).add(Boolean.valueOf(q70Var.k()));
        } while (q70Var.c() < c);
        x(c);
    }

    public i20 g() {
        y(2);
        return ((q70) this.d).l();
    }

    public void h(x0 x0Var) {
        int z;
        q70 q70Var = (q70) this.d;
        if ((this.a & 7) != 2) {
            throw fa2.b();
        }
        do {
            ((sw3) x0Var).add(g());
            if (q70Var.d()) {
                return;
            } else {
                z = q70Var.z();
            }
        } while (z == this.a);
        this.c = z;
    }

    public void i(x0 x0Var) {
        int z;
        q70 q70Var = (q70) this.d;
        int i = this.a & 7;
        if (i == 1) {
            do {
                ((sw3) x0Var).add(Double.valueOf(q70Var.m()));
                if (q70Var.d()) {
                    return;
                } else {
                    z = q70Var.z();
                }
            } while (z == this.a);
            this.c = z;
            return;
        }
        if (i != 2) {
            throw fa2.b();
        }
        int A = q70Var.A();
        B(A);
        int c = q70Var.c() + A;
        do {
            ((sw3) x0Var).add(Double.valueOf(q70Var.m()));
        } while (q70Var.c() < c);
    }

    public void j(x0 x0Var) {
        int z;
        q70 q70Var = (q70) this.d;
        int i = this.a & 7;
        if (i == 0) {
            do {
                ((sw3) x0Var).add(Integer.valueOf(q70Var.n()));
                if (q70Var.d()) {
                    return;
                } else {
                    z = q70Var.z();
                }
            } while (z == this.a);
            this.c = z;
            return;
        }
        if (i != 2) {
            throw fa2.b();
        }
        int c = q70Var.c() + q70Var.A();
        do {
            ((sw3) x0Var).add(Integer.valueOf(q70Var.n()));
        } while (q70Var.c() < c);
        x(c);
    }

    public Object k(jg5 jg5Var, Class cls, y51 y51Var) {
        q70 q70Var = (q70) this.d;
        switch (jg5Var.ordinal()) {
            case u42.s /* 0 */:
                y(1);
                return Double.valueOf(q70Var.m());
            case 1:
                y(5);
                return Float.valueOf(q70Var.q());
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                y(0);
                return Long.valueOf(q70Var.s());
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                y(0);
                return Long.valueOf(q70Var.B());
            case su3.LONG_FIELD_NUMBER /* 4 */:
                y(0);
                return Integer.valueOf(q70Var.r());
            case 5:
                y(1);
                return Long.valueOf(q70Var.p());
            case 6:
                y(5);
                return Integer.valueOf(q70Var.o());
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                y(0);
                return Boolean.valueOf(q70Var.k());
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                y(2);
                return q70Var.y();
            case 9:
            default:
                kp.q("unsupported field type.");
                return null;
            case 10:
                y(2);
                z64 a = rw3.c.a(cls);
                uh1 i = a.i();
                e(i, a, y51Var);
                a.d(i);
                return i;
            case 11:
                return g();
            case w17.c /* 12 */:
                y(0);
                return Integer.valueOf(q70Var.A());
            case 13:
                y(0);
                return Integer.valueOf(q70Var.n());
            case 14:
                y(5);
                return Integer.valueOf(q70Var.t());
            case ho4.e /* 15 */:
                y(1);
                return Long.valueOf(q70Var.u());
            case 16:
                y(0);
                return Integer.valueOf(q70Var.v());
            case 17:
                y(0);
                return Long.valueOf(q70Var.w());
        }
    }

    public void l(x0 x0Var) {
        int z;
        q70 q70Var = (q70) this.d;
        int i = this.a & 7;
        if (i == 2) {
            int A = q70Var.A();
            A(A);
            int c = q70Var.c() + A;
            do {
                ((sw3) x0Var).add(Integer.valueOf(q70Var.o()));
            } while (q70Var.c() < c);
            return;
        }
        if (i != 5) {
            throw fa2.b();
        }
        do {
            ((sw3) x0Var).add(Integer.valueOf(q70Var.o()));
            if (q70Var.d()) {
                return;
            } else {
                z = q70Var.z();
            }
        } while (z == this.a);
        this.c = z;
    }

    public void m(x0 x0Var) {
        int z;
        q70 q70Var = (q70) this.d;
        int i = this.a & 7;
        if (i == 1) {
            do {
                ((sw3) x0Var).add(Long.valueOf(q70Var.p()));
                if (q70Var.d()) {
                    return;
                } else {
                    z = q70Var.z();
                }
            } while (z == this.a);
            this.c = z;
            return;
        }
        if (i != 2) {
            throw fa2.b();
        }
        int A = q70Var.A();
        B(A);
        int c = q70Var.c() + A;
        do {
            ((sw3) x0Var).add(Long.valueOf(q70Var.p()));
        } while (q70Var.c() < c);
    }

    public void n(x0 x0Var) {
        int z;
        q70 q70Var = (q70) this.d;
        int i = this.a & 7;
        if (i == 2) {
            int A = q70Var.A();
            A(A);
            int c = q70Var.c() + A;
            do {
                ((sw3) x0Var).add(Float.valueOf(q70Var.q()));
            } while (q70Var.c() < c);
            return;
        }
        if (i != 5) {
            throw fa2.b();
        }
        do {
            ((sw3) x0Var).add(Float.valueOf(q70Var.q()));
            if (q70Var.d()) {
                return;
            } else {
                z = q70Var.z();
            }
        } while (z == this.a);
        this.c = z;
    }

    public void o(x0 x0Var) {
        int z;
        q70 q70Var = (q70) this.d;
        int i = this.a & 7;
        if (i == 0) {
            do {
                ((sw3) x0Var).add(Integer.valueOf(q70Var.r()));
                if (q70Var.d()) {
                    return;
                } else {
                    z = q70Var.z();
                }
            } while (z == this.a);
            this.c = z;
            return;
        }
        if (i != 2) {
            throw fa2.b();
        }
        int c = q70Var.c() + q70Var.A();
        do {
            ((sw3) x0Var).add(Integer.valueOf(q70Var.r()));
        } while (q70Var.c() < c);
        x(c);
    }

    public void p(x0 x0Var) {
        int z;
        q70 q70Var = (q70) this.d;
        int i = this.a & 7;
        if (i == 0) {
            do {
                ((sw3) x0Var).add(Long.valueOf(q70Var.s()));
                if (q70Var.d()) {
                    return;
                } else {
                    z = q70Var.z();
                }
            } while (z == this.a);
            this.c = z;
            return;
        }
        if (i != 2) {
            throw fa2.b();
        }
        int c = q70Var.c() + q70Var.A();
        do {
            ((sw3) x0Var).add(Long.valueOf(q70Var.s()));
        } while (q70Var.c() < c);
        x(c);
    }

    public void q(x0 x0Var) {
        int z;
        q70 q70Var = (q70) this.d;
        int i = this.a & 7;
        if (i == 2) {
            int A = q70Var.A();
            A(A);
            int c = q70Var.c() + A;
            do {
                ((sw3) x0Var).add(Integer.valueOf(q70Var.t()));
            } while (q70Var.c() < c);
            return;
        }
        if (i != 5) {
            throw fa2.b();
        }
        do {
            ((sw3) x0Var).add(Integer.valueOf(q70Var.t()));
            if (q70Var.d()) {
                return;
            } else {
                z = q70Var.z();
            }
        } while (z == this.a);
        this.c = z;
    }

    public void r(x0 x0Var) {
        int z;
        q70 q70Var = (q70) this.d;
        int i = this.a & 7;
        if (i == 1) {
            do {
                ((sw3) x0Var).add(Long.valueOf(q70Var.u()));
                if (q70Var.d()) {
                    return;
                } else {
                    z = q70Var.z();
                }
            } while (z == this.a);
            this.c = z;
            return;
        }
        if (i != 2) {
            throw fa2.b();
        }
        int A = q70Var.A();
        B(A);
        int c = q70Var.c() + A;
        do {
            ((sw3) x0Var).add(Long.valueOf(q70Var.u()));
        } while (q70Var.c() < c);
    }

    public void s(x0 x0Var) {
        int z;
        q70 q70Var = (q70) this.d;
        int i = this.a & 7;
        if (i == 0) {
            do {
                ((sw3) x0Var).add(Integer.valueOf(q70Var.v()));
                if (q70Var.d()) {
                    return;
                } else {
                    z = q70Var.z();
                }
            } while (z == this.a);
            this.c = z;
            return;
        }
        if (i != 2) {
            throw fa2.b();
        }
        int c = q70Var.c() + q70Var.A();
        do {
            ((sw3) x0Var).add(Integer.valueOf(q70Var.v()));
        } while (q70Var.c() < c);
        x(c);
    }

    public void t(x0 x0Var) {
        int z;
        q70 q70Var = (q70) this.d;
        int i = this.a & 7;
        if (i == 0) {
            do {
                ((sw3) x0Var).add(Long.valueOf(q70Var.w()));
                if (q70Var.d()) {
                    return;
                } else {
                    z = q70Var.z();
                }
            } while (z == this.a);
            this.c = z;
            return;
        }
        if (i != 2) {
            throw fa2.b();
        }
        int c = q70Var.c() + q70Var.A();
        do {
            ((sw3) x0Var).add(Long.valueOf(q70Var.w()));
        } while (q70Var.c() < c);
        x(c);
    }

    public void u(x0 x0Var, boolean z) {
        String x;
        int z2;
        q70 q70Var = (q70) this.d;
        if ((this.a & 7) != 2) {
            throw fa2.b();
        }
        do {
            if (z) {
                y(2);
                x = q70Var.y();
            } else {
                y(2);
                x = q70Var.x();
            }
            ((sw3) x0Var).add(x);
            if (q70Var.d()) {
                return;
            } else {
                z2 = q70Var.z();
            }
        } while (z2 == this.a);
        this.c = z2;
    }

    public void v(x0 x0Var) {
        int z;
        q70 q70Var = (q70) this.d;
        int i = this.a & 7;
        if (i == 0) {
            do {
                ((sw3) x0Var).add(Integer.valueOf(q70Var.A()));
                if (q70Var.d()) {
                    return;
                } else {
                    z = q70Var.z();
                }
            } while (z == this.a);
            this.c = z;
            return;
        }
        if (i != 2) {
            throw fa2.b();
        }
        int c = q70Var.c() + q70Var.A();
        do {
            ((sw3) x0Var).add(Integer.valueOf(q70Var.A()));
        } while (q70Var.c() < c);
        x(c);
    }

    public void w(x0 x0Var) {
        int z;
        q70 q70Var = (q70) this.d;
        int i = this.a & 7;
        if (i == 0) {
            do {
                ((sw3) x0Var).add(Long.valueOf(q70Var.B()));
                if (q70Var.d()) {
                    return;
                } else {
                    z = q70Var.z();
                }
            } while (z == this.a);
            this.c = z;
            return;
        }
        if (i != 2) {
            throw fa2.b();
        }
        int c = q70Var.c() + q70Var.A();
        do {
            ((sw3) x0Var).add(Long.valueOf(q70Var.B()));
        } while (q70Var.c() < c);
        x(c);
    }

    public void x(int i) {
        if (((q70) this.d).c() != i) {
            throw fa2.e();
        }
    }

    public void y(int i) {
        if ((this.a & 7) != i) {
            throw fa2.b();
        }
    }

    public boolean z() {
        int i;
        q70 q70Var = (q70) this.d;
        if (q70Var.d() || (i = this.a) == this.b) {
            return false;
        }
        return q70Var.C(i);
    }

    public r70(ei3 ei3Var) {
        this.d = ei3Var;
    }
}
