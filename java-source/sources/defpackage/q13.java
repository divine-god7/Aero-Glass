package defpackage;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class q13 {
    public int o;
    public int p;
    public int q;
    public Object r;

    public q13() {
        if (t57.G == null) {
            t57.G = new t57((byte) 25);
        }
    }

    public int a(int i) {
        if (i < this.q) {
            return ((ByteBuffer) this.r).getShort(this.p + i);
        }
        return 0;
    }

    public void b() {
        if (((s13) this.r).v == this.q) {
            return;
        }
        kp.d();
    }

    public void c() {
        while (true) {
            int i = this.o;
            s13 s13Var = (s13) this.r;
            if (i >= s13Var.t || s13Var.q[i] >= 0) {
                return;
            } else {
                this.o = i + 1;
            }
        }
    }

    public boolean hasNext() {
        return this.o < ((s13) this.r).t;
    }

    public void remove() {
        s13 s13Var = (s13) this.r;
        b();
        if (this.p == -1) {
            kp.w("Call next() before removing element from the iterator.");
            return;
        }
        s13Var.c();
        s13Var.k(this.p);
        this.p = -1;
        this.q = s13Var.v;
    }

    public q13(s13 s13Var) {
        this.r = s13Var;
        this.p = -1;
        this.q = s13Var.v;
        c();
    }
}
