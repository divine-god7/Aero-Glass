package defpackage;

import android.net.Uri;
import android.os.Bundle;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class sn6 implements Runnable {
    public final /* synthetic */ byte o = 0;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object t;

    public sn6(mr6 mr6Var, AtomicReference atomicReference, String str, String str2, boolean z) {
        this.s = atomicReference;
        this.p = str;
        this.q = str2;
        this.r = z;
        Objects.requireNonNull(mr6Var);
        this.t = mr6Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0114 A[Catch: RuntimeException -> 0x00f0, TRY_ENTER, TRY_LEAVE, TryCatch #1 {RuntimeException -> 0x00f0, blocks: (B:23:0x006b, B:29:0x0114, B:32:0x0121, B:35:0x012c, B:37:0x0132, B:38:0x0150, B:40:0x015c, B:42:0x016a, B:43:0x016e, B:44:0x01af, B:46:0x01b5, B:49:0x01cc, B:51:0x01d7, B:53:0x01e8, B:55:0x01f6, B:56:0x01fa, B:57:0x0248, B:59:0x0204, B:61:0x0218, B:63:0x0229, B:65:0x025b, B:67:0x0265, B:69:0x026d, B:71:0x0275, B:73:0x027d, B:75:0x0285, B:77:0x028d, B:79:0x0293, B:82:0x02a5, B:86:0x0175, B:88:0x0185, B:90:0x0193, B:92:0x0199, B:94:0x0099, B:97:0x00e1, B:98:0x00a0, B:100:0x00a6, B:102:0x00ae, B:104:0x00b4, B:106:0x00ba, B:108:0x00c0, B:110:0x00c8, B:112:0x00d0, B:114:0x00d8, B:117:0x00f3, B:119:0x0103), top: B:22:0x006b }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01b5 A[Catch: RuntimeException -> 0x00f0, TryCatch #1 {RuntimeException -> 0x00f0, blocks: (B:23:0x006b, B:29:0x0114, B:32:0x0121, B:35:0x012c, B:37:0x0132, B:38:0x0150, B:40:0x015c, B:42:0x016a, B:43:0x016e, B:44:0x01af, B:46:0x01b5, B:49:0x01cc, B:51:0x01d7, B:53:0x01e8, B:55:0x01f6, B:56:0x01fa, B:57:0x0248, B:59:0x0204, B:61:0x0218, B:63:0x0229, B:65:0x025b, B:67:0x0265, B:69:0x026d, B:71:0x0275, B:73:0x027d, B:75:0x0285, B:77:0x028d, B:79:0x0293, B:82:0x02a5, B:86:0x0175, B:88:0x0185, B:90:0x0193, B:92:0x0199, B:94:0x0099, B:97:0x00e1, B:98:0x00a0, B:100:0x00a6, B:102:0x00ae, B:104:0x00b4, B:106:0x00ba, B:108:0x00c0, B:110:0x00c8, B:112:0x00d0, B:114:0x00d8, B:117:0x00f3, B:119:0x0103), top: B:22:0x006b }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01a9  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 802
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sn6.run():void");
    }

    public sn6(x76 x76Var, boolean z, Uri uri, String str, String str2) {
        this.r = z;
        this.s = uri;
        this.p = str;
        this.q = str2;
        this.t = x76Var;
    }

    public sn6(AppMeasurementDynamiteService appMeasurementDynamiteService, c26 c26Var, String str, String str2, boolean z) {
        this.s = c26Var;
        this.p = str;
        this.q = str2;
        this.r = z;
        this.t = appMeasurementDynamiteService;
    }

    public sn6(hv6 hv6Var, k57 k57Var, boolean z, rx5 rx5Var, Bundle bundle) {
        this.s = k57Var;
        this.r = z;
        this.p = rx5Var;
        this.q = bundle;
        Objects.requireNonNull(hv6Var);
        this.t = hv6Var;
    }
}
