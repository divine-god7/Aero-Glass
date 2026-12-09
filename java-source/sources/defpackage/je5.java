package defpackage;

import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class je5 extends WindowInsetsAnimation$Callback {
    public final q70 a;
    public List b;
    public ArrayList c;
    public final HashMap d;

    public je5(q70 q70Var) {
        super(q70Var.o);
        this.d = new HashMap();
        this.a = q70Var;
    }

    public final me5 a(WindowInsetsAnimation windowInsetsAnimation) {
        HashMap hashMap = this.d;
        me5 me5Var = (me5) hashMap.get(windowInsetsAnimation);
        if (me5Var != null) {
            return me5Var;
        }
        me5 me5Var2 = new me5(0, null, 0L);
        me5Var2.a = new ke5(windowInsetsAnimation);
        hashMap.put(windowInsetsAnimation, me5Var2);
        return me5Var2;
    }

    public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
        this.a.e(a(windowInsetsAnimation));
        this.d.remove(windowInsetsAnimation);
    }

    public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
        a(windowInsetsAnimation);
        this.a.f();
    }

    public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
        float fraction;
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            this.c = arrayList2;
            this.b = Collections.unmodifiableList(arrayList2);
        } else {
            arrayList.clear();
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            WindowInsetsAnimation h = zj4.h(list.get(size));
            me5 a = a(h);
            fraction = h.getFraction();
            a.a.e(fraction);
            this.c.add(a);
        }
        return this.a.g(ff5.c(windowInsets, null), this.b).b();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        return this.a.h(a(windowInsetsAnimation), q72.I(bounds)).H();
    }
}
