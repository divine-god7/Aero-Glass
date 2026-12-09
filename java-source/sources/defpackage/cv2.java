package defpackage;

import android.app.PendingIntent;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class cv2 {
    public final String a;
    public final String b;
    public final long c;
    public final String d;
    public final String e;
    public final long f;
    public final boolean g;
    public final PendingIntent h;
    public final boolean i;

    public cv2(String str, String str2, long j, String str3, String str4, long j2, boolean z, PendingIntent pendingIntent, boolean z2) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = str3;
        this.e = str4;
        this.f = j2;
        this.g = z;
        this.h = pendingIntent;
        this.i = z2;
    }

    public final String a() {
        return this.a;
    }

    public final long b() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cv2)) {
            return false;
        }
        cv2 cv2Var = (cv2) obj;
        return this.a.equals(cv2Var.a) && this.b.equals(cv2Var.b) && this.c == cv2Var.c && x92.j(this.d, cv2Var.d) && x92.j(this.e, cv2Var.e) && this.f == cv2Var.f && this.g == cv2Var.g && x92.j(this.h, cv2Var.h) && this.i == cv2Var.i;
    }

    public final int hashCode() {
        int b = yk2.b(nt4.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        String str = this.d;
        int hashCode = (b + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        int c = yk2.c(yk2.b((hashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.f), 31, this.g);
        PendingIntent pendingIntent = this.h;
        return Boolean.hashCode(this.i) + ((c + (pendingIntent != null ? pendingIntent.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder t = ru3.t("LockNotification(key=", this.a, ", packageName=", this.b, ", profileId=");
        t.append(this.c);
        t.append(", title=");
        t.append(this.d);
        t.append(", text=");
        t.append(this.e);
        t.append(", postedAt=");
        t.append(this.f);
        t.append(", private=");
        t.append(this.g);
        t.append(", open=");
        t.append(this.h);
        t.append(", clearable=");
        t.append(this.i);
        t.append(")");
        return t.toString();
    }
}
