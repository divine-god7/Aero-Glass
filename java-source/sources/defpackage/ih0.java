package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ih0 implements PointerInputEventHandler {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ih0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(ct3 ct3Var, ne0 ne0Var) {
        Object b;
        byte b2 = this.a;
        t45 t45Var = t45.a;
        bi0 bi0Var = bi0.o;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b2) {
            case u42.s /* 0 */:
                Object o = n63.o(new hh0((Object) ct3Var, obj2, obj, (ne0) null, (byte) 0), ne0Var);
                return o == bi0Var ? o : t45Var;
            default:
                ai0 ai0Var = (ai0) obj2;
                a05 a05Var = (a05) obj;
                b = r47.b(ct3Var, li3.p, new ku2((byte) 22), new le4(ai0Var, a05Var, (byte) 20), new fh5(ai0Var, a05Var, (byte) 1), new yz4(a05Var, (byte) 1), ne0Var);
                return b == bi0Var ? b : t45Var;
        }
    }
}
