package defpackage;

import android.text.Editable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class c31 extends Editable.Factory {
    public static final Object a = new Object();
    public static volatile c31 b;
    public static Class c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = c;
        return cls != null ? new nk4(cls, charSequence) : super.newEditable(charSequence);
    }
}
