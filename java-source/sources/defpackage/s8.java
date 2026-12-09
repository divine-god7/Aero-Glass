package defpackage;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class s8 {
    public final Context a;
    public final f74 b;
    public final gr4 c;
    public final gr4 d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final gr4 h;
    public final r8 i;

    public s8(Context context, f74 f74Var) {
        f74Var.getClass();
        this.a = context;
        this.b = f74Var;
        final byte b = 0;
        this.c = new gr4(new zf1(this) { // from class: q8
            public final /* synthetic */ s8 p;

            {
                this.p = this;
            }

            @Override // defpackage.zf1
            public final Object a() {
                String[] cameraIdList;
                CameraCharacteristics cameraCharacteristics;
                byte b2 = b;
                s8 s8Var = this.p;
                switch (b2) {
                    case u42.s /* 0 */:
                        return (CameraManager) s8Var.a.getSystemService(CameraManager.class);
                    default:
                        gr4 gr4Var = s8Var.c;
                        try {
                            CameraManager cameraManager = (CameraManager) gr4Var.getValue();
                            if (cameraManager != null && (cameraIdList = cameraManager.getCameraIdList()) != null) {
                                for (String str : cameraIdList) {
                                    CameraManager cameraManager2 = (CameraManager) gr4Var.getValue();
                                    if ((cameraManager2 == null || (cameraCharacteristics = cameraManager2.getCameraCharacteristics(str)) == null) ? false : x92.j(cameraCharacteristics.get(CameraCharacteristics.FLASH_INFO_AVAILABLE), Boolean.TRUE)) {
                                        return str;
                                    }
                                }
                            }
                        } catch (CameraAccessException | IllegalArgumentException unused) {
                        }
                        return null;
                }
            }
        });
        final byte b2 = 1;
        this.d = new gr4(new zf1(this) { // from class: q8
            public final /* synthetic */ s8 p;

            {
                this.p = this;
            }

            @Override // defpackage.zf1
            public final Object a() {
                String[] cameraIdList;
                CameraCharacteristics cameraCharacteristics;
                byte b22 = b2;
                s8 s8Var = this.p;
                switch (b22) {
                    case u42.s /* 0 */:
                        return (CameraManager) s8Var.a.getSystemService(CameraManager.class);
                    default:
                        gr4 gr4Var = s8Var.c;
                        try {
                            CameraManager cameraManager = (CameraManager) gr4Var.getValue();
                            if (cameraManager != null && (cameraIdList = cameraManager.getCameraIdList()) != null) {
                                for (String str : cameraIdList) {
                                    CameraManager cameraManager2 = (CameraManager) gr4Var.getValue();
                                    if ((cameraManager2 == null || (cameraCharacteristics = cameraManager2.getCameraCharacteristics(str)) == null) ? false : x92.j(cameraCharacteristics.get(CameraCharacteristics.FLASH_INFO_AVAILABLE), Boolean.TRUE)) {
                                        return str;
                                    }
                                }
                            }
                        } catch (CameraAccessException | IllegalArgumentException unused) {
                        }
                        return null;
                }
            }
        });
        this.h = new gr4(new f5((byte) 1));
        this.i = new r8(this, (byte) 0);
    }
}
