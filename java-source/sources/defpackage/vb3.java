package defpackage;

import android.app.PendingIntent;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class vb3 {
    public final Bundle a;
    public IconCompat b;
    public final boolean c;
    public final int d;
    public final CharSequence e;
    public final PendingIntent f;

    public vb3(int i, CharSequence charSequence, PendingIntent pendingIntent) {
        IconCompat a = i == 0 ? null : IconCompat.a(i);
        Bundle bundle = new Bundle();
        this.c = true;
        this.b = a;
        if (a != null) {
            int i2 = a.a;
            if ((i2 == -1 ? ((Icon) a.b).getType() : i2) == 2) {
                this.d = a.b();
            }
        }
        this.e = wb3.b(charSequence);
        this.f = pendingIntent;
        this.a = bundle;
        this.c = true;
    }
}
