package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class c86 extends tn5 {
    public final IBinder g;
    public final /* synthetic */ ix h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c86(ix ixVar, int i, IBinder iBinder, Bundle bundle) {
        super(ixVar, i, bundle);
        this.h = ixVar;
        this.g = iBinder;
    }

    @Override // defpackage.tn5
    public final boolean a() {
        IBinder iBinder = this.g;
        try {
            o35.t(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            ix ixVar = this.h;
            if (!ixVar.t().equals(interfaceDescriptor)) {
                String t = ixVar.t();
                Log.w("GmsClient", ge.j(new StringBuilder(t.length() + 34 + String.valueOf(interfaceDescriptor).length()), "service descriptor mismatch: ", t, " vs. ", interfaceDescriptor));
                return false;
            }
            IInterface m = ixVar.m(iBinder);
            if (m == null || !(ixVar.w(2, 4, m) || ixVar.w(3, 4, m))) {
                return false;
            }
            ixVar.H = null;
            fx fxVar = ixVar.C;
            if (fxVar == null) {
                return true;
            }
            fxVar.c();
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }

    @Override // defpackage.tn5
    public final void b(ed0 ed0Var) {
        gx gxVar = this.h.D;
        if (gxVar != null) {
            gxVar.b(ed0Var);
        }
        System.currentTimeMillis();
    }
}
