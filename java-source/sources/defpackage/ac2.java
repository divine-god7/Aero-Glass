package defpackage;

import sun.misc.Unsafe;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public class ac2 extends fc2 {
    public final boolean r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ac2(yb2 yb2Var) {
        super(true);
        boolean z = true;
        U(yb2Var);
        Unsafe unsafe = cq.a;
        long j = fc2.p;
        f60 f60Var = (f60) unsafe.getObjectVolatile(this, j);
        g60 g60Var = f60Var instanceof g60 ? (g60) f60Var : null;
        if (g60Var != null) {
            fc2 l = g60Var.l();
            while (!l.O()) {
                f60 f60Var2 = (f60) cq.a.getObjectVolatile(l, j);
                g60 g60Var2 = f60Var2 instanceof g60 ? (g60) f60Var2 : null;
                if (g60Var2 != null) {
                    l = g60Var2.l();
                }
            }
            this.r = z;
        }
        z = false;
        this.r = z;
    }

    @Override // defpackage.fc2
    public final boolean O() {
        return this.r;
    }

    @Override // defpackage.fc2
    public final boolean P() {
        return true;
    }
}
