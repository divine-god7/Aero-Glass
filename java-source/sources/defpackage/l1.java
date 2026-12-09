package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class l1 {
    public m1[] o;
    public int p;
    public int q;
    public up4 r;

    public final m1 d() {
        m1 m1Var;
        up4 up4Var;
        synchronized (this) {
            try {
                m1[] m1VarArr = this.o;
                if (m1VarArr == null) {
                    m1VarArr = f();
                    this.o = m1VarArr;
                } else if (this.p >= m1VarArr.length) {
                    Object[] copyOf = Arrays.copyOf(m1VarArr, m1VarArr.length * 2);
                    this.o = (m1[]) copyOf;
                    m1VarArr = (m1[]) copyOf;
                }
                int i = this.q;
                do {
                    m1Var = m1VarArr[i];
                    if (m1Var == null) {
                        m1Var = e();
                        m1VarArr[i] = m1Var;
                    }
                    i++;
                    if (i >= m1VarArr.length) {
                        i = 0;
                    }
                } while (!m1Var.a(this));
                this.q = i;
                this.p++;
                up4Var = this.r;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (up4Var != null) {
            up4Var.x(1);
        }
        return m1Var;
    }

    public m1 e() {
        cg4 cg4Var = new cg4();
        cg4Var.a = -1L;
        return cg4Var;
    }

    public m1[] f() {
        return new cg4[2];
    }

    public final void g(m1 m1Var) {
        up4 up4Var;
        int i;
        ne0[] b;
        synchronized (this) {
            try {
                int i2 = this.p - 1;
                this.p = i2;
                up4Var = this.r;
                if (i2 == 0) {
                    this.q = 0;
                }
                m1Var.getClass();
                b = m1Var.b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (ne0 ne0Var : b) {
            if (ne0Var != null) {
                ne0Var.h(t45.a);
            }
        }
        if (up4Var != null) {
            up4Var.x(-1);
        }
    }

    public final up4 h() {
        up4 up4Var;
        synchronized (this) {
            up4Var = this.r;
            if (up4Var == null) {
                up4Var = new up4(this.p);
                this.r = up4Var;
            }
        }
        return up4Var;
    }
}
