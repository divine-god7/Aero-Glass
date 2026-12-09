package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class f73 extends bn2 {
    public final q83 b;
    public final ArrayList c;
    public final q83 d;
    public final q3 e;

    public f73() {
        super((byte) 1);
        this.b = u42.m();
        this.c = new ArrayList();
        this.d = new q83();
        pw2 pw2Var = new pw2(this, (byte) 17);
        ej4.b(ej4.a);
        synchronized (ej4.c) {
            ej4.h = v70.G0(ej4.h, pw2Var);
        }
        this.e = new q3(pw2Var);
    }

    @Override // defpackage.bn2
    public final void a(pb4 pb4Var) {
        this.c.add(new d73(pb4Var));
    }

    @Override // defpackage.bn2
    public final void b() {
        synchronized (this.a) {
            try {
                ArrayList arrayList = this.c;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    e73 e73Var = (e73) arrayList.get(i);
                    if (e73Var instanceof c73) {
                        u42.f(this.b, ((c73) e73Var).a, ((c73) e73Var).b);
                    } else {
                        if (!(e73Var instanceof d73)) {
                            throw new u90(false);
                        }
                        u42.J(this.b, ((d73) e73Var).a);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.c.clear();
    }

    @Override // defpackage.bn2
    public final void d() {
        this.e.a();
        this.c.clear();
        this.d.a();
        synchronized (this.a) {
            this.b.a();
        }
    }

    @Override // defpackage.bn2
    public final bg1 m(pb4 pb4Var) {
        q83 q83Var = this.d;
        bg1 bg1Var = (bg1) q83Var.g(pb4Var);
        if (bg1Var == null) {
            bg1Var = new ow1(this, pb4Var, (byte) 19);
            int f = q83Var.f(pb4Var);
            if (f < 0) {
                f = ~f;
            }
            Object[] objArr = q83Var.c;
            Object obj = objArr[f];
            q83Var.b[f] = pb4Var;
            objArr[f] = bg1Var;
        }
        return bg1Var;
    }

    @Override // defpackage.bn2
    public final void n(v40 v40Var) {
        this.d.k(v40Var);
        a(v40Var);
        b();
    }

    public final void q(pb4 pb4Var, Object obj) {
        this.c.add(new c73(pb4Var, obj));
    }
}
