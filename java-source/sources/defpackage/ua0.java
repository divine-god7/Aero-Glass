package defpackage;

import com.google.firebase.components.ComponentRegistrar;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ua0 implements zw3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ua0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.zw3
    public final Object get() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case u42.s /* 0 */:
                return (ComponentRegistrar) obj;
            default:
                return new y42((n81) obj);
        }
    }
}
