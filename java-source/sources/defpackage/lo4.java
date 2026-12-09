package defpackage;

import android.view.View;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class lo4 {
    public static void a(StringBuilder sb, Object obj, bg1 bg1Var) {
        if (bg1Var != null) {
            sb.append((CharSequence) bg1Var.k(obj));
            return;
        }
        if (obj == null ? true : obj instanceof CharSequence) {
            sb.append((CharSequence) obj);
        } else if (obj instanceof Character) {
            sb.append(((Character) obj).charValue());
        } else {
            sb.append((CharSequence) obj.toString());
        }
    }

    public static final br2 b(View view) {
        view.getClass();
        while (view != null) {
            Object tag = view.getTag(2131296469);
            br2 br2Var = tag instanceof br2 ? (br2) tag : null;
            if (br2Var != null) {
                return br2Var;
            }
            Object b = ho4.b(view);
            view = b instanceof View ? (View) b : null;
        }
        return null;
    }

    public static final void c(ih1 ih1Var) {
        ih1Var.b(new cb4((byte) 10), t45.a);
    }

    public static final void d(pg1 pg1Var, ih1 ih1Var, Object obj) {
        if (ih1Var.S || !x92.j(ih1Var.P(), obj)) {
            ih1Var.m0(obj);
            ih1Var.b(pg1Var, obj);
        }
    }

    public static final e82 e(v72 v72Var) {
        return new e82(v72Var.a, v72Var.b, v72Var.c, v72Var.d);
    }

    public static String f(int i) {
        return i == 0 ? "Clamp" : i == 1 ? "Repeated" : i == 2 ? "Mirror" : i == 3 ? "Decal" : "Unknown";
    }
}
