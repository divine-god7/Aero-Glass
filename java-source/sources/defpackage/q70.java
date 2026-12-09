package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class q70 {
    public int o;
    public Object p;

    public q70(int i) {
        this.o = i;
    }

    public abstract int A();

    public abstract long B();

    public abstract boolean C(int i);

    public void D() {
        int z;
        do {
            z = z();
            if (z == 0) {
                return;
            }
            int i = this.o;
            if (i >= 100) {
                throw new fa2("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            }
            this.o = i + 1;
            this.o--;
        } while (C(z));
    }

    public abstract void a(int i);

    public abstract int c();

    public abstract boolean d();

    public abstract ff5 g(ff5 ff5Var, List list);

    public abstract void i(int i);

    public abstract int j(int i);

    public abstract boolean k();

    public abstract i20 l();

    public abstract double m();

    public abstract int n();

    public abstract int o();

    public abstract long p();

    public abstract float q();

    public abstract int r();

    public abstract long s();

    public abstract int t();

    public abstract long u();

    public abstract int v();

    public abstract long w();

    public abstract String x();

    public abstract String y();

    public abstract int z();

    public q70() {
    }

    public q72 h(me5 me5Var, q72 q72Var) {
        return q72Var;
    }

    public void f() {
    }

    public void e(me5 me5Var) {
    }
}
