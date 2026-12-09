package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class h04 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ ArrayList p;
    public final /* synthetic */ ab0 q;

    public /* synthetic */ h04(ArrayList arrayList, ab0 ab0Var, int i, byte b) {
        this.o = b;
        this.p = arrayList;
        this.q = ab0Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        ab0 ab0Var = this.q;
        ArrayList arrayList = this.p;
        ih1 ih1Var = (ih1) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case u42.s /* 0 */:
                j04.h(arrayList, ab0Var, ih1Var, e44.Z(49));
                break;
            default:
                j04.g(arrayList, ab0Var, ih1Var, e44.Z(49));
                break;
        }
        return t45Var;
    }
}
