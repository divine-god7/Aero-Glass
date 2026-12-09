package defpackage;

import java.util.Objects;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class w46 extends a76 {
    public final /* synthetic */ byte s;
    public final /* synthetic */ String t;
    public final /* synthetic */ a86 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w46(a86 a86Var, String str, byte b) {
        super(a86Var, true);
        this.s = b;
        switch (b) {
            case 1:
                this.t = str;
                Objects.requireNonNull(a86Var);
                this.u = a86Var;
                super(a86Var, true);
                break;
            default:
                this.t = str;
                Objects.requireNonNull(a86Var);
                this.u = a86Var;
                break;
        }
    }

    @Override // defpackage.a76
    public final void a() {
        switch (this.s) {
            case u42.s /* 0 */:
                u16 u16Var = this.u.f;
                o35.t(u16Var);
                u16Var.beginAdUnitExposure(this.t, this.p);
                break;
            default:
                u16 u16Var2 = this.u.f;
                o35.t(u16Var2);
                u16Var2.endAdUnitExposure(this.t, this.p);
                break;
        }
    }
}
