package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class y41 extends xv6 implements Serializable {
    public static final y41 q;
    public static final y41 r;
    public final /* synthetic */ byte p;

    static {
        boolean z = false;
        q = new y41((byte) 0, z);
        r = new y41((byte) 1, z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y41(byte b, boolean z) {
        super(z);
        this.p = b;
    }

    @Override // defpackage.xv6
    public final boolean a(Object obj, Object obj2) {
        switch (this.p) {
            case u42.s /* 0 */:
                return obj.equals(obj2);
            default:
                return false;
        }
    }

    @Override // defpackage.xv6
    public final int b(Object obj) {
        switch (this.p) {
            case u42.s /* 0 */:
                return obj.hashCode();
            default:
                return System.identityHashCode(obj);
        }
    }
}
