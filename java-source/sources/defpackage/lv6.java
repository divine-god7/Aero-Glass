package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class lv6 extends rt5 {
    public final /* synthetic */ byte q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lv6(String str, byte b) {
        super(str);
        this.q = b;
    }

    @Override // defpackage.rt5
    public final iw5 c(m40 m40Var, List list) {
        byte b = this.q;
        zw5 zw5Var = iw5.f;
        switch (b) {
            case u42.s /* 0 */:
                return zw5Var;
            case 1:
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return this;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return new ys5(Double.valueOf(0.0d));
            default:
                return zw5Var;
        }
    }
}
