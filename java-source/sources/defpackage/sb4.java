package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class sb4 implements Iterator, ne0, uc2 {
    public byte o;
    public Object p;
    public ne0 q;

    public final RuntimeException a() {
        byte b = this.o;
        if (b == 4) {
            return new NoSuchElementException();
        }
        if (b == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + ((int) this.o));
    }

    public final void b(ne0 ne0Var) {
        this.q = ne0Var;
    }

    public final void c(ne0 ne0Var, Object obj) {
        this.p = obj;
        this.o = (byte) 3;
        this.q = ne0Var;
        ne0Var.getClass();
    }

    @Override // defpackage.ne0
    public final rh0 g() {
        return p31.o;
    }

    @Override // defpackage.ne0
    public final void h(Object obj) {
        u42.R(obj);
        this.o = (byte) 4;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b;
        while (true) {
            b = this.o;
            if (b != 0) {
                break;
            }
            this.o = (byte) 5;
            ne0 ne0Var = this.q;
            ne0Var.getClass();
            this.q = null;
            ne0Var.h(t45.a);
        }
        if (b == 1) {
            throw null;
        }
        if (b == 2 || b == 3) {
            return true;
        }
        if (b == 4) {
            return false;
        }
        throw a();
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.o;
        if (b == 0 || b == 1) {
            if (hasNext()) {
                return next();
            }
            kp.u();
            return null;
        }
        if (b == 2) {
            this.o = (byte) 1;
            throw null;
        }
        if (b != 3) {
            throw a();
        }
        this.o = (byte) 0;
        Object obj = this.p;
        this.p = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
