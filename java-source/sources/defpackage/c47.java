package defpackage;

import android.content.ComponentName;
import android.content.Intent;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class c47 {
    public static final Intent a(ComponentName componentName, boolean z) {
        boolean j = x92.j(componentName.getPackageName(), "com.android.camera");
        Intent component = new Intent((!z || j) ? "android.media.action.STILL_IMAGE_CAMERA" : "android.media.action.STILL_IMAGE_CAMERA_SECURE").setComponent(componentName);
        component.addFlags(268468224);
        if (z) {
            component.addFlags(8388608);
            component.putExtra("secure_camera", true);
            component.putExtra("com.android.systemui.camera_launch_source", "lockscreen_affordance");
            if (j) {
                component.putExtra("ShowCameraWhenLocked", true);
                component.putExtra("StartActivityWhenLocked", true);
            }
        }
        return component;
    }
}
