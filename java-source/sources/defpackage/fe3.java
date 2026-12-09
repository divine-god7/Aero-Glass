package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class fe3 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ ai1 p;
    public final /* synthetic */ ym4 q;
    public final /* synthetic */ ai0 r;

    public /* synthetic */ fe3(ai1 ai1Var, ym4 ym4Var, ai0 ai0Var, byte b) {
        this.o = b;
        this.p = ai1Var;
        this.q = ym4Var;
        this.r = ai0Var;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        ai0 ai0Var = this.r;
        ym4 ym4Var = this.q;
        ai1 ai1Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                ai1Var.b(((Number) ym4Var.i.d()).floatValue(), ai0Var, false);
                break;
            case 1:
                ai1Var.b(((Number) ym4Var.i.d()).floatValue(), ai0Var, false);
                break;
            default:
                ai1Var.b(((Number) ym4Var.i.d()).floatValue(), ai0Var, true);
                break;
        }
        return Boolean.TRUE;
    }
}
