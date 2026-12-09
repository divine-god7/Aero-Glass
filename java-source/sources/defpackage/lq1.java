package defpackage;

import java.util.Collection;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class lq1 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ lc5 p;
    public final /* synthetic */ w83 q;

    public /* synthetic */ lq1(lc5 lc5Var, w83 w83Var, byte b) {
        this.o = b;
        this.p = lc5Var;
        this.q = w83Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        t45 t45Var = t45.a;
        w83 w83Var = this.q;
        lc5 lc5Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                Iterable iterable = lc5Var.a;
                if (booleanValue) {
                    iterable = v70.F0(w70.Q("@one"), iterable);
                }
                w83Var.setValue(v70.A0(iterable, "\n", null, null, null, 62));
                break;
            default:
                Collection collection = (List) obj;
                collection.getClass();
                if (!collection.isEmpty()) {
                    if (lc5Var.b) {
                        collection = v70.F0(w70.Q("@one"), collection);
                    }
                    w83Var.setValue(v70.A0(collection, "\n", null, null, null, 62));
                    break;
                }
                break;
        }
        return t45Var;
    }
}
