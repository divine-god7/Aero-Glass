package defpackage;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraManager;
import com.siddastic.launcher.lock.LockScreenActivity;
import java.util.HashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class r8 extends CameraManager.TorchCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ r8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.hardware.camera2.CameraManager.TorchCallback
    public final void onTorchModeChanged(String str, boolean z) {
        byte b = this.a;
        Object obj = this.b;
        str.getClass();
        switch (b) {
            case u42.s /* 0 */:
                s8 s8Var = (s8) obj;
                if (str.equals((String) s8Var.d.getValue())) {
                    s8Var.e = z;
                    if (s8Var.g) {
                        s8Var.g = false;
                        boolean z2 = !z;
                        try {
                            CameraManager cameraManager = (CameraManager) s8Var.c.getValue();
                            if (cameraManager != null) {
                                cameraManager.setTorchMode(str, z2);
                                break;
                            }
                        } catch (CameraAccessException | IllegalArgumentException unused) {
                            return;
                        }
                    }
                }
                break;
            case 1:
                dc dcVar = (dc) obj;
                if (str.equals(av6.t.o(dcVar.a))) {
                    dcVar.j = z;
                    dcVar.b();
                    break;
                }
                break;
            default:
                LockScreenActivity lockScreenActivity = (LockScreenActivity) obj;
                HashMap hashMap = lockScreenActivity.t0;
                hashMap.put(str, Boolean.valueOf(z));
                String str2 = lockScreenActivity.u0;
                if (str2 != null) {
                    Boolean bool = (Boolean) hashMap.get(str2);
                    lockScreenActivity.s0.setValue(Boolean.valueOf(bool != null ? bool.booleanValue() : false));
                    break;
                }
                break;
        }
    }
}
