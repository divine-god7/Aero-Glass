package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class io5 extends ur5 {
    public final /* synthetic */ byte p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ io5(byte b) {
        super((byte) 3);
        this.p = b;
    }

    @Override // defpackage.ur5
    public final /* synthetic */ Object l() {
        switch (this.p) {
            case u42.s /* 0 */:
                return new jo5();
            case 1:
                return new lo5();
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return new w77();
            default:
                return new y77();
        }
    }
}
