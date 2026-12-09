package defpackage;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewParent;
import java.util.Arrays;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class ho4 {
    public static final int a = 9;
    public static final int b = 6;
    public static final int c = 10;
    public static final int d = 5;
    public static final int e = 15;

    public static final long a() {
        return Thread.currentThread().getId();
    }

    public static final ViewParent b(View view) {
        view.getClass();
        ViewParent parent = view.getParent();
        if (parent != null) {
            return parent;
        }
        Object tag = view.getTag(2131296468);
        if (tag instanceof ViewParent) {
            return (ViewParent) tag;
        }
        return null;
    }

    public static final String c(int i, int i2, Object[] objArr, ih1 ih1Var) {
        return ((Resources) ih1Var.j(e7.c)).getQuantityString(i, i2, Arrays.copyOf(objArr, objArr.length));
    }

    public static final String d(int i, ih1 ih1Var) {
        return ((Resources) ih1Var.j(e7.c)).getString(i);
    }

    public static final String e(int i, Object[] objArr, ih1 ih1Var) {
        return ((Resources) ih1Var.j(e7.c)).getString(i, Arrays.copyOf(objArr, objArr.length));
    }

    public static final double f(long j) {
        return ((j >>> 11) * 2048.0d) + (j & 2047);
    }

    public static final void g(String str, StringBuilder sb) {
        if (sb.length() > 0) {
            sb.append('+');
        }
        sb.append(str);
    }
}
