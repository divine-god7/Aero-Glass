package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class di4 implements hc0, Iterable, uc2 {
    public final ci4 o;
    public final int p;
    public final int q;

    public di4(ci4 ci4Var, int i, int i2) {
        this.o = ci4Var;
        this.p = i;
        this.q = i2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof di4)) {
            return false;
        }
        di4 di4Var = (di4) obj;
        return di4Var.p == this.p && di4Var.q == this.q && di4Var.o == this.o;
    }

    public final int hashCode() {
        return (this.o.hashCode() * 31) + this.p;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        ci4 ci4Var = this.o;
        if (ci4Var.v != this.q) {
            ei4.e();
        }
        int i = this.p;
        ci4Var.l(i);
        return new hu1(ci4Var, i + 1, ci4Var.o[(i * 5) + 3] + i);
    }
}
