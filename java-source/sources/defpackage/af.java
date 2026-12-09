package defpackage;

import android.view.WindowManager;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class af implements dx0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ af(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // defpackage.dx0
    public final void a() {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case u42.s /* 0 */:
                ((sj4) obj3).remove(obj2);
                ((mf) obj).c.k(obj2);
                break;
            case 1:
                ((er2) obj3).f((r4) obj2);
                ((hy4) obj).b();
                break;
            default:
                ((WindowManager) obj3).removeCrossWindowBlurEnabledListener((fm3) obj2);
                ((zd5) obj).b(0);
                break;
        }
    }
}
