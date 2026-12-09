package defpackage;

import android.content.Intent;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class qd5 implements ud5 {
    public final Intent a;

    public qd5(Intent intent) {
        intent.getClass();
        this.a = intent;
    }

    public final Intent a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof qd5) && x92.j(this.a, ((qd5) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "AskToBind(request=" + this.a + ")";
    }
}
