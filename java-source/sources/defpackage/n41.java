package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class n41 extends td2 implements bg1 {
    public final /* synthetic */ byte p;
    public final /* synthetic */ bg1 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n41(bg1 bg1Var, byte b) {
        super(1);
        this.p = b;
        this.q = bg1Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.p;
        bg1 bg1Var = this.q;
        switch (b) {
            case u42.s /* 0 */:
                return new t82(((Number) bg1Var.k(Integer.valueOf((int) (((b92) obj).a >> 32)))).intValue() << 32);
            case 1:
                return new t82(((Number) bg1Var.k(Integer.valueOf((int) (((b92) obj).a & 4294967295L)))).intValue() & 4294967295L);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return new t82(((Number) bg1Var.k(Integer.valueOf((int) (((b92) obj).a >> 32)))).intValue() << 32);
            default:
                return new t82(((Number) bg1Var.k(Integer.valueOf((int) (((b92) obj).a & 4294967295L)))).intValue() & 4294967295L);
        }
    }
}
