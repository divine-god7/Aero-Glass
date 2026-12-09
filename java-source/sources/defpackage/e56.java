package defpackage;

import java.util.Objects;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class e56 extends a76 {
    public final /* synthetic */ byte s;
    public final /* synthetic */ l16 t;
    public final /* synthetic */ a86 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e56(a86 a86Var, l16 l16Var, byte b) {
        super(a86Var, true);
        this.s = b;
        switch (b) {
            case 1:
                this.t = l16Var;
                Objects.requireNonNull(a86Var);
                this.u = a86Var;
                super(a86Var, true);
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                this.t = l16Var;
                Objects.requireNonNull(a86Var);
                this.u = a86Var;
                super(a86Var, true);
                break;
            default:
                this.t = l16Var;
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
                u16Var.getGmpAppId(this.t);
                break;
            case 1:
                u16 u16Var2 = this.u.f;
                o35.t(u16Var2);
                u16Var2.getCachedAppInstanceId(this.t);
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                u16 u16Var3 = this.u.f;
                o35.t(u16Var3);
                u16Var3.generateEventId(this.t);
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                u16 u16Var4 = this.u.f;
                o35.t(u16Var4);
                u16Var4.getCurrentScreenName(this.t);
                break;
            default:
                u16 u16Var5 = this.u.f;
                o35.t(u16Var5);
                u16Var5.getCurrentScreenClass(this.t);
                break;
        }
    }

    @Override // defpackage.a76
    public final void b() {
        byte b = this.s;
        l16 l16Var = this.t;
        switch (b) {
            case u42.s /* 0 */:
                l16Var.r(null);
                break;
            case 1:
                l16Var.r(null);
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                l16Var.r(null);
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                l16Var.r(null);
                break;
            default:
                l16Var.r(null);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e56(a86 a86Var, l16 l16Var, byte b, boolean z) {
        super(a86Var, true);
        this.s = b;
        this.t = l16Var;
        this.u = a86Var;
    }
}
