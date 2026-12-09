package defpackage;

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ut6 implements qt6 {
    public final ArrayList a;

    public ut6(Context context, lt6 lt6Var) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        arrayList.add(new nu6(context, lt6Var));
    }

    @Override // defpackage.qt6
    public final void a(lx5 lx5Var) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((qt6) obj).a(lx5Var);
        }
    }
}
