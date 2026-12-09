package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class u12 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ r12 p;

    public /* synthetic */ u12(r12 r12Var, byte b) {
        this.o = b;
        this.p = r12Var;
    }

    @Override // defpackage.zf1
    public final Object a() {
        t82 t82Var;
        byte b = this.o;
        r12 r12Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                b92 b92Var = (b92) r12Var.a.getValue();
                long j = b92Var.a;
                return b92Var;
            default:
                qt2 b2 = r12Var.b();
                if (r12Var.b() == null || ((qt2) r12Var.f.getValue()) != null) {
                    t82Var = null;
                } else {
                    t82Var = new t82((b33.W(Float.intBitsToFloat((int) (r12Var.c() >> 32))) << 32) | (b33.W(Float.intBitsToFloat((int) (r12Var.c() & 4294967295L))) & 4294967295L));
                }
                if (b2 == null || t82Var == null) {
                    return null;
                }
                String str = b2.a.a;
                long j2 = t82Var.a;
                aa5 aa5Var = b2.c;
                return new h11(str, j2, aa5Var.b, aa5Var.a);
        }
    }
}
