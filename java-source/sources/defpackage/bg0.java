package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class bg0 implements PointerInputEventHandler {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ w83 b;
    public final /* synthetic */ w83 c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public bg0(vu1 vu1Var, w83 w83Var, ai0 ai0Var, re reVar, w83 w83Var2) {
        this.f = vu1Var;
        this.b = w83Var;
        this.d = ai0Var;
        this.e = reVar;
        this.c = w83Var2;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(ct3 ct3Var, ne0 ne0Var) {
        byte b = this.a;
        w83 w83Var = this.b;
        t45 t45Var = t45.a;
        bi0 bi0Var = bi0.o;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.f;
        switch (b) {
            case u42.s /* 0 */:
                pm3 pm3Var = (pm3) obj;
                rj3 rj3Var = (rj3) obj2;
                Object j = rz0.j(ct3Var, new m(w83Var, pm3Var, (byte) 17), new je(0, rj3Var, rj3.class, "release", "release()V", 0, (byte) 2), new je(0, rj3Var, rj3.class, "release", "release()V", 0, (byte) 3), new nl((Object) ct3Var, (Object) rj3Var, obj3, (Object) pm3Var, (Object) this.c, (byte) 2), ne0Var);
                return j == bi0Var ? j : t45Var;
            case 1:
                bz3 bz3Var = new bz3();
                az3 az3Var = new az3();
                bv2 bv2Var = (bv2) obj2;
                ai0 ai0Var = (ai0) obj;
                ne neVar = new ne(bv2Var, az3Var, ai0Var, bz3Var);
                w83 w83Var2 = this.b;
                w83 w83Var3 = this.c;
                Object b2 = r47.b(ct3Var, li3.o, neVar, new l9((Object) bv2Var, (Object) ai0Var, (Object) az3Var, (Object) w83Var2, (Object) w83Var3, (byte) 10), new sa(bv2Var, ai0Var, az3Var, w83Var2, w83Var3, (byte) 5), new b(bz3Var, bv2Var, ai0Var, (w83) obj3, (byte) 17), ne0Var);
                return b2 == bi0Var ? b2 : t45Var;
            default:
                Object d = gs4.d(ct3Var, null, new yy2((vu1) obj3, w83Var, (byte) 1), new zy2((ai0) obj2, (re) obj, null), new uw1(this.c, (byte) 19), ne0Var, 1);
                return d == bi0Var ? d : t45Var;
        }
    }

    public bg0(bv2 bv2Var, ai0 ai0Var, w83 w83Var, w83 w83Var2, w83 w83Var3) {
        this.d = bv2Var;
        this.e = ai0Var;
        this.b = w83Var;
        this.c = w83Var2;
        this.f = w83Var3;
    }

    public bg0(rj3 rj3Var, w83 w83Var, pm3 pm3Var, vu1 vu1Var, w83 w83Var2) {
        this.d = rj3Var;
        this.b = w83Var;
        this.e = pm3Var;
        this.f = vu1Var;
        this.c = w83Var2;
    }
}
