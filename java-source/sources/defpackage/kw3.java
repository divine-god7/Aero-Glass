package defpackage;

import android.media.projection.MediaProjection;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class kw3 extends MediaProjection.Callback {
    public final /* synthetic */ sh a;

    public kw3(sh shVar) {
        this.a = shVar;
    }

    @Override // android.media.projection.MediaProjection.Callback
    public final void onStop() {
        ((vf3) this.a.c).a();
    }
}
