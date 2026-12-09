package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class id0 implements b54, k93 {
    public final b54 o;
    public final k93 p;
    public rh0 q;
    public Throwable r;
    public final hd0 s;

    public id0(b54 b54Var) {
        m93 m93Var = new m93();
        b54Var.getClass();
        this.o = b54Var;
        this.p = m93Var;
        this.s = new hd0(this);
    }

    @Override // defpackage.b54
    public final i54 E(String str) {
        str.getClass();
        hd0 hd0Var = this.s;
        if (hd0Var == null) {
            return this.o.E(str);
        }
        Object c = hd0Var.c(str);
        c.getClass();
        return new gd0((i54) c);
    }

    @Override // defpackage.k93
    public final Object b(ne0 ne0Var) {
        return this.p.b(ne0Var);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        hd0 hd0Var = this.s;
        if (hd0Var != null) {
            hd0Var.f(-1);
        }
        this.o.close();
    }

    @Override // defpackage.k93
    public final void e(Object obj) {
        this.p.e(null);
    }

    public final void f(StringBuilder sb) {
        int i;
        if (this.q == null && this.r == null) {
            sb.append("\t\tStatus: Free connection");
            sb.append('\n');
        } else {
            sb.append("\t\tStatus: Acquired connection");
            sb.append('\n');
            rh0 rh0Var = this.q;
            if (rh0Var != null) {
                sb.append("\t\tCoroutine: " + rh0Var);
                sb.append('\n');
            }
            Throwable th = this.r;
            if (th != null) {
                sb.append("\t\tAcquired:");
                sb.append('\n');
                Iterator it = v70.r0(ko4.D(aw6.b(th)), 1).iterator();
                while (it.hasNext()) {
                    sb.append("\t\t" + ((String) it.next()));
                    sb.append('\n');
                }
            }
        }
        if (this.s != null) {
            StringBuilder sb2 = new StringBuilder("\t\tPrepared Statement Cache Size: ");
            hd0 hd0Var = this.s;
            synchronized (hd0Var.c) {
                i = hd0Var.d;
            }
            sb2.append(i);
            sb.append(sb2.toString());
            sb.append('\n');
        }
    }

    @Override // defpackage.b54
    public final boolean n() {
        return this.o.n();
    }

    public final String toString() {
        return this.o.toString();
    }
}
