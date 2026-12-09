package defpackage;

import android.os.Parcel;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class qs6 extends dz5 implements ud6 {
    public final /* synthetic */ AtomicReference d;
    public final /* synthetic */ hv6 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qs6(hv6 hv6Var, AtomicReference atomicReference) {
        super("com.google.android.gms.measurement.internal.IUploadBatchesCallback");
        this.d = atomicReference;
        this.e = hv6Var;
    }

    @Override // defpackage.dz5
    public final boolean a(int i, Parcel parcel, Parcel parcel2) {
        if (i != 2) {
            return false;
        }
        qw6 qw6Var = (qw6) gz5.a(parcel, qw6.CREATOR);
        gz5.d(parcel);
        z(qw6Var);
        return true;
    }

    @Override // defpackage.ud6
    public final void z(qw6 qw6Var) {
        AtomicReference atomicReference = this.d;
        synchronized (atomicReference) {
            gf6 gf6Var = ((ui6) this.e.o).t;
            ui6.m(gf6Var);
            gf6Var.B.b(Integer.valueOf(qw6Var.o.size()), "[sgtm] Got upload batches from service. count");
            atomicReference.set(qw6Var);
            atomicReference.notifyAll();
        }
    }
}
