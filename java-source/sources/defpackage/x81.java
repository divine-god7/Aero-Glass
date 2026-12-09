package defpackage;

import android.content.Context;
import android.text.TextUtils;
import java.util.Objects;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class x81 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;

    public x81(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        int i = jo4.a;
        o35.z("ApplicationId must be set.", true ^ (str == null || str.trim().isEmpty()));
        this.b = str;
        this.a = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
    }

    public static x81 a(Context context) {
        c23 c23Var = new c23(context, (byte) 21);
        String n = c23Var.n("google_app_id");
        if (TextUtils.isEmpty(n)) {
            return null;
        }
        return new x81(n, c23Var.n("google_api_key"), c23Var.n("firebase_database_url"), c23Var.n("ga_trackingId"), c23Var.n("gcm_defaultSenderId"), c23Var.n("google_storage_bucket"), c23Var.n("recaptcha_site_key"), c23Var.n("project_id"));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof x81)) {
            return false;
        }
        x81 x81Var = (x81) obj;
        return Objects.equals(this.b, x81Var.b) && Objects.equals(this.a, x81Var.a) && Objects.equals(this.c, x81Var.c) && Objects.equals(this.d, x81Var.d) && Objects.equals(this.e, x81Var.e) && Objects.equals(this.f, x81Var.f) && Objects.equals(this.g, x81Var.g) && Objects.equals(this.h, x81Var.h);
    }

    public final int hashCode() {
        return Objects.hash(this.b, this.a, this.c, this.d, this.e, this.f, this.g, this.h);
    }

    public final String toString() {
        q72 q72Var = new q72(this);
        q72Var.e(this.b, "applicationId");
        q72Var.e(this.a, "apiKey");
        q72Var.e(this.c, "databaseUrl");
        q72Var.e(this.e, "gcmSenderId");
        q72Var.e(this.f, "storageBucket");
        q72Var.e(this.g, "recaptchaSiteKey");
        q72Var.e(this.h, "projectId");
        return q72Var.toString();
    }
}
