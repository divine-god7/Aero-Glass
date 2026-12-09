package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class xy1 {
    public final gz1 a;
    public final q22 b;
    public final q22 c;
    public final boolean d;

    public xy1(gz1 gz1Var, q22 q22Var, q22 q22Var2, boolean z) {
        this.a = gz1Var;
        this.b = q22Var;
        this.c = q22Var2;
        this.d = z;
    }

    public static xy1 a(xy1 xy1Var, q22 q22Var, q22 q22Var2, boolean z, int i) {
        gz1 gz1Var = xy1Var.a;
        if ((i & 2) != 0) {
            q22Var = xy1Var.b;
        }
        if ((i & 4) != 0) {
            q22Var2 = xy1Var.c;
        }
        if ((i & 8) != 0) {
            z = xy1Var.d;
        }
        gz1Var.getClass();
        q22Var.getClass();
        return new xy1(gz1Var, q22Var, q22Var2, z);
    }

    public final l11 b(cu1 cu1Var, pg1 pg1Var) {
        cu1Var.getClass();
        q22 q22Var = this.b;
        boolean z = q22Var instanceof k22;
        j11 j11Var = j11.a;
        if (z) {
            k22 k22Var = (k22) q22Var;
            if (k22Var.a() != m11.o) {
                gz1 gz1Var = this.a;
                if (gz1Var instanceof tk) {
                    return new i11(k22Var.a(), ((tk) gz1Var).b);
                }
            } else if (!c()) {
                return new k11(new w((Object) this, (byte) 29));
            }
            return j11Var;
        }
        boolean z2 = q22Var instanceof o22;
        byte b = 21;
        q22 q22Var2 = this.c;
        if (z2) {
            return this.d ? new k11(new zy(((o22) q22Var).a(), this, cu1Var, pg1Var, (byte) 2)) : q22Var2 == null ? j11Var : new k11(new rd(this, q22Var2, cu1Var, b));
        }
        if ((q22Var instanceof p22) || (q22Var instanceof l22)) {
            return q22Var == null ? j11Var : new k11(new rd(this, q22Var, cu1Var, b));
        }
        if (x92.j(q22Var, n22.a) || (q22Var instanceof m22)) {
            return q22Var2 == null ? j11Var : new k11(new rd(this, q22Var2, cu1Var, b));
        }
        kp.r();
        return null;
    }

    public final boolean c() {
        return this.a.getId() == -1;
    }

    public final Object d(jz1 jz1Var, cu1 cu1Var) {
        oz1 h = jz1Var.h(this.a.getId());
        if (!(h instanceof mz1)) {
            return h;
        }
        mz1 mz1Var = (mz1) h;
        pz1 pz1Var = (pz1) jz1Var.a.get(mz1Var.a);
        return new dm3(Long.valueOf(pz1Var.a), pz1Var.c(cu1Var).get(mz1Var.b));
    }

    public final jz1 e(jz1 jz1Var, q22 q22Var, gz1 gz1Var, cu1 cu1Var) {
        jz1 v = jz1Var.p(cu1Var).v(this.a.getId());
        if (!(q22Var instanceof p22)) {
            if (q22Var instanceof l22) {
                return v.g(gz1Var, new l12(((l22) q22Var).a()), cu1Var);
            }
            return null;
        }
        p22 p22Var = (p22) q22Var;
        if (p22Var.b() == v.a.size()) {
            v = v.u(p22Var.b(), Math.max(v.j(), gz1Var.getId() + 1));
        }
        return v.g(gz1Var, new n12(p22Var.b(), p22Var.a()), cu1Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xy1)) {
            return false;
        }
        xy1 xy1Var = (xy1) obj;
        return x92.j(this.a, xy1Var.a) && x92.j(this.b, xy1Var.b) && x92.j(this.c, xy1Var.c) && this.d == xy1Var.d;
    }

    public final int hashCode() {
        int hashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        q22 q22Var = this.c;
        return Boolean.hashCode(this.d) + ((hashCode + (q22Var == null ? 0 : q22Var.hashCode())) * 31);
    }

    public final String toString() {
        return "HomeDrag(item=" + this.a + ", hover=" + this.b + ", slot=" + this.c + ", joining=" + this.d + ")";
    }
}
