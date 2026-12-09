package defpackage;

import android.app.PictureInPictureUiState;
import android.os.Build;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class zx5 {
    public static ClassLoader a;
    public static Thread b;
    public static final ab0 c = new ab0(-111177316, false, new cb0((byte) 2));
    public static final ab0 d = new ab0(880444359, false, new fb0(1));
    public static final ab0 e = new ab0(386291930, false, new ce(15));

    public static av6 a(PictureInPictureUiState pictureInPictureUiState) {
        int i = Build.VERSION.SDK_INT;
        byte b2 = 22;
        if (i >= 35) {
            pictureInPictureUiState.isStashed();
            pictureInPictureUiState.isTransitioningToPip();
            return new av6(b2);
        }
        if (i < 31) {
            return new av6(b2);
        }
        pictureInPictureUiState.isStashed();
        return new av6(b2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x00b0, code lost:
    
        if (r2 == null) goto L48;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized java.lang.ClassLoader b() {
        /*
            Method dump skipped, instructions count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zx5.b():java.lang.ClassLoader");
    }
}
