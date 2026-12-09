package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ag0 implements PointerInputEventHandler {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public ag0(ai0 ai0Var, w83 w83Var, w83 w83Var2) {
        this.a = (byte) 4;
        this.c = ai0Var;
        this.d = w83Var;
        this.b = w83Var2;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(ct3 ct3Var, ne0 ne0Var) {
        Object d;
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 28;
        t45 t45Var = t45.a;
        bi0 bi0Var = bi0.o;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case u42.s /* 0 */:
                bz3 bz3Var = new bz3();
                eg0 eg0Var = (eg0) obj3;
                ai0 ai0Var = (ai0) obj2;
                Object b4 = r47.b(ct3Var, li3.o, new wf0(bz3Var, (byte) 0), new l9((Object) eg0Var, (Object) ai0Var, (Object) bz3Var, (Object) ct3Var, obj, (byte) 2), new xf0(eg0Var, ai0Var), new kk3((Object) bz3Var, (Object) eg0Var, (byte) 13), ne0Var);
                return b4 == bi0Var ? b4 : t45Var;
            case 1:
                Object d2 = gs4.d(ct3Var, null, null, null, new rd((bg1) obj3, (cz2) obj2, (pu2) obj, b3), ne0Var, 7);
                return d2 == bi0Var ? d2 : t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                Object d3 = gs4.d(ct3Var, null, null, null, new rd(obj3, obj2, obj, (byte) 29), ne0Var, 7);
                return d3 == bi0Var ? d3 : t45Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return (((lu2) obj3) == null && (d = gs4.d(ct3Var, null, new yy2((vu1) obj2, (w83) obj, b2), null, null, ne0Var, 13)) == bi0Var) ? d : t45Var;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                hu4 hu4Var = new hu4((ai0) obj2, (w83) obj, null);
                he4 he4Var = new he4((w83) obj3, (byte) 8);
                vr4 vr4Var = gs4.a;
                Object o = n63.o(new y7(ct3Var, hu4Var, he4Var, new bv3(ct3Var), null, (byte) 7), ne0Var);
                if (o != bi0Var) {
                    o = t45Var;
                }
                return o == bi0Var ? o : t45Var;
            default:
                bz3 bz3Var2 = new bz3();
                bz3 bz3Var3 = new bz3();
                tu0 tu0Var = (tu0) obj3;
                gd5 gd5Var = (gd5) obj2;
                long j = gd5Var.c;
                w83 w83Var = (w83) obj;
                Object f = rz0.f(ct3Var, new ne((Object) bz3Var2, (Object) bz3Var3, (Object) gd5Var, (Object) w83Var, (byte) 23), new qq3((Object) gd5Var, (Object) w83Var, (byte) 24), new n95(w83Var, b3), new nu0(bz3Var2, bz3Var3, gd5Var, tu0Var.D(iy0.b(j)), tu0Var.D(iy0.a(j)), w83Var), ne0Var);
                return f == bi0Var ? f : t45Var;
        }
    }

    public /* synthetic */ ag0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
