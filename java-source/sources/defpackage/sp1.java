package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class sp1 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ float p;
    public final /* synthetic */ w83 q;

    public /* synthetic */ sp1(float f, w83 w83Var, byte b) {
        this.o = b;
        this.p = f;
        this.q = w83Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        w83 w83Var = this.q;
        float f = this.p;
        switch (b) {
            case u42.s /* 0 */:
                hb4 hb4Var = (hb4) obj;
                hb4Var.getClass();
                eb4.i(hb4Var, new iw3(f, new j70(0.0f, 1.0f), 0));
                eb4.h(hb4Var, new uc(w83Var, (byte) 18));
                return t45.a;
            default:
                tu0 tu0Var = (tu0) obj;
                tu0Var.getClass();
                int i = -tu0Var.d0(56.0f);
                float D = tu0Var.D(f);
                return new t82((b33.W((D + (((Float) w83Var.getValue()) != null ? r2.floatValue() : 0.0f)) - (tu0Var.D(56.0f) / 2.0f)) & 4294967295L) | (i << 32));
        }
    }
}
