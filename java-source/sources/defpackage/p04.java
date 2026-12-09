package defpackage;

import android.net.Uri;
import java.net.URL;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class p04 {
    public final wo a;
    public final rh0 b;

    public p04(wo woVar, rh0 rh0Var) {
        woVar.getClass();
        rh0Var.getClass();
        this.a = woVar;
        this.b = rh0Var;
    }

    public final URL a() {
        Uri.Builder appendPath = new Uri.Builder().scheme("https").authority("firebase-settings.crashlytics.com").appendPath("spi").appendPath("v2").appendPath("platforms").appendPath("android").appendPath("gmp");
        wo woVar = this.a;
        Uri.Builder appendPath2 = appendPath.appendPath(woVar.a).appendPath("settings");
        l5 l5Var = woVar.b;
        return new URL(appendPath2.appendQueryParameter("build_version", l5Var.c).appendQueryParameter("display_version", l5Var.b).build().toString());
    }
}
