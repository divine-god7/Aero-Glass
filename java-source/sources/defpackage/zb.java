package defpackage;

import android.hardware.camera2.CameraAccessException;
import com.google.firebase.analytics.FirebaseAnalytics;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class zb implements Runnable {
    public final /* synthetic */ byte o;
    public final /* synthetic */ boolean p;
    public final /* synthetic */ Object q;

    public /* synthetic */ zb(Object obj, boolean z, byte b) {
        this.o = b;
        this.q = obj;
        this.p = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.o;
        boolean z = this.p;
        Object obj = this.q;
        switch (b) {
            case u42.s /* 0 */:
                dc dcVar = (dc) obj;
                String o = av6.t.o(dcVar.a);
                if (o != null) {
                    try {
                        dcVar.f.setTorchMode(o, z);
                        break;
                    } catch (CameraAccessException | IllegalArgumentException unused) {
                        return;
                    }
                }
                break;
            default:
                l91 l91Var = (l91) obj;
                try {
                    FirebaseAnalytics firebaseAnalytics = (FirebaseAnalytics) l91Var.d.getValue();
                    if (firebaseAnalytics != null) {
                        a86 a86Var = firebaseAnalytics.a;
                        Boolean valueOf = Boolean.valueOf(z);
                        a86Var.getClass();
                        a86Var.a(new a46(a86Var, valueOf));
                    }
                } catch (RuntimeException unused2) {
                }
                try {
                    o81 o81Var = (o81) l91Var.e.getValue();
                    if (o81Var != null) {
                        o81Var.a(z ? null : Boolean.FALSE);
                        break;
                    }
                } catch (RuntimeException unused3) {
                    return;
                }
                break;
        }
    }
}
