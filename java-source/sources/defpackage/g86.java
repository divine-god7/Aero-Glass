package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class g86 extends sk6 {
    public final /* synthetic */ byte p = 1;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g86(wh6 wh6Var, ms4 ms4Var, ms4 ms4Var2) {
        super(ms4Var);
        this.q = ms4Var2;
        this.r = wh6Var;
    }

    @Override // defpackage.sk6
    public final void a() {
        HashMap hashMap;
        b86 b86Var = null;
        int i = 0;
        switch (this.p) {
            case u42.s /* 0 */:
                try {
                    wh6 wh6Var = (wh6) this.r;
                    b86 b86Var2 = wh6Var.a.m;
                    String str = wh6Var.b;
                    Bundle bundle = new Bundle();
                    HashMap hashMap2 = rk6.a;
                    synchronized (rk6.class) {
                        hashMap = rk6.a;
                        hashMap.put("java", 20002);
                    }
                    bundle.putInt("playcore_version_code", ((Integer) hashMap.get("java")).intValue());
                    if (hashMap.containsKey("native")) {
                        bundle.putInt("playcore_native_version", ((Integer) hashMap.get("native")).intValue());
                    }
                    if (hashMap.containsKey("unity")) {
                        bundle.putInt("playcore_unity_version", ((Integer) hashMap.get("unity")).intValue());
                    }
                    ne6 ne6Var = new ne6((wh6) this.r, (ms4) this.q);
                    w26 w26Var = (w26) b86Var2;
                    w26Var.getClass();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.play.core.inappreview.protocol.IInAppReviewService");
                    obtain.writeString(str);
                    int i2 = d06.a;
                    obtain.writeInt(1);
                    bundle.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(ne6Var);
                    try {
                        w26Var.d.transact(2, obtain, null, 1);
                        obtain.recycle();
                        return;
                    } catch (Throwable th) {
                        obtain.recycle();
                        throw th;
                    }
                } catch (RemoteException e) {
                    wh6 wh6Var2 = (wh6) this.r;
                    r91 r91Var = wh6.c;
                    Object[] objArr = {wh6Var2.b};
                    r91Var.getClass();
                    if (Log.isLoggable("PlayCore", 6)) {
                        Log.e("PlayCore", r91.c(r91Var.o, "error requesting in-app review for %s", objArr), e);
                    }
                    ((ms4) this.q).a(new RuntimeException(e));
                    return;
                }
            default:
                o57 o57Var = ((w27) this.r).o;
                IBinder iBinder = (IBinder) this.q;
                int i3 = p56.e;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.inappreview.protocol.IInAppReviewService");
                    b86Var = queryLocalInterface instanceof b86 ? (b86) queryLocalInterface : new w26(iBinder);
                }
                o57Var.m = b86Var;
                r91 r91Var2 = o57Var.b;
                r91Var2.a("linkToDeath", new Object[0]);
                try {
                    o57Var.m.asBinder().linkToDeath(o57Var.j, 0);
                } catch (RemoteException e2) {
                    Object[] objArr2 = new Object[0];
                    r91Var2.getClass();
                    if (Log.isLoggable("PlayCore", 6)) {
                        Log.e("PlayCore", r91.c(r91Var2.o, "linkToDeath failed", objArr2), e2);
                    }
                }
                o57Var.g = false;
                ArrayList arrayList = o57Var.d;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((Runnable) obj).run();
                }
                o57Var.d.clear();
                return;
        }
    }

    public g86(w27 w27Var, IBinder iBinder) {
        this.q = iBinder;
        this.r = w27Var;
    }
}
