package defpackage;

import android.database.DataSetObserver;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class vk0 extends DataSetObserver {
    public final /* synthetic */ xp4 a;

    public vk0(xp4 xp4Var) {
        this.a = xp4Var;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        xp4 xp4Var = this.a;
        xp4Var.a = true;
        xp4Var.notifyDataSetChanged();
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        xp4 xp4Var = this.a;
        xp4Var.a = false;
        xp4Var.notifyDataSetInvalidated();
    }
}
