package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class mc4 implements ax3 {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ mc4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public static mc4 a(Object obj) {
        if (obj != null) {
            return new mc4(obj, (byte) 2);
        }
        kp.t("instance cannot be null");
        return null;
    }

    @Override // defpackage.cx3
    public final Object get() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case u42.s /* 0 */:
                return new lc4((vc4) ((ax3) obj).get());
            case 1:
                return new ed4((og4) ((ax3) obj).get());
            default:
                return obj;
        }
    }
}
