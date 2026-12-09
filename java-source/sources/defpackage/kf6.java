package defpackage;

import android.os.Bundle;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class kf6 {
    public final String a;
    public final String b;
    public final long c;
    public final long d;
    public final Bundle e;

    public kf6(long j, long j2, Bundle bundle, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.e = bundle;
        this.c = j;
        this.d = j2;
    }

    public static kf6 a(ey5 ey5Var) {
        String str = ey5Var.o;
        String str2 = ey5Var.q;
        return new kf6(ey5Var.r, ey5Var.s, ey5Var.p.f(), str, str2);
    }

    public final ey5 b() {
        rx5 rx5Var = new rx5(new Bundle(this.e));
        return new ey5(this.a, rx5Var, this.b, this.c, this.d);
    }

    public final String toString() {
        String obj = this.e.toString();
        String str = this.b;
        int length = String.valueOf(str).length();
        String str2 = this.a;
        StringBuilder sb = new StringBuilder(length + 13 + String.valueOf(str2).length() + 8 + obj.length());
        ru3.y(sb, "origin=", str, ",name=", str2);
        return ru3.q(sb, ",params=", obj);
    }
}
