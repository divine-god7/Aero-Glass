package defpackage;

import android.content.SharedPreferences;
import java.util.Objects;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class pg6 {
    public final String a;
    public final int b;
    public boolean c;
    public long d;
    public final /* synthetic */ zg6 e;

    public pg6(zg6 zg6Var, String str, long j) {
        Objects.requireNonNull(zg6Var);
        this.e = zg6Var;
        o35.q(str);
        this.a = str;
        this.b = (int) j;
    }

    public final long a() {
        if (!this.c) {
            this.c = true;
            this.d = this.e.W().getLong(this.a, this.b);
        }
        return this.d;
    }

    public final void b(long j) {
        SharedPreferences.Editor edit = this.e.W().edit();
        edit.putLong(this.a, j);
        edit.apply();
        this.d = j;
    }
}
