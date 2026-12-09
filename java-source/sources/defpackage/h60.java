package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class h60 {
    public boolean a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    public int a(q72 q72Var, n6 n6Var, boolean z) {
        boolean z2;
        boolean z3;
        qv1 qv1Var = (qv1) this.c;
        tv1 tv1Var = (tv1) this.e;
        if (this.a) {
            return ny5.a(false, false, false);
        }
        boolean z4 = true;
        try {
            this.a = true;
            h77 k = ((n13) this.d).k(q72Var, n6Var);
            int e = k.b().e();
            for (int i = 0; i < e; i++) {
                xs3 xs3Var = (xs3) k.b().f(i);
                if (!xs3Var.f() && !xs3Var.i()) {
                }
                z2 = false;
                break;
            }
            z2 = true;
            int e2 = k.b().e();
            for (int i2 = 0; i2 < e2; i2++) {
                xs3 xs3Var2 = (xs3) k.b().f(i2);
                if (z2 || ky5.b(xs3Var2)) {
                    ((gl2) this.b).A(xs3Var2.e(), tv1Var, xs3Var2.j(), true);
                    if (!tv1Var.o.i()) {
                        qv1Var.a(xs3Var2.d(), tv1Var, ky5.b(xs3Var2));
                        tv1Var.clear();
                    }
                }
            }
            boolean b = qv1Var.b(k, z);
            if (!k.e()) {
                int e3 = k.b().e();
                for (int i3 = 0; i3 < e3; i3++) {
                    xs3 xs3Var3 = (xs3) k.b().f(i3);
                    if (ky5.j(xs3Var3) && xs3Var3.l()) {
                        z3 = true;
                        break;
                    }
                }
            }
            z3 = false;
            int e4 = k.b().e();
            int i4 = 0;
            while (true) {
                if (i4 >= e4) {
                    z4 = false;
                    break;
                }
                if (((xs3) k.b().f(i4)).l()) {
                    break;
                }
                i4++;
            }
            int a = ny5.a(b, z3, z4);
            this.a = false;
            return a;
        } catch (Throwable th) {
            this.a = false;
            throw th;
        }
    }
}
