package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class so2 implements nn2 {
    public final bp2 a;
    public final ro2 b;
    public final cn2 c;
    public final v73 d;

    public so2(bp2 bp2Var, ro2 ro2Var, cn2 cn2Var, v73 v73Var) {
        this.a = bp2Var;
        this.b = ro2Var;
        this.c = cn2Var;
        this.d = v73Var;
    }

    @Override // defpackage.nn2
    public final int a() {
        return this.b.J().a;
    }

    @Override // defpackage.nn2
    public final Object b(int i) {
        Object d = this.d.d(i);
        return d == null ? this.b.N(i) : d;
    }

    @Override // defpackage.nn2
    public final Object c(int i) {
        return this.b.I(i);
    }

    @Override // defpackage.nn2
    public final void d(int i, Object obj, ih1 ih1Var, int i2) {
        ih1Var.e0(-462424778);
        int i3 = (ih1Var.d(i) ? 4 : 2) | i2 | (ih1Var.h(obj) ? 32 : 16) | (ih1Var.f(this) ? 256 : 128);
        if (ih1Var.U(i3 & 1, (i3 & 147) != 146)) {
            w70.d(obj, i, this.a.s, d7.I(-824725566, new dg0(this, i, (byte) 5), ih1Var), ih1Var, ((i3 >> 3) & 14) | 3072 | ((i3 << 3) & 112));
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new tg(this, i, obj, i2, (byte) 11);
        }
    }

    @Override // defpackage.nn2
    public final int e(Object obj) {
        return this.d.c(obj);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof so2)) {
            return false;
        }
        return x92.j(this.b, ((so2) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
