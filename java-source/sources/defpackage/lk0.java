package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class lk0 implements dx3 {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ lk0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.cx3
    public final Object get() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case u42.s /* 0 */:
                return new ki0((Context) ((lk0) obj).b, new av1((byte) 26), new av6((byte) 25), (byte) 8);
            default:
                return obj;
        }
    }
}
