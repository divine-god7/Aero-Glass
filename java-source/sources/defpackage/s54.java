package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class s54 implements xz3 {
    public m64 o;
    public w54 p;
    public String q;
    public Object r;
    public Object[] s;
    public v54 t;
    public final e9 u = new e9(this, 23);

    public s54(m64 m64Var, w54 w54Var, String str, Object obj, Object[] objArr) {
        this.o = m64Var;
        this.p = w54Var;
        this.q = str;
        this.r = obj;
        this.s = objArr;
    }

    @Override // defpackage.xz3
    public final void a() {
        b();
    }

    public final void b() {
        String r;
        w54 w54Var = this.p;
        v54 v54Var = this.t;
        if (v54Var != null) {
            kp.h("entry(", v54Var, ") is not null");
            return;
        }
        if (w54Var != null) {
            e9 e9Var = this.u;
            Object a = e9Var.a();
            if (a == null || w54Var.d(a)) {
                this.t = w54Var.a(this.q, e9Var);
                return;
            }
            if (a instanceof jj4) {
                jj4 jj4Var = (jj4) a;
                if (jj4Var.c() == c53.y || jj4Var.c() == o63.y || jj4Var.c() == za6.t) {
                    r = "MutableState containing " + jj4Var.getValue() + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it as a stateSaver parameter to rememberSaveable().";
                } else {
                    r = "If you use a custom SnapshotMutationPolicy for your MutableState you have to write a custom Saver";
                }
            } else {
                r = ux5.r(a);
            }
            throw new IllegalArgumentException(r);
        }
    }

    @Override // defpackage.xz3
    public final void c() {
        v54 v54Var = this.t;
        if (v54Var != null) {
            ((sk) v54Var).F();
        }
    }

    @Override // defpackage.xz3
    public final void d() {
        v54 v54Var = this.t;
        if (v54Var != null) {
            ((sk) v54Var).F();
        }
    }
}
