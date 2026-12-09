package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class q30 implements nc1 {
    public static final q30 a = new q30();
    public static Boolean b;

    public static boolean f() {
        return b != null;
    }

    public static void g() {
        b = null;
    }

    @Override // defpackage.nc1
    public final boolean b() {
        Boolean bool = b;
        if (bool != null) {
            return bool.booleanValue();
        }
        throw ru3.d("canFocus is read before it is written");
    }

    @Override // defpackage.nc1
    public final void c(boolean z) {
        b = Boolean.valueOf(z);
    }
}
