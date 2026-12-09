package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class y1 extends w1 {
    public static y1 e;
    public static final u14 f = u14.p;
    public static final u14 g = u14.o;
    public qv4 c;
    public ya4 d;

    @Override // defpackage.w1
    public final int[] a(int i) {
        int i2;
        if (c().length() <= 0 || i >= c().length()) {
            return null;
        }
        try {
            ya4 ya4Var = this.d;
            if (ya4Var == null) {
                x92.g0("node");
                throw null;
            }
            vy3 g2 = ya4Var.g();
            int round = Math.round(g2.d - g2.b);
            if (i <= 0) {
                i = 0;
            }
            qv4 qv4Var = this.c;
            if (qv4Var == null) {
                x92.g0("layoutResult");
                throw null;
            }
            int d = qv4Var.b.d(i);
            qv4 qv4Var2 = this.c;
            if (qv4Var2 == null) {
                x92.g0("layoutResult");
                throw null;
            }
            float f2 = qv4Var2.b.f(d) + round;
            qv4 qv4Var3 = this.c;
            if (qv4Var3 == null) {
                x92.g0("layoutResult");
                throw null;
            }
            if (qv4Var3 == null) {
                x92.g0("layoutResult");
                throw null;
            }
            float f3 = qv4Var3.b.f(r0.f - 1);
            qv4 qv4Var4 = this.c;
            if (f2 < f3) {
                if (qv4Var4 == null) {
                    x92.g0("layoutResult");
                    throw null;
                }
                i2 = qv4Var4.b.e(f2);
            } else {
                if (qv4Var4 == null) {
                    x92.g0("layoutResult");
                    throw null;
                }
                i2 = qv4Var4.b.f;
            }
            return b(i, f(i2 - 1, g) + 1);
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    @Override // defpackage.w1
    public final int[] e(int i) {
        int i2;
        if (c().length() <= 0 || i <= 0) {
            return null;
        }
        try {
            ya4 ya4Var = this.d;
            if (ya4Var == null) {
                x92.g0("node");
                throw null;
            }
            vy3 g2 = ya4Var.g();
            int round = Math.round(g2.d - g2.b);
            int length = c().length();
            if (length <= i) {
                i = length;
            }
            qv4 qv4Var = this.c;
            if (qv4Var == null) {
                x92.g0("layoutResult");
                throw null;
            }
            int d = qv4Var.b.d(i);
            qv4 qv4Var2 = this.c;
            if (qv4Var2 == null) {
                x92.g0("layoutResult");
                throw null;
            }
            float f2 = qv4Var2.b.f(d) - round;
            if (f2 > 0.0f) {
                qv4 qv4Var3 = this.c;
                if (qv4Var3 == null) {
                    x92.g0("layoutResult");
                    throw null;
                }
                i2 = qv4Var3.b.e(f2);
            } else {
                i2 = 0;
            }
            if (i == c().length() && i2 < d) {
                i2++;
            }
            return b(f(i2, f), i);
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    public final int f(int i, u14 u14Var) {
        qv4 qv4Var = this.c;
        if (qv4Var == null) {
            x92.g0("layoutResult");
            throw null;
        }
        int h = qv4Var.h(i);
        qv4 qv4Var2 = this.c;
        if (qv4Var2 == null) {
            x92.g0("layoutResult");
            throw null;
        }
        u14 i2 = qv4Var2.i(h);
        qv4 qv4Var3 = this.c;
        if (u14Var != i2) {
            if (qv4Var3 != null) {
                return qv4Var3.h(i);
            }
            x92.g0("layoutResult");
            throw null;
        }
        if (qv4Var3 != null) {
            return qv4Var3.b.c(i, false) - 1;
        }
        x92.g0("layoutResult");
        throw null;
    }

    public final void g(String str, qv4 qv4Var, ya4 ya4Var) {
        this.a = str;
        this.c = qv4Var;
        this.d = ya4Var;
    }
}
