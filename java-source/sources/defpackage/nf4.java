package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class nf4 extends m53 {
    public final float a;
    public final pf4 b;
    public final boolean c;
    public final long d;
    public final long e;

    public nf4(float f, pf4 pf4Var, boolean z, long j, long j2) {
        this.a = f;
        this.b = pf4Var;
        this.c = z;
        this.d = j;
        this.e = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nf4)) {
            return false;
        }
        nf4 nf4Var = (nf4) obj;
        if (!ey0.b(this.a, nf4Var.a) || !x92.j(this.b, nf4Var.b) || this.c != nf4Var.c) {
            return false;
        }
        long j = nf4Var.d;
        int i = b80.m;
        return g45.a(this.d, j) && g45.a(this.e, nf4Var.e);
    }

    @Override // defpackage.m53
    public final f53 h() {
        return new ly(new fa4((Object) this, (byte) 1));
    }

    public final int hashCode() {
        int c = yk2.c((this.b.hashCode() + (Float.hashCode(this.a) * 31)) * 31, 31, this.c);
        int i = b80.m;
        return Long.hashCode(this.e) + yk2.b(c, 31, this.d);
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        cb3 cb3Var;
        ly lyVar = (ly) f53Var;
        fa4 fa4Var = new fa4((Object) this, (byte) 1);
        lyVar.C = fa4Var;
        if (lyVar.o.B && (cb3Var = x92.U(lyVar, 2).J) != null) {
            cb3Var.K1(fa4Var, true);
        }
    }

    public final String toString() {
        String c = ey0.c(this.a);
        String h = b80.h(this.d);
        String h2 = b80.h(this.e);
        StringBuilder sb = new StringBuilder("ShadowGraphicsLayerElement(elevation=");
        sb.append(c);
        sb.append(", shape=");
        sb.append(this.b);
        sb.append(", clip=");
        sb.append(this.c);
        sb.append(", ambientColor=");
        sb.append(h);
        sb.append(", spotColor=");
        return ru3.q(sb, h2, ")");
    }
}
