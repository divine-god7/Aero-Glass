package defpackage;

import android.util.SparseArray;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class o43 {
    public final SparseArray a;
    public v35 b;

    public o43(int i) {
        this.a = new SparseArray(i);
    }

    public final void a(v35 v35Var, int i, int i2) {
        int a = v35Var.a(i);
        SparseArray sparseArray = this.a;
        o43 o43Var = (o43) sparseArray.get(a);
        if (o43Var == null) {
            o43Var = new o43(1);
            sparseArray.put(v35Var.a(i), o43Var);
        }
        if (i2 > i) {
            o43Var.a(v35Var, i + 1, i2);
        } else {
            o43Var.b = v35Var;
        }
    }
}
