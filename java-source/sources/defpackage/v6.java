package defpackage;

import android.content.res.Resources;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class v6 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Resources p;

    public /* synthetic */ v6(Resources resources, byte b) {
        this.o = b;
        this.p = resources;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        Resources resources = this.p;
        switch (b) {
            case u42.s /* 0 */:
                return Boolean.valueOf(d7.C((ya4) obj, resources));
            default:
                Long l = (Long) obj;
                l.longValue();
                return resources.getString(2131755181, l);
        }
    }
}
