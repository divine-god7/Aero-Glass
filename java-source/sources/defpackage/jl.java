package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class jl implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ hn4 p;
    public final /* synthetic */ hn4 q;

    public /* synthetic */ jl(hn4 hn4Var, hn4 hn4Var2, byte b) {
        this.o = b;
        this.p = hn4Var;
        this.q = hn4Var2;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        t45 t45Var = t45.a;
        hn4 hn4Var = this.q;
        hn4 hn4Var2 = this.p;
        switch (b) {
            case u42.s /* 0 */:
                t24 t24Var = (t24) obj;
                t24Var.getClass();
                t24Var.c(((Number) hn4Var2.getValue()).floatValue() * (((Boolean) hn4Var.getValue()).booleanValue() ? 0.3f : 1.0f));
                return t45Var;
            case 1:
                t24 t24Var2 = (t24) obj;
                t24Var2.getClass();
                t24Var2.p(((Number) hn4Var2.getValue()).floatValue());
                t24Var2.q(((Number) hn4Var2.getValue()).floatValue());
                t24Var2.c(b33.x(((Number) hn4Var.getValue()).floatValue(), 0.0f, 1.0f));
                t24Var2.i(2);
                return t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((tu0) obj).getClass();
                return new t82((r9.d0(((ey0) hn4Var.getValue()).o) & 4294967295L) | (r9.d0(((ey0) hn4Var2.getValue()).o) << 32));
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ((tu0) obj).getClass();
                return new t82((r9.d0(((ey0) hn4Var.getValue()).o) & 4294967295L) | (r9.d0(((ey0) hn4Var2.getValue()).o) << 32));
            case su3.LONG_FIELD_NUMBER /* 4 */:
                ((tu0) obj).getClass();
                return new t82((r9.d0(((ey0) hn4Var.getValue()).o) & 4294967295L) | (r9.d0(((ey0) hn4Var2.getValue()).o) << 32));
            case 5:
                ((tu0) obj).getClass();
                return new t82((r9.d0(((ey0) hn4Var.getValue()).o) & 4294967295L) | (r9.d0(((ey0) hn4Var2.getValue()).o) << 32));
            case 6:
                ((tu0) obj).getClass();
                return new t82((r9.d0(((ey0) hn4Var.getValue()).o) & 4294967295L) | (r9.d0(((ey0) hn4Var2.getValue()).o) << 32));
            default:
                t24 t24Var3 = (t24) obj;
                t24Var3.getClass();
                t24Var3.o(hn4Var2 != null ? ((Number) hn4Var2.getValue()).floatValue() : 0.0f);
                t24Var3.p(((Number) hn4Var.getValue()).floatValue());
                t24Var3.q(((Number) hn4Var.getValue()).floatValue());
                return t45Var;
        }
    }
}
