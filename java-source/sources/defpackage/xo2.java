package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class xo2 implements a84 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a84 b;
    public final /* synthetic */ q84 c;

    public /* synthetic */ xo2(a84 a84Var, q84 q84Var, byte b) {
        this.a = b;
        this.c = q84Var;
        this.b = a84Var;
    }

    @Override // defpackage.a84
    public final float a(float f) {
        switch (this.a) {
        }
        return this.b.a(f);
    }

    public final int b(int i) {
        Object obj;
        byte b = this.a;
        q84 q84Var = this.c;
        switch (b) {
            case u42.s /* 0 */:
                vo2 h = ((bp2) q84Var).h();
                if (h.l.isEmpty()) {
                    return 0;
                }
                int c = c();
                if (i > e() || c > i) {
                    return ((i - c()) * f37.a(h)) - d();
                }
                List list = h.l;
                int size = list.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        obj = list.get(i2);
                        if (((wo2) obj).a != i) {
                            i2++;
                        }
                    } else {
                        obj = null;
                    }
                }
                wo2 wo2Var = (wo2) obj;
                if (wo2Var != null) {
                    return wo2Var.j;
                }
                return 0;
            default:
                tl3 tl3Var = (tl3) q84Var;
                return (int) (b33.z(kp0.z(tl3Var) + b33.W(((tl3Var.n() * (i - tl3Var.d.b.h())) - (tl3Var.d.c.h() * tl3Var.n())) + 0.0f), tl3Var.h, tl3Var.g) - kp0.z(tl3Var));
        }
    }

    public final int c() {
        byte b = this.a;
        q84 q84Var = this.c;
        switch (b) {
            case u42.s /* 0 */:
                return ((bp2) q84Var).e.b.h();
            default:
                return ((tl3) q84Var).e;
        }
    }

    public final int d() {
        byte b = this.a;
        q84 q84Var = this.c;
        switch (b) {
            case u42.s /* 0 */:
                return ((bp2) q84Var).e.c.h();
            default:
                return ((tl3) q84Var).f;
        }
    }

    public final int e() {
        byte b = this.a;
        q84 q84Var = this.c;
        switch (b) {
            case u42.s /* 0 */:
                wo2 wo2Var = (wo2) v70.D0(((bp2) q84Var).h().l);
                if (wo2Var != null) {
                    return wo2Var.a;
                }
                return 0;
            default:
                return ((m33) v70.C0(((tl3) q84Var).k().a)).a;
        }
    }

    public final void f(int i) {
        byte b = this.a;
        q84 q84Var = this.c;
        switch (b) {
            case u42.s /* 0 */:
                ((bp2) q84Var).k(i);
                break;
            default:
                tl3 tl3Var = (tl3) q84Var;
                float n = tl3Var.n();
                tl3Var.t(i, n != 0.0f ? 0.0f / n : 0.0f, true);
                break;
        }
    }
}
