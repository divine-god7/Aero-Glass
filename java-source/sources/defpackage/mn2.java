package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class mn2 {
    public final t54 a;
    public final e9 b;
    public final q83 c;

    public mn2(t54 t54Var, e9 e9Var) {
        this.a = t54Var;
        this.b = e9Var;
        long[] jArr = u64.a;
        this.c = new q83();
    }

    public final pg1 a(int i, Object obj, Object obj2) {
        q83 q83Var = this.c;
        ln2 ln2Var = (ln2) q83Var.g(obj);
        byte b = 5;
        if (ln2Var != null && ln2Var.c == i && x92.j(ln2Var.b, obj2)) {
            ab0 ab0Var = ln2Var.d;
            if (ab0Var != null) {
                return ab0Var;
            }
            ab0 ab0Var2 = new ab0(818252804, true, new c00(ln2Var.e, ln2Var, b));
            ln2Var.d = ab0Var2;
            return ab0Var2;
        }
        ln2 ln2Var2 = new ln2(this, i, obj, obj2);
        q83Var.m(obj, ln2Var2);
        ab0 ab0Var3 = ln2Var2.d;
        if (ab0Var3 != null) {
            return ab0Var3;
        }
        ab0 ab0Var4 = new ab0(818252804, true, new c00(this, ln2Var2, b));
        ln2Var2.d = ab0Var4;
        return ab0Var4;
    }

    public final Object b(Object obj) {
        if (obj == null) {
            return null;
        }
        ln2 ln2Var = (ln2) this.c.g(obj);
        if (ln2Var != null) {
            return ln2Var.b;
        }
        nn2 nn2Var = (nn2) this.b.a();
        int e = nn2Var.e(obj);
        if (e != -1) {
            return nn2Var.c(e);
        }
        return null;
    }
}
