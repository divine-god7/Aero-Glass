package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class hs1 implements PointerInputEventHandler {
    public final /* synthetic */ w83 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ w83 c;

    public hs1(w83 w83Var, long j, w83 w83Var2) {
        this.a = w83Var;
        this.b = j;
        this.c = w83Var2;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(ct3 ct3Var, ne0 ne0Var) {
        final w83 w83Var = this.a;
        m mVar = new m(ct3Var, w83Var, (byte) 28);
        final long j = this.b;
        final w83 w83Var2 = this.c;
        Object h = rz0.h(ct3Var, mVar, new zf1() { // from class: gs1
            @Override // defpackage.zf1
            public final Object a() {
                t11 t11Var = ps1.a;
                w83 w83Var3 = w83.this;
                Float f = (Float) w83Var3.getValue();
                if (f != null) {
                    float floatValue = f.floatValue();
                    x33 x33Var = (x33) w83Var2.getValue();
                    if (x33Var != null) {
                        x33Var.g((long) (floatValue * j));
                    }
                }
                w83Var3.setValue(null);
                return t45.a;
            }
        }, new tc(w83Var, (byte) 19), new kk3(ct3Var, w83Var, (byte) 27), ne0Var);
        return h == bi0.o ? h : t45.a;
    }
}
