package defpackage;

import android.os.Parcel;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class b56 extends dz5 implements k26 {
    public final /* synthetic */ m30 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b56(a46 a46Var, m30 m30Var) {
        super("com.google.android.gms.measurement.api.internal.IDynamiteUploadBatchesCallback");
        this.d = m30Var;
    }

    @Override // defpackage.dz5
    public final boolean a(int i, Parcel parcel, Parcel parcel2) {
        if (i != 2) {
            return false;
        }
        d();
        return true;
    }

    @Override // defpackage.k26
    public final void d() {
        this.d.run();
    }
}
