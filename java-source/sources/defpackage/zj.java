package defpackage;

import android.hardware.biometrics.BiometricPrompt;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class zj extends BiometricPrompt.AuthenticationCallback {
    public final /* synthetic */ zf1 a;

    public zj(zf1 zf1Var) {
        this.a = zf1Var;
    }

    @Override // android.hardware.biometrics.BiometricPrompt.AuthenticationCallback
    public final void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        this.a.a();
    }
}
