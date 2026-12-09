package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class pq1 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ bg1 p;
    public final /* synthetic */ c04 q;

    public /* synthetic */ pq1(bg1 bg1Var, c04 c04Var, byte b) {
        this.o = b;
        this.p = bg1Var;
        this.q = c04Var;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        t45 t45Var = t45.a;
        c04 c04Var = this.q;
        bg1 bg1Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                ArrayList arrayList = c04Var.a;
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (!((b04) obj).b) {
                        arrayList2.add(obj);
                    }
                }
                bg1Var.k(new c04(arrayList2));
                break;
            default:
                bg1Var.k(new c04(v70.G0(c04Var.a, new b04(""))));
                break;
        }
        return t45Var;
    }
}
