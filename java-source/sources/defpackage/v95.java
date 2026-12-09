package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class v95 implements PointerInputEventHandler {
    public final /* synthetic */ z8 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ qg1 c;
    public final /* synthetic */ long d;
    public final /* synthetic */ pm3 e;
    public final /* synthetic */ pm3 f;
    public final /* synthetic */ pm3 g;

    public v95(z8 z8Var, float f, qg1 qg1Var, long j, pm3 pm3Var, pm3 pm3Var2, pm3 pm3Var3) {
        this.a = z8Var;
        this.b = f;
        this.c = qg1Var;
        this.d = j;
        this.e = pm3Var;
        this.f = pm3Var2;
        this.g = pm3Var3;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(ct3 ct3Var, ne0 ne0Var) {
        Object b = jy6.b(ct3Var, new n15(new u95(this.a, this.b, this.c, this.d, this.e, this.f, this.g), null), ne0Var);
        t45 t45Var = t45.a;
        bi0 bi0Var = bi0.o;
        if (b != bi0Var) {
            b = t45Var;
        }
        return b == bi0Var ? b : t45Var;
    }
}
