package defpackage;

import android.content.SharedPreferences;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class kg6 {
    public final String a;
    public final boolean b;
    public boolean c;
    public boolean d;
    public final /* synthetic */ zg6 e;

    public kg6(zg6 zg6Var, String str, boolean z) {
        this.e = zg6Var;
        o35.q(str);
        this.a = str;
        this.b = z;
    }

    public final void a(boolean z) {
        SharedPreferences.Editor edit = this.e.W().edit();
        edit.putBoolean(this.a, z);
        edit.apply();
        this.d = z;
    }
}
