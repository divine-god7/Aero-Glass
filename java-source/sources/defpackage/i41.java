package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class i41 extends td2 implements bg1 {
    public final /* synthetic */ byte p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i41(Object obj, Object obj2, Object obj3, byte b) {
        super(1);
        this.p = b;
        this.q = obj;
        this.r = obj2;
        this.s = obj3;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.p;
        float f = 1.0f;
        Object obj2 = this.s;
        Object obj3 = this.r;
        Object obj4 = this.q;
        switch (b) {
            case u42.s /* 0 */:
                int ordinal = ((d41) obj).ordinal();
                if (ordinal == 0) {
                    d61 d61Var = ((t41) obj4).a.a;
                    if (d61Var != null) {
                        f = d61Var.a;
                    }
                } else if (ordinal != 1) {
                    if (ordinal != 2) {
                        g24.c();
                        return null;
                    }
                    d61 d61Var2 = ((u51) obj3).a.a;
                    f = d61Var2 != null ? d61Var2.a : ((dg4) obj2).f;
                }
                return Float.valueOf(f);
            case 1:
                int ordinal2 = ((d41) obj).ordinal();
                if (ordinal2 == 0) {
                    s64 s64Var = ((t41) obj4).a.d;
                    if (s64Var != null) {
                        f = s64Var.a;
                    }
                } else if (ordinal2 != 1) {
                    if (ordinal2 != 2) {
                        g24.c();
                        return null;
                    }
                    s64 s64Var2 = ((u51) obj3).a.d;
                    f = s64Var2 != null ? s64Var2.a : ((dg4) obj2).g;
                }
                return Float.valueOf(f);
            default:
                return new af((sj4) obj4, obj3, (mf) obj2, (byte) 0);
        }
    }
}
