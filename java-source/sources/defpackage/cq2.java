package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class cq2 implements PointerInputEventHandler {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ float b;
    public final /* synthetic */ w83 c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public cq2(vu1 vu1Var, w83 w83Var, float f, s52 s52Var, w83 w83Var2, w83 w83Var3) {
        this.d = vu1Var;
        this.c = w83Var;
        this.b = f;
        this.g = s52Var;
        this.e = w83Var2;
        this.f = w83Var3;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(ct3 ct3Var, ne0 ne0Var) {
        Object b;
        byte b2 = this.a;
        bi0 bi0Var = bi0.o;
        Object obj = this.g;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        t45 t45Var = t45.a;
        switch (b2) {
            case u42.s /* 0 */:
                Object b3 = jy6.b(ct3Var, new bq2((vu1) obj4, this.c, this.b, (s52) obj, (w83) obj3, (w83) obj2, null), ne0Var);
                return b3 == bi0Var ? b3 : t45Var;
            case 1:
                if (((lu2) obj4) != null) {
                    return t45Var;
                }
                final float f = this.b;
                final float f2 = f * 0.25f;
                bz3 bz3Var = new bz3();
                final re reVar = (re) obj3;
                r7 r7Var = new r7(bz3Var, reVar, f, (byte) 7);
                final re reVar2 = (re) obj2;
                final ai0 ai0Var = (ai0) obj;
                final w83 w83Var = this.c;
                Object b4 = r47.b(ct3Var, li3.o, r7Var, new bg1() { // from class: ry2
                    @Override // defpackage.bg1
                    public final Object k(Object obj5) {
                        float floatValue = ((Float) obj5).floatValue();
                        float floatValue2 = ((Number) re.this.d()).floatValue();
                        t45 t45Var2 = t45.a;
                        if (floatValue2 == 0.0f) {
                            kp0.M(ai0Var, null, new sy2(reVar, floatValue, f2, f, w83Var, null), 3);
                        }
                        return t45Var2;
                    }
                }, new ti1(ai0Var, reVar, (byte) 24), new lk(reVar2, bz3Var, ai0Var, reVar, f), ne0Var);
                return b4 == bi0Var ? b4 : t45Var;
            default:
                if (((lu2) obj4) != null) {
                    return t45Var;
                }
                ai0 ai0Var2 = (ai0) obj3;
                re reVar3 = (re) obj2;
                qg1 qg1Var = (qg1) obj;
                float f3 = this.b;
                w83 w83Var2 = this.c;
                b = r47.b(ct3Var, li3.p, new ku2((byte) 22), new qu0(ai0Var2, reVar3, f3, qg1Var, w83Var2, (byte) 1), new gl1(ai0Var2, reVar3, f3, qg1Var, w83Var2, (byte) 1), new cm(qg1Var, f3, ai0Var2, reVar3), ne0Var);
                return b == bi0Var ? b : t45Var;
        }
    }

    public cq2(lu2 lu2Var, float f, re reVar, re reVar2, ai0 ai0Var, w83 w83Var) {
        this.d = lu2Var;
        this.b = f;
        this.e = reVar;
        this.f = reVar2;
        this.g = ai0Var;
        this.c = w83Var;
    }

    public cq2(lu2 lu2Var, ai0 ai0Var, re reVar, float f, qg1 qg1Var, w83 w83Var) {
        this.d = lu2Var;
        this.e = ai0Var;
        this.f = reVar;
        this.b = f;
        this.g = qg1Var;
        this.c = w83Var;
    }
}
