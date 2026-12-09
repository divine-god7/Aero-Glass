package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class hn1 {
    public final fh4 a;
    public final nj1 b;
    public final fo1 c;
    public final mo1 d;
    public final long e;
    public final long f;

    public hn1(fh4 fh4Var, nj1 nj1Var, fo1 fo1Var, mo1 mo1Var, long j, long j2) {
        mo1Var.getClass();
        this.a = fh4Var;
        this.b = nj1Var;
        this.c = fo1Var;
        this.d = mo1Var;
        this.e = j;
        this.f = j2;
    }

    public final fh4 a() {
        return this.a;
    }

    public final nj1 b() {
        return this.b;
    }

    public final fo1 c() {
        return this.c;
    }

    public final mo1 d() {
        return this.d;
    }

    public final long e() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hn1)) {
            return false;
        }
        hn1 hn1Var = (hn1) obj;
        return this.a.equals(hn1Var.a) && this.b.equals(hn1Var.b) && this.c.equals(hn1Var.c) && this.d == hn1Var.d && qc3.c(this.e, hn1Var.e) && qc3.c(this.f, hn1Var.f);
    }

    public final long f() {
        return this.f;
    }

    public final int hashCode() {
        return Long.hashCode(this.f) + yk2.b((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31, 31, this.e);
    }

    public final String toString() {
        String h = qc3.h(this.e);
        String h2 = qc3.h(this.f);
        StringBuilder sb = new StringBuilder("Surface(shape=");
        sb.append(this.a);
        sb.append(", geometry=");
        sb.append(this.b);
        sb.append(", style=");
        sb.append(this.c);
        sb.append(", rendition=");
        sb.append(this.d);
        sb.append(", light=");
        return ge.j(sb, h, ", positionInWindow=", h2, ")");
    }
}
