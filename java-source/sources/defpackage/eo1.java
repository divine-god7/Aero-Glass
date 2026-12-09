package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class eo1 implements PointerInputEventHandler {
    public final /* synthetic */ rj3 a;
    public final /* synthetic */ bg1 b;
    public final /* synthetic */ j70 c;
    public final /* synthetic */ float d;
    public final /* synthetic */ w83 e;

    public eo1(rj3 rj3Var, bg1 bg1Var, j70 j70Var, float f, w83 w83Var) {
        this.a = rj3Var;
        this.b = bg1Var;
        this.c = j70Var;
        this.d = f;
        this.e = w83Var;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(final ct3 ct3Var, ne0 ne0Var) {
        float b = ((int) (((xq4) ct3Var).M >> 32)) - (((xq4) ct3Var).b() * 37.0f);
        final float f = b < 1.0f ? 1.0f : b;
        final rj3 rj3Var = this.a;
        je jeVar = new je(0, rj3Var, rj3.class, "release", "release()V", 0, (byte) 14);
        je jeVar2 = new je(0, rj3Var, rj3.class, "release", "release()V", 0, (byte) 15);
        final bg1 bg1Var = this.b;
        final j70 j70Var = this.c;
        final float f2 = this.d;
        final w83 w83Var = this.e;
        Object i = rz0.i(ct3Var, null, jeVar, jeVar2, new pg1() { // from class: do1
            @Override // defpackage.pg1
            public final Object f(Object obj, Object obj2) {
                xs3 xs3Var = (xs3) obj;
                ((Float) obj2).getClass();
                xs3Var.getClass();
                xs3Var.a();
                float intBitsToFloat = Float.intBitsToFloat((int) (xs3Var.c >> 32)) - ((((xq4) ct3.this).b() * 37.0f) / 2.0f);
                float f3 = f;
                float f4 = intBitsToFloat / f3;
                float x = b33.x(f4, 0.0f, 1.0f);
                rj3Var.a((f4 - x) * f3);
                ((bg1) w83Var.getValue()).k(bg1Var.k(Float.valueOf((x * f2) + j70Var.a)));
                return t45.a;
            }
        }, ne0Var, 1);
        return i == bi0.o ? i : t45.a;
    }
}
