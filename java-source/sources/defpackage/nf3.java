package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class nf3 implements PointerInputEventHandler {
    public final /* synthetic */ ai0 a;
    public final /* synthetic */ ym4 b;
    public final /* synthetic */ w83 c;
    public final /* synthetic */ w83 d;
    public final /* synthetic */ ve4 e;
    public final /* synthetic */ w83 f;

    public nf3(ai0 ai0Var, ym4 ym4Var, w83 w83Var, w83 w83Var2, ve4 ve4Var, w83 w83Var3) {
        this.a = ai0Var;
        this.b = ym4Var;
        this.c = w83Var;
        this.d = w83Var2;
        this.e = ve4Var;
        this.f = w83Var3;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(ct3 ct3Var, ne0 ne0Var) {
        Object b = jy6.b(ct3Var, new mf3(this.a, this.b, this.c, this.d, this.e, this.f, null), ne0Var);
        return b == bi0.o ? b : t45.a;
    }
}
