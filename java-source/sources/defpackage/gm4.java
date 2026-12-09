package defpackage;

import java.io.Serializable;
import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class gm4 extends rq4 implements tg1 {
    public /* synthetic */ String s;
    public /* synthetic */ f94 t;
    public /* synthetic */ dm3 u;
    public /* synthetic */ boolean v;
    public /* synthetic */ nh w;

    public gm4(ne0 ne0Var) {
        super(6, ne0Var);
    }

    @Override // defpackage.tg1
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Serializable serializable) {
        boolean booleanValue = ((Boolean) obj4).booleanValue();
        gm4 gm4Var = new gm4((ne0) serializable);
        gm4Var.s = (String) obj;
        gm4Var.t = (f94) obj2;
        gm4Var.u = (dm3) obj3;
        gm4Var.v = booleanValue;
        gm4Var.w = (nh) obj5;
        return gm4Var.t(t45.a);
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        Object obj2;
        Object obj3;
        String str = this.s;
        f94 f94Var = this.t;
        dm3 dm3Var = this.u;
        boolean z = this.v;
        nh nhVar = this.w;
        u42.R(obj);
        s52 s52Var = (s52) dm3Var.o;
        s52 s52Var2 = (s52) dm3Var.p;
        Iterator it = nhVar.a().iterator();
        while (true) {
            obj2 = null;
            if (!it.hasNext()) {
                obj3 = null;
                break;
            }
            obj3 = it.next();
            if (x92.j(((bk) obj3).a.a, "com.android.settings")) {
                break;
            }
        }
        bk bkVar = (bk) obj3;
        Iterator it2 = nhVar.a().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            if (x92.j(((bk) next).a.a, "com.android.vending")) {
                obj2 = next;
                break;
            }
        }
        return new bm4(str, f94Var, s52Var, s52Var2, z, bkVar, (bk) obj2);
    }
}
