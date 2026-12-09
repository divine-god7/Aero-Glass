package android.support.v4.media.session;

import android.media.session.MediaController;
import android.os.Bundle;
import defpackage.kp;
import defpackage.ru3;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class c extends b {
    public final MediaController.TransportControls a;

    public c(MediaController.TransportControls transportControls) {
        this.a = transportControls;
    }

    public final void a(String str, Bundle bundle) {
        if ((str.equals("android.support.v4.media.session.action.FOLLOW") || str.equals("android.support.v4.media.session.action.UNFOLLOW")) && !bundle.containsKey("android.support.v4.media.session.ARGUMENT_MEDIA_ATTRIBUTE")) {
            kp.q(ru3.o("An extra field android.support.v4.media.session.ARGUMENT_MEDIA_ATTRIBUTE is required for this action ", str, "."));
        } else {
            this.a.sendCustomAction(str, bundle);
        }
    }
}
