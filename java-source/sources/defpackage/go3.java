package defpackage;

import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class go3 implements xz3 {
    public final Set o;
    public final z83 p = new z83(new nh1[16]);

    public go3(Set set) {
        this.o = set;
    }

    @Override // defpackage.xz3
    public final void a() {
        z83 z83Var = this.p;
        Object[] objArr = z83Var.o;
        int i = z83Var.q;
        for (int i2 = 0; i2 < i; i2++) {
            xz3 xz3Var = ((nh1) objArr[i2]).a;
            this.o.remove(xz3Var);
            xz3Var.a();
        }
    }

    @Override // defpackage.xz3
    public final void c() {
    }

    @Override // defpackage.xz3
    public final void d() {
    }
}
