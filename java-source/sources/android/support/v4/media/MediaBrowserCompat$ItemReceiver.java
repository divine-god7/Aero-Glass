package android.support.v4.media;

import android.os.Bundle;
import android.os.Parcelable;
import defpackage.a43;
import defpackage.n24;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
class MediaBrowserCompat$ItemReceiver extends n24 {
    @Override // defpackage.n24
    public final void a(int i, Bundle bundle) {
        if (bundle != null) {
            bundle = a43.e(bundle);
        }
        if (i != 0) {
            throw null;
        }
        if (bundle == null) {
            throw null;
        }
        if (!bundle.containsKey("media_item")) {
            throw null;
        }
        Parcelable parcelable = bundle.getParcelable("media_item");
        if (parcelable != null && !(parcelable instanceof MediaBrowserCompat$MediaItem)) {
            throw null;
        }
        throw null;
    }
}
