package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class d23 implements Iterator {
    public int o;
    public int p = -1;
    public h23 q;
    public AtomicReferenceArray r;
    public f23 s;
    public s23 t;
    public s23 u;
    public final /* synthetic */ t23 v;
    public final /* synthetic */ byte w;

    public d23(t23 t23Var, byte b) {
        this.w = b;
        this.v = t23Var;
        this.o = t23Var.q.length - 1;
        a();
    }

    public final void a() {
        this.t = null;
        if (e() || f()) {
            return;
        }
        while (true) {
            int i = this.o;
            if (i < 0) {
                return;
            }
            h23[] h23VarArr = this.v.q;
            this.o = i - 1;
            h23 h23Var = h23VarArr[i];
            this.q = h23Var;
            if (h23Var.p != 0) {
                this.r = this.q.s;
                this.p = r0.length() - 1;
                if (f()) {
                    return;
                }
            }
        }
    }

    public final boolean b(f23 f23Var) {
        t23 t23Var = this.v;
        try {
            Object key = f23Var.getKey();
            b23 b23Var = f23Var.getKey() == null ? null : b23.o;
            if (b23Var == null) {
                this.q.e();
                return false;
            }
            this.t = new s23(t23Var, key, b23Var);
            this.q.e();
            return true;
        } catch (Throwable th) {
            this.q.e();
            throw th;
        }
    }

    public final Object c() {
        return d();
    }

    public final s23 d() {
        s23 s23Var = this.t;
        if (s23Var == null) {
            kp.u();
            return null;
        }
        this.u = s23Var;
        a();
        return this.u;
    }

    public final boolean e() {
        f23 f23Var = this.s;
        if (f23Var == null) {
            return false;
        }
        while (true) {
            this.s = f23Var.a();
            f23 f23Var2 = this.s;
            if (f23Var2 == null) {
                return false;
            }
            if (b(f23Var2)) {
                return true;
            }
            f23Var = this.s;
        }
    }

    public final boolean f() {
        while (true) {
            int i = this.p;
            if (i < 0) {
                return false;
            }
            AtomicReferenceArray atomicReferenceArray = this.r;
            this.p = i - 1;
            f23 f23Var = (f23) atomicReferenceArray.get(i);
            this.s = f23Var;
            if (f23Var != null && (b(f23Var) || e())) {
                return true;
            }
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.t != null;
    }

    @Override // java.util.Iterator
    public Object next() {
        switch (this.w) {
            case 1:
                return d().getKey();
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return d().getValue();
            default:
                return c();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        uy5.h("no calls to next() since the last call to remove()", this.u != null);
        this.v.remove(this.u.getKey());
        this.u = null;
    }
}
