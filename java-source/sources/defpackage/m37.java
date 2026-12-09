package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class m37 {
    public static z90 a(String str, String str2) {
        xu xuVar = new xu(str, str2);
        y90 b = z90.b(xu.class);
        b.e = true;
        b.f = new yc(xuVar, (byte) 2);
        return b.b();
    }

    public static z90 b(String str, jp jpVar) {
        y90 b = z90.b(xu.class);
        b.e = true;
        b.a(yu0.b(Context.class));
        b.f = new qa0(str, jpVar, (byte) 1);
        return b.b();
    }
}
