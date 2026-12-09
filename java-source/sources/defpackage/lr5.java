package defpackage;

import java.io.InputStream;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class lr5 {
    public int a;
    public int b;
    public eh1 c;

    public static lr5 h(InputStream inputStream) {
        if (inputStream != null) {
            return new kr5(inputStream);
        }
        jr5 jr5Var = new jr5(ms5.a);
        try {
            jr5Var.H(0);
            return jr5Var;
        } catch (rs5 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public abstract int A();

    public abstract int B();

    public abstract long C();

    public abstract int D();

    public abstract long E();

    public abstract int F();

    public abstract long G();

    public abstract int H(int i);

    public abstract void a(int i);

    public abstract int b();

    public abstract boolean c();

    public abstract int d();

    public abstract byte[] e(int i);

    public abstract int f(byte[] bArr, int i, int i2);

    public abstract void g(int i);

    public final void i() {
        if (this.a + this.b < 100) {
            return;
        }
        g24.f("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    public final void j() {
        int k;
        do {
            k = k();
            if (k == 0) {
                return;
            }
            i();
            this.b++;
            this.b--;
        } while (m(k));
    }

    public abstract int k();

    public abstract void l(int i);

    public abstract boolean m(int i);

    public abstract double n();

    public abstract float o();

    public abstract long p();

    public abstract long q();

    public abstract int r();

    public abstract long s();

    public abstract int t();

    public abstract boolean u();

    public abstract String v();

    public abstract String w();

    public abstract hr5 x();

    public abstract byte[] y();

    public abstract int z();
}
