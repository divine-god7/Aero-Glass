package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class vr1 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ float p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;

    public /* synthetic */ vr1(zb3 zb3Var, x33 x33Var, float f, int i) {
        this.o = (byte) 1;
        this.q = zb3Var;
        this.r = x33Var;
        this.p = f;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        Object obj3 = this.r;
        float f = this.p;
        Object obj4 = this.q;
        switch (b) {
            case u42.s /* 0 */:
                ((Integer) obj2).getClass();
                ps1.k((i61) obj4, f, (g53) obj3, (ih1) obj, e44.Z(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                ps1.J((zb3) obj4, (x33) obj3, f, (ih1) obj, e44.Z(385));
                break;
            default:
                ((Integer) obj2).getClass();
                j04.i((ArrayList) obj4, f, (ab0) obj3, (ih1) obj, e44.Z(385));
                break;
        }
        return t45Var;
    }

    public /* synthetic */ vr1(Object obj, float f, Object obj2, int i, byte b) {
        this.o = b;
        this.q = obj;
        this.p = f;
        this.r = obj2;
    }
}
