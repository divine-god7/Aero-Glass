package defpackage;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.os.Handler;
import android.provider.Settings;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class yy3 extends ContentObserver {
    public final /* synthetic */ yv3 a;
    public final /* synthetic */ ContentResolver b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yy3(yv3 yv3Var, ContentResolver contentResolver, Handler handler) {
        super(handler);
        this.a = yv3Var;
        this.b = contentResolver;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        t11 t11Var = zy3.a;
        this.a.setValue(Boolean.valueOf(Settings.Global.getFloat(this.b, "animator_duration_scale", 1.0f) == 0.0f));
    }
}
