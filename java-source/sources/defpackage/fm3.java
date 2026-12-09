package defpackage;

import java.util.function.Consumer;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class fm3 implements Consumer {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fm3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case u42.s /* 0 */:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                ((w83) obj2).setValue(bool);
                rp rpVar = gm3.a;
                gm3.b = bool;
                break;
            default:
                Boolean bool2 = (Boolean) obj;
                bool2.getClass();
                ((zd5) obj2).b.setValue(bool2);
                break;
        }
    }
}
