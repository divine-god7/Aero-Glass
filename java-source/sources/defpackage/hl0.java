package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class hl0 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ j12 p;
    public final /* synthetic */ rd4 q;
    public final /* synthetic */ bg1 r;

    public /* synthetic */ hl0(j12 j12Var, rd4 rd4Var, bg1 bg1Var, byte b) {
        this.o = b;
        this.p = j12Var;
        this.q = rd4Var;
        this.r = bg1Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        Object obj3;
        byte b = this.o;
        t45 t45Var = t45.a;
        Object obj4 = yb0.a;
        j12 j12Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                if (!ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    ih1Var.X();
                    break;
                } else {
                    String d = ho4.d(2131755618, ih1Var);
                    ih1Var.d0(-1237220051);
                    x41 x41Var = cz1.s;
                    ArrayList arrayList = new ArrayList(w70.s(x41Var, 10));
                    Iterator it = x41Var.iterator();
                    while (it.hasNext()) {
                        cz1 cz1Var = (cz1) it.next();
                        arrayList.add(ho4.e(2131755456, new Object[]{Integer.valueOf(cz1Var.o), Integer.valueOf(cz1Var.p)}, ih1Var));
                    }
                    ih1Var.q(false);
                    int ordinal = j12Var.R.ordinal();
                    rd4 rd4Var = this.q;
                    boolean h = ih1Var.h(rd4Var);
                    Object P = ih1Var.P();
                    if (h || P == obj4) {
                        P = new pl0(rd4Var, (byte) 1);
                        ih1Var.m0(P);
                    }
                    re4.f(d, arrayList, ordinal, (bg1) P, this.r, null, ih1Var, 0, 32);
                    String d2 = ho4.d(2131755656, ih1Var);
                    boolean z = j12Var.S;
                    boolean h2 = ih1Var.h(rd4Var);
                    Object P2 = ih1Var.P();
                    if (h2 || P2 == obj4) {
                        P2 = new w8(1, rd4Var, rd4.class, "setLargeIcons", "setLargeIcons(Z)V", 0, (byte) 23);
                        obj3 = rd4Var;
                        ih1Var.m0(P2);
                    } else {
                        obj3 = rd4Var;
                    }
                    vl1.f(d2, z, (bg1) ((ah1) P2), null, false, null, ih1Var, 0, 56);
                    String d3 = ho4.d(2131755652, ih1Var);
                    boolean z2 = j12Var.T;
                    boolean h3 = ih1Var.h(obj3);
                    Object P3 = ih1Var.P();
                    if (h3 || P3 == obj4) {
                        P3 = new w8(1, obj3, rd4.class, "setShowLabels", "setShowLabels(Z)V", 0, (byte) 24);
                        ih1Var.m0(P3);
                    }
                    vl1.f(d3, z2, (bg1) ((ah1) P3), null, false, null, ih1Var, 0, 56);
                    break;
                }
            default:
                ih1 ih1Var2 = (ih1) obj;
                int intValue2 = ((Integer) obj2).intValue();
                if (!ih1Var2.U(intValue2 & 1, (intValue2 & 3) != 2)) {
                    ih1Var2.X();
                    break;
                } else {
                    yy1 yy1Var = j12Var.l;
                    List list = re4.a;
                    rd4 rd4Var2 = this.q;
                    boolean h4 = ih1Var2.h(rd4Var2);
                    Object P4 = ih1Var2.P();
                    if (h4 || P4 == obj4) {
                        Object ql0Var = new ql0(1, rd4Var2, rd4.class, "setSwipeDownEnd", "setSwipeDownEnd(Lcom/siddastic/launcher/core/datastore/HomeGesture;)V", 0, (byte) 8);
                        ih1Var2.m0(ql0Var);
                        P4 = ql0Var;
                    }
                    re4.i(2131755730, yy1Var, list, (bg1) ((ah1) P4), this.r, ih1Var2, 0);
                    break;
                }
        }
        return t45Var;
    }
}
