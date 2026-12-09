package defpackage;

import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ap1 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ List p;

    public /* synthetic */ ap1(List list, byte b) {
        this.o = b;
        this.p = list;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        List list = this.p;
        switch (b) {
            case u42.s /* 0 */:
                Object obj2 = list.get(((Integer) obj).intValue());
                obj2.getClass();
                return (String) obj2;
            case 1:
                jz1 jz1Var = (jz1) obj;
                jz1Var.getClass();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    jz1Var = jz1Var.v(((Number) it.next()).longValue());
                }
                return jz1Var.w();
            default:
                hb4 hb4Var = (hb4) obj;
                hb4Var.getClass();
                if (!list.isEmpty()) {
                    eb4.f(hb4Var, list);
                }
                return t45.a;
        }
    }
}
