package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class m26 {
    public static final boolean a(Long l, long j) {
        if (l == null) {
            return false;
        }
        long longValue = j - l.longValue();
        return 0 <= longValue && longValue < 600000;
    }
}
