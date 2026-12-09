package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class fl3 implements nn2 {
    public final tl3 a;
    public final o35 b;
    public final v73 c;

    public fl3(tl3 tl3Var, el3 el3Var, v73 v73Var) {
        this.a = tl3Var;
        this.b = el3Var;
        this.c = v73Var;
    }

    @Override // defpackage.nn2
    public final int a() {
        return this.b.J().a;
    }

    @Override // defpackage.nn2
    public final Object b(int i) {
        Object d = this.c.d(i);
        return d == null ? this.b.N(i) : d;
    }

    @Override // defpackage.nn2
    public final void d(int i, Object obj, ih1 ih1Var, int i2) {
        int i3;
        Object obj2;
        ih1 ih1Var2;
        ih1Var.e0(-1201380429);
        int i4 = (ih1Var.d(i) ? 4 : 2) | i2 | (ih1Var.h(obj) ? 32 : 16) | (ih1Var.f(this) ? 256 : 128);
        if (ih1Var.U(i4 & 1, (i4 & 147) != 146)) {
            i3 = i;
            obj2 = obj;
            ih1Var2 = ih1Var;
            w70.d(obj2, i3, this.a.z, d7.I(1142237095, new uz(this, i, (byte) 3), ih1Var), ih1Var2, ((i4 >> 3) & 14) | 3072 | ((i4 << 3) & 112));
        } else {
            i3 = i;
            obj2 = obj;
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new f40(this, i3, obj2, i2);
        }
    }

    @Override // defpackage.nn2
    public final int e(Object obj) {
        return this.c.c(obj);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fl3)) {
            return false;
        }
        return x92.j(this.b, ((fl3) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
