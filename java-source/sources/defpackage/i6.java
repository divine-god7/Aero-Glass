package defpackage;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.view.Display;
import android.view.View;
import android.view.contentcapture.ContentCaptureSession;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class i6 extends ah1 implements zf1 {
    public final /* synthetic */ byte v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i6(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.v = b;
    }

    @Override // defpackage.zf1
    public final Object a() {
        boolean l1;
        byte b = this.v;
        Object obj = this.p;
        switch (b) {
            case u42.s /* 0 */:
                View view = (View) obj;
                if (Build.VERSION.SDK_INT >= 30) {
                    g2.d(view);
                }
                ContentCaptureSession contentCaptureSession = view.getContentCaptureSession();
                if (contentCaptureSession == null) {
                    return null;
                }
                return q72.J(contentCaptureSession, view);
            case 1:
                l1 = ((fd1) obj).J.l1(7);
                return Boolean.valueOf(l1);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                c44 c44Var = (c44) obj;
                me0 me0Var = c44Var.a;
                if (me0Var == null) {
                    x92.g0("coroutineScope");
                    throw null;
                }
                n63.l(me0Var, null);
                c44Var.d();
                f33 f33Var = c44Var.e;
                if (f33Var == null) {
                    x92.g0("connectionManager");
                    throw null;
                }
                ((zc0) f33Var.f).close();
                hq4 hq4Var = (hq4) f33Var.g;
                if (hq4Var != null) {
                    hq4Var.close();
                }
                return t45.a;
            default:
                Context context = (Context) obj;
                context.getClass();
                Object systemService = context.getSystemService((Class<Object>) DisplayManager.class);
                if (systemService == null) {
                    kp.w("Required value was null.");
                    return null;
                }
                Display.Mode mode = ((DisplayManager) systemService).getDisplay(0).getMode();
                return new b92((Math.min(mode.getPhysicalWidth(), mode.getPhysicalHeight()) << 32) | (Math.max(mode.getPhysicalWidth(), mode.getPhysicalHeight()) & 4294967295L));
        }
    }
}
