package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class iy extends am3 {
    public final z8 e;
    public final long f;
    public boolean g = true;
    public final long h;
    public float i;
    public d80 j;

    public iy(z8 z8Var, long j) {
        int i;
        this.e = z8Var;
        this.f = j;
        int i2 = (int) (j >> 32);
        if (i2 < 0 || (i = (int) (4294967295L & j)) < 0 || i2 > z8Var.a.getWidth() || i > z8Var.a.getHeight()) {
            kp.q("Failed requirement.");
            throw null;
        }
        this.h = j;
        this.i = 1.0f;
    }

    @Override // defpackage.am3
    public final void a(float f) {
        this.i = f;
    }

    @Override // defpackage.am3
    public final void b(d80 d80Var) {
        this.j = d80Var;
    }

    @Override // defpackage.am3
    public final long e() {
        return x92.j0(this.h);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iy)) {
            return false;
        }
        iy iyVar = (iy) obj;
        return x92.j(this.e, iyVar.e) && t82.a(0L, 0L) && b92.a(this.f, iyVar.f) && this.g == iyVar.g;
    }

    @Override // defpackage.am3
    public final void f(h01 h01Var) {
        h01.s(h01Var, this.e, 0L, this.f, 0L, (Math.round(Float.intBitsToFloat((int) (h01Var.d() >> 32))) << 32) | (Math.round(Float.intBitsToFloat((int) (h01Var.d() & 4294967295L))) & 4294967295L), this.i, this.j, this.g ? 1 : 0, 328);
    }

    public final int hashCode() {
        return Integer.hashCode(this.g ? 1 : 0) + yk2.b(yk2.b(this.e.hashCode() * 31, 31, 0L), 31, this.f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String d = t82.d(0L);
        String b = b92.b(this.f);
        boolean z = this.g;
        String str = z == 0 ? "None" : z == 1 ? "Low" : z == 2 ? "Medium" : z == 3 ? "High" : "Unknown";
        StringBuilder sb = new StringBuilder("BitmapPainter(image=");
        sb.append(this.e);
        sb.append(", srcOffset=");
        sb.append(d);
        sb.append(", srcSize=");
        return ge.j(sb, b, ", filterQuality=", str, ")");
    }
}
