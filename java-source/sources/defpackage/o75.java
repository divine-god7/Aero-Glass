package defpackage;

import android.os.Build;
import android.view.View;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class o75 {
    public final int a;
    public final Class b;
    public final byte c;
    public final /* synthetic */ byte d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public o75(byte b) {
        this(2131296446, Boolean.class, 28, 0);
        this.d = b;
        switch (b) {
            case 1:
                this(2131296441, CharSequence.class, 28, 0);
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                this(2131296447, CharSequence.class, 30, 0);
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                this(2131296440, Boolean.class, 28, 0);
                break;
            default:
                break;
        }
    }

    public final Object a(View view) {
        if (Build.VERSION.SDK_INT < this.c) {
            Object tag = view.getTag(this.a);
            if (this.b.isInstance(tag)) {
                return tag;
            }
            return null;
        }
        switch (this.d) {
            case u42.s /* 0 */:
                return Boolean.valueOf(s75.c(view));
            case 1:
                return s75.a(view);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return u75.a(view);
            default:
                return Boolean.valueOf(s75.b(view));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public o75(int i, Class cls, int i2, int i3) {
        this.a = i;
        this.b = cls;
        this.c = i2;
    }
}
