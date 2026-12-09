package defpackage;

import java.util.Set;
import java.util.logging.Level;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class yp5 extends ur5 {
    public final Set p;
    public final bp5 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yp5(String str) {
        super(str);
        Level level = Level.ALL;
        this.p = zp5.t;
        this.q = zp5.u;
    }

    @Override // defpackage.ur5
    public final void u(a87 a87Var) {
        String str = (String) a87Var.d().e(oo5.a);
        if (str == null) {
            str = (String) this.o;
        }
        if (str == null) {
            co5 co5Var = a87Var.d;
            if (co5Var == null) {
                kp.w("cannot request log site information prior to postProcess()");
                return;
            }
            str = co5Var.a();
            int indexOf = str.indexOf(36, str.lastIndexOf(46));
            if (indexOf >= 0) {
                str = str.substring(0, indexOf);
            }
        }
        zp5.S(a87Var, ip6.b(str), Level.ALL, this.p, this.q);
    }
}
