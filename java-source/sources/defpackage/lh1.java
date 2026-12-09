package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class lh1 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;

    public /* synthetic */ lh1(Object obj, byte b) {
        this.o = b;
        this.p = obj;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        Object obj = this.p;
        switch (b) {
            case u42.s /* 0 */:
                ArrayList arrayList = ((mh1) obj).a;
                q83 q83Var = new q83(arrayList.size());
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    hd2 hd2Var = (hd2) arrayList.get(i);
                    Object obj2 = hd2Var.b;
                    int i2 = hd2Var.a;
                    g73.a(q83Var, obj2 != null ? new gc2(Integer.valueOf(i2), hd2Var.b) : Integer.valueOf(i2), hd2Var);
                }
                return new g73(q83Var);
            default:
                return new b80(((cl1) obj).a().a);
        }
    }
}
