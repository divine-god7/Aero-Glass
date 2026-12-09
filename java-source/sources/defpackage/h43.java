package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class h43 implements z64 {
    public final p0 a;
    public final x45 b;
    public final z51 c;

    public h43(x45 x45Var, z51 z51Var, p0 p0Var) {
        this.b = x45Var;
        z51Var.getClass();
        this.c = z51Var;
        this.a = p0Var;
    }

    public static h43 j(x45 x45Var, z51 z51Var, p0 p0Var) {
        return new h43(x45Var, z51Var, p0Var);
    }

    @Override // defpackage.z64
    public final int a(uh1 uh1Var) {
        this.b.getClass();
        return uh1Var.unknownFields.hashCode();
    }

    @Override // defpackage.z64
    public final void b(Object obj, k44 k44Var) {
        this.c.getClass();
        ge.q(obj);
        throw null;
    }

    @Override // defpackage.z64
    public final void c(Object obj, Object obj2) {
        c74.k(this.b, obj, obj2);
    }

    @Override // defpackage.z64
    public final void d(Object obj) {
        this.b.getClass();
        w45 w45Var = ((uh1) obj).unknownFields;
        if (w45Var.e) {
            w45Var.e = false;
        }
        this.c.getClass();
        ge.q(obj);
        throw null;
    }

    @Override // defpackage.z64
    public final int e(uh1 uh1Var) {
        this.b.getClass();
        w45 w45Var = uh1Var.unknownFields;
        int i = w45Var.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < w45Var.a; i3++) {
            int i4 = w45Var.b[i3] >>> 3;
            i2 += t70.g(3, (i20) w45Var.c[i3]) + t70.G(2, i4) + (t70.F(1) * 2);
        }
        w45Var.d = i2;
        return i2;
    }

    @Override // defpackage.z64
    public final boolean f(Object obj) {
        this.c.getClass();
        ge.q(obj);
        throw null;
    }

    @Override // defpackage.z64
    public final boolean g(uh1 uh1Var, uh1 uh1Var2) {
        this.b.getClass();
        return uh1Var.unknownFields.equals(uh1Var2.unknownFields);
    }

    @Override // defpackage.z64
    public final void h(Object obj, r70 r70Var, y51 y51Var) {
        this.b.getClass();
        x45.a(obj);
        this.c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // defpackage.z64
    public final uh1 i() {
        p0 p0Var = this.a;
        return p0Var instanceof uh1 ? ((uh1) p0Var).i() : ((sh1) ((uh1) p0Var).c(5)).c();
    }
}
