package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class t11 extends ww3 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t11(zf1 zf1Var, byte b) {
        super(zf1Var);
        this.b = b;
    }

    @Override // defpackage.ww3
    public final yw3 a(Object obj) {
        switch (this.b) {
            case u42.s /* 0 */:
                return new yw3(this, obj, obj == null, o63.y, null, true);
            default:
                return new yw3(this, obj, obj == null, null, null, false);
        }
    }
}
