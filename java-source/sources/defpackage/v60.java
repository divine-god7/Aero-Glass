package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public class v60 extends v {
    public xs3 X;
    public p62 Y;

    @Override // defpackage.x62
    public final void I() {
        u1(true);
    }

    @Override // defpackage.x62
    public final void N(a9 a9Var, rs3 rs3Var) {
        o1();
        if (this.I && this.M == null) {
            gi1 a = ty6.a(this);
            e1(a);
            this.M = a;
        }
        int i = 0;
        if (rs3Var != rs3.p) {
            if (rs3Var == rs3.q) {
                if (this.Y != null) {
                    List h = a9Var.h();
                    int size = h.size();
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        p62 p62Var = (p62) ((ArrayList) h).get(i);
                        if (p62Var.f() && p62Var != this.Y) {
                            u1(true);
                            break;
                        }
                        i++;
                    }
                }
                if (x92.j(this.N, "recognized")) {
                    this.N = "idle";
                    return;
                }
                return;
            }
            return;
        }
        if (this.Y == null) {
            List h2 = a9Var.h();
            int size2 = h2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                if (v07.a((p62) ((ArrayList) h2).get(i2))) {
                    p62 p62Var2 = (p62) ((ArrayList) a9Var.h()).get(0);
                    p62Var2.a();
                    this.Y = p62Var2;
                    if (this.I) {
                        this.N = "waiting";
                        m1(p62Var2);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        List h3 = a9Var.h();
        int size3 = h3.size();
        for (int i3 = 0; i3 < size3; i3++) {
            p62 p62Var3 = (p62) ((ArrayList) h3).get(i3);
            if (p62Var3.f() || !p62Var3.d() || p62Var3.c()) {
                float e = ((x75) x92.s(this, qc0.t)).e();
                List h4 = a9Var.h();
                int size4 = h4.size();
                for (int i4 = 0; i4 < size4; i4++) {
                    p62 p62Var4 = (p62) ((ArrayList) h4).get(i4);
                    long b = p62Var4.b();
                    p62 p62Var5 = this.Y;
                    p62Var5.getClass();
                    boolean z = Math.abs(qc3.d(qc3.e(b, p62Var5.b()))) > e;
                    if (p62Var4.f() || z) {
                        u1(true);
                        return;
                    }
                }
                return;
            }
        }
        ((p62) ((ArrayList) a9Var.h()).get(0)).a();
        if (this.I) {
            this.N = "recognized";
            p62 p62Var6 = this.Y;
            p62Var6.getClass();
            l1(true, p62Var6.b());
            s1();
        }
        this.Y = null;
    }

    @Override // defpackage.v, defpackage.bt3
    public final void S(qs3 qs3Var, rs3 rs3Var, long j) {
        super.S(qs3Var, rs3Var, j);
        if (rs3Var != rs3.p) {
            if (rs3Var == rs3.q) {
                if (this.X != null) {
                    List list = qs3Var.a;
                    int size = list.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        xs3 xs3Var = (xs3) list.get(i);
                        if (xs3Var.l() && xs3Var != this.X) {
                            u1(false);
                            break;
                        }
                        i++;
                    }
                }
                if (x92.j(this.N, "recognized")) {
                    this.N = "idle";
                    return;
                }
                return;
            }
            return;
        }
        if (this.X == null) {
            if (gs4.e(qs3Var, true)) {
                xs3 xs3Var2 = (xs3) qs3Var.a.get(0);
                xs3Var2.a();
                this.X = xs3Var2;
                if (this.I) {
                    this.N = "waiting";
                    n1(xs3Var2);
                    return;
                }
                return;
            }
            return;
        }
        List list2 = qs3Var.a;
        int size2 = list2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            if (!ky5.c((xs3) list2.get(i2))) {
                long j1 = j1(j);
                int size3 = list2.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    xs3 xs3Var3 = (xs3) list2.get(i3);
                    if (xs3Var3.l() || ky5.f(xs3Var3, j, j1)) {
                        u1(false);
                        return;
                    }
                }
                return;
            }
        }
        ((xs3) list2.get(0)).a();
        if (this.I) {
            this.N = "recognized";
            xs3 xs3Var4 = this.X;
            xs3Var4.getClass();
            l1(false, xs3Var4.e());
            s1();
        }
        this.X = null;
    }

    public final void u1(boolean z) {
        if (z) {
            this.Y = null;
        } else {
            this.X = null;
        }
        k1(z);
        this.N = "idle";
    }

    @Override // defpackage.bt3
    public final void x0() {
        s22 s22Var;
        u73 u73Var = this.E;
        if (u73Var != null && (s22Var = this.Q) != null) {
            u73Var.b(new t22(s22Var));
        }
        this.Q = null;
        u1(false);
    }
}
