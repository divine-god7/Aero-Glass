package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class k76 extends a76 {
    public final /* synthetic */ byte s;
    public final /* synthetic */ s36 t;
    public final /* synthetic */ x76 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k76(x76 x76Var, s36 s36Var, byte b) {
        super((a86) x76Var.p, true);
        this.s = b;
        switch (b) {
            case 1:
                this.t = s36Var;
                this.u = x76Var;
                super((a86) x76Var.p, true);
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                this.t = s36Var;
                this.u = x76Var;
                super((a86) x76Var.p, true);
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                this.t = s36Var;
                this.u = x76Var;
                super((a86) x76Var.p, true);
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                this.t = s36Var;
                this.u = x76Var;
                super((a86) x76Var.p, true);
                break;
            default:
                this.t = s36Var;
                this.u = x76Var;
                break;
        }
    }

    @Override // defpackage.a76
    public final void a() {
        switch (this.s) {
            case u42.s /* 0 */:
                u16 u16Var = ((a86) this.u.p).f;
                o35.t(u16Var);
                u16Var.onActivityStartedByScionActivityInfo(this.t, this.p);
                break;
            case 1:
                u16 u16Var2 = ((a86) this.u.p).f;
                o35.t(u16Var2);
                u16Var2.onActivityResumedByScionActivityInfo(this.t, this.p);
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                u16 u16Var3 = ((a86) this.u.p).f;
                o35.t(u16Var3);
                u16Var3.onActivityPausedByScionActivityInfo(this.t, this.p);
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                u16 u16Var4 = ((a86) this.u.p).f;
                o35.t(u16Var4);
                u16Var4.onActivityStoppedByScionActivityInfo(this.t, this.p);
                break;
            default:
                u16 u16Var5 = ((a86) this.u.p).f;
                o35.t(u16Var5);
                u16Var5.onActivityDestroyedByScionActivityInfo(this.t, this.p);
                break;
        }
    }
}
