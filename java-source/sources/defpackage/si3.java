package defpackage;

import android.content.Context;
import android.media.AudioManager;
import android.telephony.TelephonyManager;
import com.siddastic.launcher.overlay.OverlayService;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class si3 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ OverlayService p;

    public /* synthetic */ si3(OverlayService overlayService, byte b) {
        this.o = b;
        this.p = overlayService;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        OverlayService overlayService = this.p;
        switch (b) {
            case u42.s /* 0 */:
                aj3 aj3Var = OverlayService.R;
                overlayService.g().c(w85.q);
                return Boolean.TRUE;
            case 1:
                aj3 aj3Var2 = OverlayService.R;
                return Boolean.valueOf(overlayService.performGlobalAction(8));
            default:
                aj3 aj3Var3 = OverlayService.R;
                Context applicationContext = overlayService.getApplicationContext();
                AudioManager audioManager = (AudioManager) applicationContext.getSystemService(AudioManager.class);
                return new s85(audioManager == null ? null : new c23(audioManager, (TelephonyManager) applicationContext.getSystemService(TelephonyManager.class), (byte) 3), new ui3(overlayService, (byte) 4));
        }
    }
}
