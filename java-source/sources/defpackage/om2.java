package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class om2 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ w83 p;
    public final /* synthetic */ ArrayList q;
    public final /* synthetic */ List r;

    public /* synthetic */ om2(w83 w83Var, ArrayList arrayList, List list, boolean z, byte b) {
        this.o = b;
        this.p = w83Var;
        this.q = arrayList;
        this.r = list;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        List list = this.r;
        ArrayList arrayList = this.q;
        w83 w83Var = this.p;
        t45 t45Var = t45.a;
        zq3 zq3Var = (zq3) obj;
        switch (b) {
            case u42.s /* 0 */:
                zq3Var.o = true;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((qm2) arrayList.get(i)).j(zq3Var);
                }
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ((qm2) list.get(i2)).j(zq3Var);
                }
                zq3Var.o = false;
                w83Var.getValue();
                break;
            default:
                zq3Var.o = true;
                int size3 = arrayList.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    ((wo2) arrayList.get(i3)).j(zq3Var);
                }
                int size4 = list.size();
                for (int i4 = 0; i4 < size4; i4++) {
                    ((wo2) list.get(i4)).j(zq3Var);
                }
                zq3Var.o = false;
                w83Var.getValue();
                break;
        }
        return t45Var;
    }
}
