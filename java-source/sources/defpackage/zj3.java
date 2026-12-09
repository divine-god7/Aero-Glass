package defpackage;

import android.content.pm.LauncherApps;
import android.os.UserHandle;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class zj3 extends LauncherApps.Callback {
    public final e9 a;

    public zj3(e9 e9Var) {
        this.a = e9Var;
    }

    @Override // android.content.pm.LauncherApps.Callback
    public final void onPackageAdded(String str, UserHandle userHandle) {
        str.getClass();
        userHandle.getClass();
        this.a.a();
    }

    @Override // android.content.pm.LauncherApps.Callback
    public final void onPackageChanged(String str, UserHandle userHandle) {
        str.getClass();
        userHandle.getClass();
        this.a.a();
    }

    @Override // android.content.pm.LauncherApps.Callback
    public final void onPackageLoadingProgressChanged(String str, UserHandle userHandle, float f) {
        str.getClass();
        userHandle.getClass();
        this.a.a();
    }

    @Override // android.content.pm.LauncherApps.Callback
    public final void onPackageRemoved(String str, UserHandle userHandle) {
        str.getClass();
        userHandle.getClass();
        this.a.a();
    }

    @Override // android.content.pm.LauncherApps.Callback
    public final void onPackagesAvailable(String[] strArr, UserHandle userHandle, boolean z) {
        strArr.getClass();
        userHandle.getClass();
        this.a.a();
    }

    @Override // android.content.pm.LauncherApps.Callback
    public final void onPackagesSuspended(String[] strArr, UserHandle userHandle) {
        strArr.getClass();
        userHandle.getClass();
        this.a.a();
    }

    @Override // android.content.pm.LauncherApps.Callback
    public final void onPackagesUnavailable(String[] strArr, UserHandle userHandle, boolean z) {
        strArr.getClass();
        userHandle.getClass();
        this.a.a();
    }

    @Override // android.content.pm.LauncherApps.Callback
    public final void onPackagesUnsuspended(String[] strArr, UserHandle userHandle) {
        strArr.getClass();
        userHandle.getClass();
        this.a.a();
    }
}
