package defpackage;

import android.graphics.Bitmap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class zb3 {
    public final String a;
    public final String b;
    public final String c;
    public final boolean d;
    public final Bitmap e;
    public final long f;
    public final long g;
    public final long h;
    public final float i;
    public final boolean j;
    public final Boolean k;
    public final u04 l;
    public final Bitmap m;
    public final Bitmap n;

    public zb3(String str, String str2, String str3, boolean z, Bitmap bitmap, long j, long j2, long j3, float f, boolean z2, Boolean bool, u04 u04Var, Bitmap bitmap2, Bitmap bitmap3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = z;
        this.e = bitmap;
        this.f = j;
        this.g = j2;
        this.h = j3;
        this.i = f;
        this.j = z2;
        this.k = bool;
        this.l = u04Var;
        this.m = bitmap2;
        this.n = bitmap3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zb3)) {
            return false;
        }
        zb3 zb3Var = (zb3) obj;
        return this.a.equals(zb3Var.a) && x92.j(this.b, zb3Var.b) && this.c.equals(zb3Var.c) && this.d == zb3Var.d && x92.j(this.e, zb3Var.e) && this.f == zb3Var.f && this.g == zb3Var.g && this.h == zb3Var.h && Float.compare(this.i, zb3Var.i) == 0 && this.j == zb3Var.j && x92.j(this.k, zb3Var.k) && this.l == zb3Var.l && x92.j(this.m, zb3Var.m) && x92.j(this.n, zb3Var.n);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.b;
        int c = yk2.c(nt4.a((hashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.c), 31, this.d);
        Bitmap bitmap = this.e;
        int c2 = yk2.c(ge.c(this.i, yk2.b(yk2.b(yk2.b((c + (bitmap == null ? 0 : bitmap.hashCode())) * 31, 31, this.f), 31, this.g), 31, this.h), 31), 31, this.j);
        Boolean bool = this.k;
        int hashCode2 = (c2 + (bool == null ? 0 : bool.hashCode())) * 31;
        u04 u04Var = this.l;
        int hashCode3 = (hashCode2 + (u04Var == null ? 0 : u04Var.hashCode())) * 31;
        Bitmap bitmap2 = this.m;
        int hashCode4 = (hashCode3 + (bitmap2 == null ? 0 : bitmap2.hashCode())) * 31;
        Bitmap bitmap3 = this.n;
        return hashCode4 + (bitmap3 != null ? bitmap3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder t = ru3.t("NowPlaying(title=", this.a, ", artist=", this.b, ", packageName=");
        t.append(this.c);
        t.append(", playing=");
        t.append(this.d);
        t.append(", art=");
        t.append(this.e);
        t.append(", durationMs=");
        t.append(this.f);
        t.append(", positionMs=");
        t.append(this.g);
        t.append(", updatedAt=");
        t.append(this.h);
        t.append(", speed=");
        t.append(this.i);
        t.append(", seekable=");
        t.append(this.j);
        t.append(", shuffle=");
        t.append(this.k);
        t.append(", repeat=");
        t.append(this.l);
        t.append(", previousArt=");
        t.append(this.m);
        t.append(", nextArt=");
        t.append(this.n);
        t.append(")");
        return t.toString();
    }
}
