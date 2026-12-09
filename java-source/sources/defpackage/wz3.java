package defpackage;

import android.os.Trace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class wz3 {
    public Set a;
    public ic0 b;
    public final z83 c;
    public r83 d;
    public z83 e;
    public final z83 f;
    public final z83 g;
    public r83 h;
    public q83 i;
    public ArrayList j;
    public r83 k;

    public wz3() {
        z83 z83Var = new z83(new nh1[16]);
        this.c = z83Var;
        r83 r83Var = v64.a;
        this.d = new r83();
        this.e = z83Var;
        this.f = new z83(new Object[16]);
        this.g = new z83(new zf1[16]);
    }

    public static final boolean f(nh1 nh1Var, z83 z83Var) {
        Object[] objArr = z83Var.o;
        int i = z83Var.q;
        for (int i2 = 0; i2 < i; i2++) {
            xz3 xz3Var = ((nh1) objArr[i2]).a;
            if (xz3Var instanceof go3) {
                z83 z83Var2 = ((go3) xz3Var).p;
                if (z83Var2.j(nh1Var) || f(nh1Var, z83Var2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void a() {
        this.a = null;
        this.b = null;
        z83 z83Var = this.c;
        z83Var.g();
        this.d.b();
        this.e = z83Var;
        this.f.g();
        this.g.g();
        this.h = null;
        this.i = null;
        this.j = null;
    }

    public final void b() {
        Set set = this.a;
        if (set == null || set.isEmpty()) {
            return;
        }
        Trace.beginSection("Compose:abandons");
        try {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                xz3 xz3Var = (xz3) it.next();
                it.remove();
                xz3Var.c();
            }
        } finally {
            Trace.endSection();
        }
    }

    public final void c() {
        Set set = this.a;
        if (set == null) {
            return;
        }
        this.k = null;
        z83 z83Var = this.f;
        byte b = 9;
        if (z83Var.q != 0) {
            Trace.beginSection("Compose:onForgotten");
            try {
                r83 r83Var = this.h;
                int i = z83Var.q;
                while (true) {
                    i--;
                    if (-1 >= i) {
                        break;
                    }
                    Object obj = z83Var.o[i];
                    try {
                        if (obj instanceof nh1) {
                            xz3 xz3Var = ((nh1) obj).a;
                            set.remove(xz3Var);
                            xz3Var.d();
                        }
                        if (obj instanceof ib0) {
                            if (r83Var == null || !r83Var.c(obj)) {
                                ((ib0) obj).c();
                            } else {
                                ((ib0) obj).a();
                            }
                        }
                    } catch (Throwable th) {
                        ic0 ic0Var = this.b;
                        if (ic0Var != null) {
                            as6.b(th, new v5(ic0Var, obj, b));
                        }
                        throw th;
                    }
                }
            } finally {
            }
        }
        z83 z83Var2 = this.c;
        if (z83Var2.q != 0) {
            Trace.beginSection("Compose:onRemembered");
            try {
                Set set2 = this.a;
                if (set2 != null) {
                    Object[] objArr = z83Var2.o;
                    int i2 = z83Var2.q;
                    for (int i3 = 0; i3 < i2; i3++) {
                        nh1 nh1Var = (nh1) objArr[i3];
                        xz3 xz3Var2 = nh1Var.a;
                        set2.remove(xz3Var2);
                        try {
                            xz3Var2.a();
                        } catch (Throwable th2) {
                            ic0 ic0Var2 = this.b;
                            if (ic0Var2 != null) {
                                as6.b(th2, new v5(ic0Var2, nh1Var, b));
                            }
                            throw th2;
                        }
                    }
                }
            } finally {
            }
        }
    }

    public final void d() {
        z83 z83Var = this.g;
        if (z83Var.q != 0) {
            Trace.beginSection("Compose:sideeffects");
            try {
                Object[] objArr = z83Var.o;
                int i = z83Var.q;
                for (int i2 = 0; i2 < i; i2++) {
                    ((zf1) objArr[i2]).a();
                }
                z83Var.g();
            } finally {
                Trace.endSection();
            }
        }
    }

    public final void e(nh1 nh1Var) {
        if (!this.d.c(nh1Var)) {
            r83 r83Var = this.k;
            if (r83Var == null || !r83Var.c(nh1Var)) {
                this.f.b(nh1Var);
                return;
            }
            return;
        }
        this.d.l(nh1Var);
        if (!this.e.j(nh1Var)) {
            z83 z83Var = this.c;
            if (!z83Var.j(nh1Var)) {
                f(nh1Var, z83Var);
            }
        }
        Set set = this.a;
        if (set == null) {
            return;
        }
        set.add(nh1Var.a);
    }

    public final void g(Set set, ic0 ic0Var) {
        a();
        this.a = set;
        this.b = ic0Var;
    }
}
