package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class l80 implements PointerInputEventHandler {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ float b;
    public final /* synthetic */ w83 c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public l80(float f, w83 w83Var, w83 w83Var2, w83 w83Var3) {
        this.b = f;
        this.c = w83Var;
        this.d = w83Var2;
        this.e = w83Var3;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(ct3 ct3Var, ne0 ne0Var) {
        byte b = this.a;
        w83 w83Var = this.c;
        t45 t45Var = t45.a;
        bi0 bi0Var = bi0.o;
        Object obj = this.d;
        Object obj2 = this.e;
        switch (b) {
            case u42.s /* 0 */:
                Object d = gs4.d(ct3Var, null, null, null, new k80(this.b, this.c, (w83) obj, (w83) obj2, (byte) 0), ne0Var, 7);
                return d == bi0Var ? d : t45Var;
            case 1:
                float b2 = ((int) (((xq4) ct3Var).M >> 32)) - (((xq4) ct3Var).b() * 37.0f);
                Object d2 = gs4.d(ct3Var, null, null, null, new rd((bg1) obj2, new qt0((j70) obj, ct3Var, b2 < 1.0f ? 1.0f : b2, this.b, (byte) 1), w83Var, (byte) 13), ne0Var, 7);
                return d2 == bi0Var ? d2 : t45Var;
            default:
                bz3 bz3Var = new bz3();
                bz3 bz3Var2 = new bz3();
                Object k = rz0.k(ct3Var, new rd(bz3Var, bz3Var2, w83Var, (byte) 25), null, new lk(bz3Var, bz3Var2, this.b, (vu1) obj2, (w83) obj), ne0Var, 6);
                return k == bi0Var ? k : t45Var;
        }
    }

    public l80(j70 j70Var, float f, bg1 bg1Var, w83 w83Var) {
        this.d = j70Var;
        this.b = f;
        this.e = bg1Var;
        this.c = w83Var;
    }

    public l80(w83 w83Var, float f, vu1 vu1Var, w83 w83Var2) {
        this.c = w83Var;
        this.b = f;
        this.e = vu1Var;
        this.d = w83Var2;
    }
}
