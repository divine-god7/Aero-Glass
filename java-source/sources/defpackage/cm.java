package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class cm implements pg1 {
    public final /* synthetic */ byte o = 0;
    public final /* synthetic */ float p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    public /* synthetic */ cm(qg1 qg1Var, float f, ai0 ai0Var, re reVar) {
        this.q = qg1Var;
        this.p = f;
        this.r = ai0Var;
        this.s = reVar;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        Object obj3 = this.s;
        Object obj4 = this.r;
        Object obj5 = this.q;
        switch (b) {
            case u42.s /* 0 */:
                ((Integer) obj2).getClass();
                qm.b((List) obj5, (s32) obj4, this.p, (q72) obj3, (ih1) obj, e44.Z(1));
                break;
            default:
                qg1 qg1Var = (qg1) obj5;
                ai0 ai0Var = (ai0) obj4;
                re reVar = (re) obj3;
                float floatValue = ((Float) obj2).floatValue();
                ((xs3) obj).getClass();
                float f = this.p;
                kp0.M(ai0Var, null, new xy2(reVar, floatValue, f, qg1Var != null ? f : 0.0f, null), 1);
                break;
        }
        return t45Var;
    }

    public /* synthetic */ cm(List list, s32 s32Var, float f, q72 q72Var, int i) {
        this.q = list;
        this.r = s32Var;
        this.p = f;
        this.s = q72Var;
    }
}
