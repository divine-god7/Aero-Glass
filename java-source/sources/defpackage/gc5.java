package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public interface gc5 {
    ld5 a(int i);

    ha1 b();

    void c(View view, boolean z);

    Intent d(int i, fd5 fd5Var);

    void e();

    default ld5 f(int i) {
        return null;
    }

    Set g();

    boolean h(int i, fd5 fd5Var);

    void i(Context context);

    boolean j(int i);

    int k();

    void l(int i);

    boolean m(Activity activity, int i, int i2);

    View n(Context context, int i);

    void o(View view, int i, float f, float f2, int i2);

    void p();

    boolean q(int i);

    void r();
}
