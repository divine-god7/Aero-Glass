package androidx.profileinstaller;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import defpackage.e72;
import defpackage.za6;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public class ProfileInstallerInitializer implements e72 {
    @Override // defpackage.e72
    public final List a() {
        return Collections.EMPTY_LIST;
    }

    @Override // defpackage.e72
    public final Object b(Context context) {
        final Context applicationContext = context.getApplicationContext();
        Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback(this) { // from class: dw3
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                Handler createAsync = Handler.createAsync(Looper.getMainLooper());
                int nextInt = new Random().nextInt(Math.max(1000, 1));
                createAsync.postDelayed(new ew3(applicationContext, (byte) 0), nextInt + 5000);
            }
        });
        return new za6((byte) 19);
    }
}
