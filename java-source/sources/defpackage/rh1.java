package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class rh1 implements e43 {
    public static final rh1 b = new rh1(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ rh1(byte b2) {
        this.a = b2;
    }

    @Override // defpackage.e43
    public final vx3 a(Class cls) {
        switch (this.a) {
            case u42.s /* 0 */:
                if (!uh1.class.isAssignableFrom(cls)) {
                    kp.q("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (vx3) uh1.d(cls.asSubclass(uh1.class)).c(3);
                } catch (Exception e) {
                    throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // defpackage.e43
    public final boolean b(Class cls) {
        switch (this.a) {
            case u42.s /* 0 */:
                return uh1.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
