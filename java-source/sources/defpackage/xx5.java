package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class xx5 extends jn5 {
    public final /* synthetic */ ix a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xx5(ix ixVar, Looper looper) {
        super(looper, (byte) 3);
        this.a = ixVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Boolean bool;
        tn5 tn5Var;
        ix ixVar = this.a;
        int i = ixVar.K.get();
        int i2 = message.arg1;
        int i3 = message.what;
        if (i != i2) {
            if ((i3 == 2 || i3 == 1 || i3 == 7) && (tn5Var = (tn5) message.obj) != null) {
                synchronized (tn5Var) {
                    tn5Var.a = null;
                }
                ix ixVar2 = tn5Var.c;
                synchronized (ixVar2.z) {
                    ixVar2.z.remove(tn5Var);
                }
                return;
            }
            return;
        }
        if ((i3 == 1 || i3 == 7 || i3 == 4 || i3 == 5) && !ixVar.e()) {
            tn5 tn5Var2 = (tn5) message.obj;
            if (tn5Var2 != null) {
                synchronized (tn5Var2) {
                    tn5Var2.a = null;
                }
                ix ixVar3 = tn5Var2.c;
                synchronized (ixVar3.z) {
                    ixVar3.z.remove(tn5Var2);
                }
                return;
            }
            return;
        }
        int i4 = message.what;
        if (i4 == 4) {
            ixVar.H = new ed0(message.arg2, null, null);
            if (!ixVar.I && !TextUtils.isEmpty(ixVar.t()) && !TextUtils.isEmpty(null)) {
                try {
                    Class.forName(ixVar.t());
                    if (!ixVar.I) {
                        ixVar.x(3, null);
                        return;
                    }
                } catch (ClassNotFoundException unused) {
                }
            }
            ed0 ed0Var = ixVar.H;
            if (ed0Var == null) {
                ed0Var = new ed0(8, null, null);
            }
            ixVar.x.f(ed0Var);
            System.currentTimeMillis();
            return;
        }
        if (i4 == 5) {
            ed0 ed0Var2 = ixVar.H;
            if (ed0Var2 == null) {
                ed0Var2 = new ed0(8, null, null);
            }
            ixVar.x.f(ed0Var2);
            System.currentTimeMillis();
            return;
        }
        if (i4 == 3) {
            Object obj = message.obj;
            ixVar.x.f(new ed0(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null, null));
            System.currentTimeMillis();
            return;
        }
        if (i4 == 6) {
            ixVar.x(5, null);
            fx fxVar = ixVar.C;
            if (fxVar != null) {
                fxVar.a(message.arg2);
            }
            System.currentTimeMillis();
            ixVar.w(5, 1, null);
            return;
        }
        if (i4 == 2 && !ixVar.isConnected()) {
            tn5 tn5Var3 = (tn5) message.obj;
            if (tn5Var3 != null) {
                synchronized (tn5Var3) {
                    tn5Var3.a = null;
                }
                ix ixVar4 = tn5Var3.c;
                synchronized (ixVar4.z) {
                    ixVar4.z.remove(tn5Var3);
                }
                return;
            }
            return;
        }
        int i5 = message.what;
        if (i5 != 2 && i5 != 1 && i5 != 7) {
            Log.wtf("GmsClient", ge.h(i5, "Don't know how to handle message: ", new StringBuilder(String.valueOf(i5).length() + 34)), new Exception());
            return;
        }
        tn5 tn5Var4 = (tn5) message.obj;
        synchronized (tn5Var4) {
            try {
                bool = tn5Var4.a;
                if (tn5Var4.b) {
                    String obj2 = tn5Var4.toString();
                    StringBuilder sb = new StringBuilder(obj2.length() + 47);
                    sb.append("Callback proxy ");
                    sb.append(obj2);
                    sb.append(" being reused. This is not safe.");
                    Log.w("GmsClient", sb.toString());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (bool != null) {
            ix ixVar5 = tn5Var4.f;
            int i6 = tn5Var4.d;
            if (i6 != 0) {
                ixVar5.x(1, null);
                Bundle bundle = tn5Var4.e;
                tn5Var4.b(new ed0(i6, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null, null));
            } else if (!tn5Var4.a()) {
                ixVar5.x(1, null);
                tn5Var4.b(new ed0(8, null, null));
            }
        }
        synchronized (tn5Var4) {
            tn5Var4.b = true;
        }
        synchronized (tn5Var4) {
            tn5Var4.a = null;
        }
        ix ixVar6 = tn5Var4.c;
        synchronized (ixVar6.z) {
            ixVar6.z.remove(tn5Var4);
        }
    }
}
