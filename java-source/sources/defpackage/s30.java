package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class s30 implements t30 {
    public final /* synthetic */ byte o;
    public final Object p;

    public /* synthetic */ s30(Object obj, byte b) {
        this.o = b;
        this.p = obj;
    }

    @Override // defpackage.t30
    public final void b(Throwable th) {
        byte b = this.o;
        Object obj = this.p;
        switch (b) {
            case u42.s /* 0 */:
                ((bg1) obj).k(th);
                break;
            default:
                ((gx0) obj).a();
                break;
        }
    }

    public final String toString() {
        byte b = this.o;
        Object obj = this.p;
        switch (b) {
            case u42.s /* 0 */:
                return "CancelHandler.UserSupplied[" + ((bg1) obj).getClass().getSimpleName() + '@' + kp0.G(this) + ']';
            default:
                return "DisposeOnCancel[" + ((gx0) obj) + ']';
        }
    }
}
