package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class pa2 implements ra2 {
    public final String a;
    public final z8 b;
    public final long c;
    public final boolean d;
    public final int e;

    public pa2(String str, z8 z8Var, long j, boolean z, int i, boolean z2) {
        this.a = str;
        this.b = z8Var;
        this.c = j;
        this.d = z;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pa2)) {
            return false;
        }
        pa2 pa2Var = (pa2) obj;
        if (!x92.j(this.a, pa2Var.a) || !x92.j(this.b, pa2Var.b)) {
            return false;
        }
        long j = pa2Var.c;
        int i = b80.m;
        return g45.a(this.c, j) && this.d == pa2Var.d && this.e == pa2Var.e;
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        z8 z8Var = this.b;
        int hashCode2 = (hashCode + (z8Var == null ? 0 : z8Var.hashCode())) * 31;
        int i = b80.m;
        return Integer.hashCode(this.e) + yk2.c(yk2.b(hashCode2, 31, this.c), 31, this.d);
    }

    public final String toString() {
        String h = b80.h(this.c);
        StringBuilder sb = new StringBuilder("Music(packageName=");
        sb.append(this.a);
        sb.append(", art=");
        sb.append(this.b);
        sb.append(", tint=");
        sb.append(h);
        sb.append(", playing=");
        sb.append(this.d);
        sb.append(", track=");
        return nt4.b(this.e, ")", sb);
    }

    public /* synthetic */ pa2(String str, z8 z8Var, long j, boolean z, int i) {
        this(str, z8Var, j, z, i, false);
    }
}
