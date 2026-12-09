package defpackage;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class km5 {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public km5(int i) {
        this.a = i;
    }

    public static Status g(RemoteException remoteException) {
        return new Status(19, remoteException.getClass().getSimpleName() + ": " + remoteException.getLocalizedMessage(), null, null);
    }

    public abstract boolean a(em5 em5Var);

    public abstract j61[] b(em5 em5Var);

    public abstract void c(Status status);

    public abstract void d(Exception exc);

    public abstract void e(em5 em5Var);

    public abstract void f(c23 c23Var, boolean z);
}
