package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class pv4 {
    public final rg a;
    public final iw4 b;
    public final List c;
    public final int d;
    public final boolean e;
    public final int f;
    public final tu0 g;
    public final pk2 h;
    public final od1 i;
    public final long j;

    public pv4(rg rgVar, iw4 iw4Var, List list, int i, boolean z, int i2, tu0 tu0Var, pk2 pk2Var, od1 od1Var, long j) {
        this.a = rgVar;
        this.b = iw4Var;
        this.c = list;
        this.d = i;
        this.e = z;
        this.f = i2;
        this.g = tu0Var;
        this.h = pk2Var;
        this.i = od1Var;
        this.j = j;
    }

    public final tu0 a() {
        return this.g;
    }

    public final iw4 b() {
        return this.b;
    }

    public final rg c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pv4)) {
            return false;
        }
        pv4 pv4Var = (pv4) obj;
        return x92.j(this.a, pv4Var.a) && x92.j(this.b, pv4Var.b) && x92.j(this.c, pv4Var.c) && this.d == pv4Var.d && this.e == pv4Var.e && this.f == pv4Var.f && x92.j(this.g, pv4Var.g) && this.h == pv4Var.h && x92.j(this.i, pv4Var.i) && od0.b(this.j, pv4Var.j);
    }

    public final int hashCode() {
        return Long.hashCode(this.j) + ((this.i.hashCode() + ((this.h.hashCode() + ((this.g.hashCode() + ru3.c(this.f, yk2.c((yk2.e(this.c, yk2.d(this.b, this.a.hashCode() * 31, 31), 31) + this.d) * 31, 31, this.e), 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "TextLayoutInput(text=" + ((Object) this.a) + ", style=" + this.b + ", placeholders=" + this.c + ", maxLines=" + this.d + ", softWrap=" + this.e + ", overflow=" + pk4.f(this.f) + ", density=" + this.g + ", layoutDirection=" + this.h + ", fontFamilyResolver=" + this.i + ", constraints=" + od0.k(this.j) + ")";
    }

    public /* synthetic */ pv4(rg rgVar, iw4 iw4Var, int i, boolean z, int i2, tu0 tu0Var, pk2 pk2Var, od1 od1Var, long j) {
        this(rgVar, iw4Var, s31.o, i, z, i2, tu0Var, pk2Var, od1Var, j);
    }
}
