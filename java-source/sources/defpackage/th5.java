package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class th5 implements PointerInputEventHandler {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ pm3 b;
    public final /* synthetic */ w83 c;

    public th5(boolean z, pm3 pm3Var, w83 w83Var) {
        this.a = z;
        this.b = pm3Var;
        this.c = w83Var;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(ct3 ct3Var, ne0 ne0Var) {
        boolean z = this.a;
        t45 t45Var = t45.a;
        if (!z) {
            return t45Var;
        }
        Object b = jy6.b(ct3Var, new xn2(this.b, this.c, (ne0) null), ne0Var);
        return b == bi0.o ? b : t45Var;
    }
}
