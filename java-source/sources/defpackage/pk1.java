package defpackage;

import java.util.Arrays;
import java.util.Locale;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class pk1 extends ah1 implements bg1 {
    public static final pk1 v = new pk1(1, zk1.class, "degrees", "degrees(F)Ljava/lang/String;", 1);

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        return String.format(Locale.ROOT, "%.0f°", Arrays.copyOf(new Object[]{Float.valueOf(((Number) obj).floatValue())}, 1));
    }
}
