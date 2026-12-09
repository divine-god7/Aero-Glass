package defpackage;

import android.content.Context;
import java.io.File;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class g42 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Context p;

    public /* synthetic */ g42(Context context, byte b) {
        this.o = b;
        this.p = context;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        Context context = this.p;
        switch (b) {
            case u42.s /* 0 */:
                return new File(context.getCacheDir(), "icons");
            case 1:
                return ux5.q(context, "launcher_settings.preferences_pb");
            default:
                return new File(context.getCacheDir(), "weather");
        }
    }
}
