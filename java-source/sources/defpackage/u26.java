package defpackage;

import java.lang.annotation.Annotation;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class u26 {
    public static final av1 a = new av1(17);

    public static final boolean a(hc2 hc2Var, yb4 yb4Var) {
        yb4Var.getClass();
        List annotations = yb4Var.getAnnotations();
        if ((annotations instanceof Collection) && annotations.isEmpty()) {
            return false;
        }
        Iterator it = annotations.iterator();
        while (it.hasNext()) {
            if (((Annotation) it.next()) instanceof qc2) {
                return true;
            }
        }
        return false;
    }

    public static final void b(hc2 hc2Var, yb4 yb4Var) {
        yb4Var.getClass();
        x92.j(yb4Var.c(), uo4.b);
    }

    public static final void c(String str) {
        throw new IllegalArgumentException(str);
    }

    public static final void d() {
        throw new IllegalStateException("LruCache.sizeOf() is reporting inconsistent results!");
    }

    public static final void e(String str) {
        throw new IndexOutOfBoundsException(str);
    }

    public static final void f(String str) {
        throw new NoSuchElementException(str);
    }
}
