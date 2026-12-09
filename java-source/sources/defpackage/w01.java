package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class w01 extends rq4 implements qg1 {
    public /* synthetic */ List s;
    public /* synthetic */ boolean t;

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        boolean booleanValue = ((Boolean) obj2).booleanValue();
        w01 w01Var = new w01(3, (ne0) obj3);
        w01Var.s = (List) obj;
        w01Var.t = booleanValue;
        return w01Var.t(t45.a);
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        List list = this.s;
        boolean z = this.t;
        u42.R(obj);
        return z ? list : s31.o;
    }
}
