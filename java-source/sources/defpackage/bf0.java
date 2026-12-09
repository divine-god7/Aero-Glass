package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class bf0 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ int p;
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ bf0(s52 s52Var, bg1 bg1Var, si1 si1Var, s52 s52Var2, g53 g53Var, int i, int i2) {
        this.o = (byte) 2;
        this.s = s52Var;
        this.u = bg1Var;
        this.r = si1Var;
        this.v = s52Var2;
        this.t = g53Var;
        this.p = i;
        this.q = i2;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        int i = this.p;
        t45 t45Var = t45.a;
        Object obj3 = this.v;
        Object obj4 = this.u;
        Object obj5 = this.t;
        Object obj6 = this.s;
        Object obj7 = this.r;
        switch (b) {
            case u42.s /* 0 */:
                ((Integer) obj2).getClass();
                cg0.k((si1) obj7, (xn1) obj6, (g53) obj5, (dn1) obj4, (ab0) obj3, (ih1) obj, e44.Z(1 | i), this.q);
                break;
            case 1:
                ((Integer) obj2).getClass();
                eu0.x((fu0) obj7, (String) obj6, (String) obj5, (String) obj4, (String) obj3, (ih1) obj, e44.Z(1 | i), this.q);
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((Integer) obj2).getClass();
                l37.a((s52) obj6, (bg1) obj4, (si1) obj7, (s52) obj3, (g53) obj5, (ih1) obj, e44.Z(i | 1), this.q);
                break;
            default:
                ((Integer) obj2).getClass();
                int Z = e44.Z(1);
                re4.f((String) obj7, (ArrayList) obj6, this.p, (bg1) obj5, (bg1) obj4, (String) obj3, (ih1) obj, Z, this.q);
                break;
        }
        return t45Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ bf0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i, int i2, byte b) {
        this.o = b;
        this.r = obj;
        this.s = obj2;
        this.t = obj3;
        this.u = obj4;
        this.v = obj5;
        this.p = i;
        this.q = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ bf0(String str, ArrayList arrayList, int i, bg1 bg1Var, bg1 bg1Var2, String str2, int i2, int i3) {
        this.o = (byte) 3;
        this.r = str;
        this.s = arrayList;
        this.p = i;
        this.t = bg1Var;
        this.u = bg1Var2;
        this.v = str2;
        this.q = i3;
    }
}
