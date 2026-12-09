package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class h8 implements nj3 {
    public final Context a;
    public final tu0 b;
    public final long c;
    public final gk3 d;

    public h8(Context context, tu0 tu0Var, long j, gk3 gk3Var) {
        this.a = context;
        this.b = tu0Var;
        this.c = j;
        this.d = gk3Var;
    }

    @Override // defpackage.nj3
    public final mj3 a() {
        return new g8(this.a, this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!h8.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        h8 h8Var = (h8) obj;
        if (!x92.j(this.a, h8Var.a) || !x92.j(this.b, h8Var.b)) {
            return false;
        }
        long j = h8Var.c;
        int i = b80.m;
        return g45.a(this.c, j) && this.d.equals(h8Var.d);
    }

    public final int hashCode() {
        int hashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        int i = b80.m;
        return this.d.hashCode() + yk2.b(hashCode, 31, this.c);
    }
}
