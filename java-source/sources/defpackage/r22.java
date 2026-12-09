package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class r22 extends f53 implements l25, bt3, lc0 {
    public jy0 C;
    public pa D;
    public boolean E;

    public r22(pa paVar, jy0 jy0Var) {
        this.C = jy0Var;
        this.D = paVar;
    }

    @Override // defpackage.bt3
    public final void S(qs3 qs3Var, rs3 rs3Var, long j) {
        if (rs3Var == rs3.p) {
            List list = qs3Var.a;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (h1(((xs3) list.get(i)).i)) {
                    int i2 = qs3Var.f;
                    if (i2 == 4) {
                        this.E = true;
                        g1();
                        return;
                    } else {
                        if (i2 == 5) {
                            i1();
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }

    @Override // defpackage.f53
    public final void X0() {
        i1();
    }

    public final void e1() {
        pa paVar;
        ez3 ez3Var = new ez3();
        im4.f(this, new jq1(ez3Var, (byte) 16));
        r22 r22Var = (r22) ez3Var.o;
        if (r22Var == null || (paVar = r22Var.D) == null) {
            paVar = this.D;
        }
        f1(paVar);
    }

    public void f1(vs3 vs3Var) {
        ws3 ws3Var = (ws3) x92.s(this, qc0.w);
        if (ws3Var != null) {
            ((j6) ws3Var).a = vs3Var;
        }
    }

    public final void g1() {
        az3 az3Var = new az3();
        az3Var.o = true;
        im4.h(this, new ly0(az3Var));
        if (az3Var.o) {
            e1();
        }
    }

    public boolean h1(int i) {
        return (i == 3 || i == 4) ? false : true;
    }

    public final void i1() {
        if (this.E) {
            this.E = false;
            if (this.B) {
                ez3 ez3Var = new ez3();
                im4.f(this, new t5(ez3Var, (byte) 2));
                r22 r22Var = (r22) ez3Var.o;
                if (r22Var != null) {
                    r22Var.e1();
                } else {
                    f1(null);
                }
            }
        }
    }

    @Override // defpackage.bt3
    public final long t() {
        if (this.C == null) {
            return a15.a;
        }
        tu0 tu0Var = x92.X(this).M;
        int i = a15.b;
        return zk6.c(tu0Var.d0(10.0f), tu0Var.d0(40.0f), tu0Var.d0(10.0f), tu0Var.d0(40.0f));
    }

    @Override // defpackage.bt3
    public final void x0() {
        i1();
    }
}
