package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class f81 implements Iterator, uc2 {
    public final Iterator p;
    public Object r;
    public final /* synthetic */ rb4 s;
    public final /* synthetic */ byte o = 0;
    public int q = -1;

    public f81(ox0 ox0Var) {
        this.s = ox0Var;
        this.p = ((rb4) ox0Var.b).iterator();
    }

    public void a() {
        Object next;
        g81 g81Var = (g81) this.s;
        do {
            Iterator it = this.p;
            if (!it.hasNext()) {
                this.q = 0;
                return;
            }
            next = it.next();
        } while (((Boolean) g81Var.c.k(next)).booleanValue() != g81Var.b);
        this.r = next;
        this.q = 1;
    }

    public void b() {
        Iterator it = this.p;
        if (it.hasNext()) {
            Object next = it.next();
            if (((Boolean) ((b71) ((ox0) this.s).c).k(next)).booleanValue()) {
                this.q = 1;
                this.r = next;
                return;
            }
        }
        this.q = 0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.o) {
            case u42.s /* 0 */:
                if (this.q == -1) {
                    a();
                }
                if (this.q == 1) {
                }
                break;
            default:
                if (this.q == -1) {
                    b();
                }
                if (this.q == 1) {
                }
                break;
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.o) {
            case u42.s /* 0 */:
                if (this.q == -1) {
                    a();
                }
                if (this.q == 0) {
                    kp.u();
                    break;
                } else {
                    Object obj = this.r;
                    this.r = null;
                    this.q = -1;
                    break;
                }
            default:
                if (this.q == -1) {
                    b();
                }
                if (this.q == 0) {
                    kp.u();
                    break;
                } else {
                    Object obj2 = this.r;
                    this.r = null;
                    this.q = -1;
                    break;
                }
        }
        return null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.o) {
            case u42.s /* 0 */:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public f81(g81 g81Var) {
        this.s = g81Var;
        this.p = g81Var.a.iterator();
    }
}
