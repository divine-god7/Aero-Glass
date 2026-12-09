package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public class cf5 {
    public static final ff5 b;
    public final ff5 a;

    static {
        int i = Build.VERSION.SDK_INT;
        b = (i >= 36 ? new se5() : i >= 35 ? new re5() : i >= 34 ? new qe5() : i >= 31 ? new pe5() : i >= 30 ? new oe5() : new ne5()).b().a.a().a.b().a.c();
    }

    public cf5(ff5 ff5Var) {
        this.a = ff5Var;
    }

    public ff5 a() {
        return this.a;
    }

    public ff5 b() {
        return this.a;
    }

    public ff5 c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cf5)) {
            return false;
        }
        cf5 cf5Var = (cf5) obj;
        return t() == cf5Var.t() && s() == cf5Var.s() && y33.a(n(), cf5Var.n()) && y33.a(l(), cf5Var.l()) && y33.a(h(), cf5Var.h());
    }

    public List<Rect> f(int i) {
        return Collections.EMPTY_LIST;
    }

    public List<Rect> g(int i) {
        return Collections.EMPTY_LIST;
    }

    public xw0 h() {
        return null;
    }

    public int hashCode() {
        return y33.b(Boolean.valueOf(t()), Boolean.valueOf(s()), n(), l(), h());
    }

    public v72 i(int i) {
        return v72.e;
    }

    public v72 j(int i) {
        if ((i & 8) == 0) {
            return v72.e;
        }
        kp.q("Unable to query the maximum insets for IME");
        return null;
    }

    public v72 k() {
        return n();
    }

    public v72 l() {
        return v72.e;
    }

    public v72 m() {
        return n();
    }

    public v72 n() {
        return v72.e;
    }

    public v72 o() {
        return n();
    }

    public ff5 r(int i, int i2, int i3, int i4) {
        return b;
    }

    public boolean s() {
        return false;
    }

    public boolean t() {
        return false;
    }

    public boolean u(int i) {
        return true;
    }

    public void q() {
    }

    public void A(Rect[][] rectArr) {
    }

    public void B(Rect[][] rectArr) {
    }

    public void d(View view) {
    }

    public void e(ff5 ff5Var) {
    }

    public void p(View view) {
    }

    public void v(zw0 zw0Var) {
    }

    public void w(v72[] v72VarArr) {
    }

    public void x(v72 v72Var) {
    }

    public void y(ff5 ff5Var) {
    }

    public void z(int i) {
    }
}
