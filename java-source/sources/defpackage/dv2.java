package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class dv2 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ bv2 p;

    public /* synthetic */ dv2(bv2 bv2Var, byte b) {
        this.o = b;
        this.p = bv2Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        float f;
        byte b = this.o;
        t45 t45Var = t45.a;
        bv2 bv2Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                ((ex0) obj).getClass();
                return new va(bv2Var, (byte) 7);
            case 1:
                bv2Var.g.i((int) (((b92) obj).a & 4294967295L));
                return t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((tu0) obj).getClass();
                return new t82(b33.W(bv2Var.f()) & 4294967295L);
            default:
                h01 h01Var = (h01) obj;
                h01Var.getClass();
                float D = h01Var.D(mv2.d);
                if (Float.isNaN(bv2Var.e.h()) || D <= 0.0f) {
                    f = 0.0f;
                } else {
                    pm3 pm3Var = bv2Var.d;
                    f = Math.max(bv2Var.f.h() * (1.0f - (pm3Var.h() <= 0.0f ? 0.0f : b33.x((-bv2Var.a()) / pm3Var.h(), 0.0f, 1.0f))), b33.x(bv2Var.a() / D, 0.0f, 1.0f)) * 0.33f;
                }
                if (f > 0.0f) {
                    h01.Q(h01Var, b80.b, 0L, 0L, f, null, 0, 118);
                }
                return t45Var;
        }
    }
}
