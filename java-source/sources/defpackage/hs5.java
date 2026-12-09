package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class hs5 implements iw5 {
    public final iw5 o;
    public final String p;

    public hs5(String str) {
        this.o = iw5.f;
        this.p = str;
    }

    @Override // defpackage.iw5
    public final String a() {
        throw new IllegalStateException("Control is not a String");
    }

    @Override // defpackage.iw5
    public final Boolean d() {
        throw new IllegalStateException("Control is not a boolean");
    }

    @Override // defpackage.iw5
    public final Iterator e() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof hs5)) {
            return false;
        }
        hs5 hs5Var = (hs5) obj;
        return this.p.equals(hs5Var.p) && this.o.equals(hs5Var.o);
    }

    @Override // defpackage.iw5
    public final iw5 f(String str, m40 m40Var, ArrayList arrayList) {
        throw new IllegalStateException("Control does not have functions");
    }

    public final int hashCode() {
        return this.o.hashCode() + (this.p.hashCode() * 31);
    }

    @Override // defpackage.iw5
    public final Double i() {
        throw new IllegalStateException("Control is not a double");
    }

    @Override // defpackage.iw5
    public final iw5 o() {
        return new hs5(this.p, this.o.o());
    }

    public hs5(String str, iw5 iw5Var) {
        this.o = iw5Var;
        this.p = str;
    }
}
