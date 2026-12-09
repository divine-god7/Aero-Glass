package com.pairip.application;

import android.content.Context;
import com.pairip.licensecheck.LicenseClient;
import com.siddastic.launcher.LauncherApplication;

/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public class Application extends LauncherApplication {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.siddastic.launcher.LauncherApplication, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        LicenseClient.checkLicense(context);
        super.attachBaseContext(context);
    }
}
