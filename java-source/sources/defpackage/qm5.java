package defpackage;

import android.accounts.Account;
import android.content.Context;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class qm5 extends cm5 implements kt1, lt1 {
    public static final zl5 l = sm5.a;
    public final Context e;
    public final Handler f;
    public final zl5 g;
    public final Set h;
    public final sh i;
    public dh4 j;
    public gm5 k;

    public qm5(Context context, jn5 jn5Var, sh shVar) {
        super("com.google.android.gms.signin.internal.ISignInCallbacks", (byte) 0);
        this.e = context;
        this.f = jn5Var;
        this.i = shVar;
        this.h = (Set) shVar.a;
        this.g = l;
    }

    @Override // defpackage.kt1
    public final void a(int i) {
        gm5 gm5Var = this.k;
        em5 em5Var = (em5) gm5Var.t.j.get(gm5Var.p);
        if (em5Var != null) {
            if (em5Var.l) {
                em5Var.q(new ed0(17, null, null));
            } else {
                em5Var.a(i);
            }
        }
    }

    @Override // defpackage.lt1
    public final void b(ed0 ed0Var) {
        this.k.a(ed0Var);
    }

    @Override // defpackage.kt1
    public final void c() {
        GoogleSignInAccount googleSignInAccount;
        dh4 dh4Var = this.j;
        dh4Var.getClass();
        try {
            dh4Var.O.getClass();
            Account account = new Account("<<default account>>", "com.google");
            if ("<<default account>>".equals(account.name)) {
                Context context = dh4Var.q;
                ReentrantLock reentrantLock = zn4.c;
                o35.t(context);
                ReentrantLock reentrantLock2 = zn4.c;
                reentrantLock2.lock();
                try {
                    zn4 zn4Var = zn4.d;
                    if (zn4Var == null) {
                        zn4Var = new zn4(context.getApplicationContext());
                        zn4.d = zn4Var;
                    }
                    reentrantLock2.unlock();
                    String a = zn4Var.a("defaultGoogleSignInAccount");
                    if (!TextUtils.isEmpty(a)) {
                        String a2 = zn4Var.a("googleSignInAccount:" + a);
                        if (a2 != null) {
                            try {
                                googleSignInAccount = GoogleSignInAccount.b(a2);
                            } catch (JSONException unused) {
                            }
                            Integer num = dh4Var.Q;
                            o35.t(num);
                            in5 in5Var = new in5(2, account, num.intValue(), googleSignInAccount);
                            vm5 vm5Var = (vm5) dh4Var.s();
                            an5 an5Var = new an5(1, in5Var);
                            Parcel obtain = Parcel.obtain();
                            obtain.writeInterfaceToken(vm5Var.f);
                            jm5.c(obtain, an5Var);
                            obtain.writeStrongBinder(this);
                            vm5Var.a(obtain, 12);
                        }
                    }
                } catch (Throwable th) {
                    reentrantLock2.unlock();
                    throw th;
                }
            }
            googleSignInAccount = null;
            Integer num2 = dh4Var.Q;
            o35.t(num2);
            in5 in5Var2 = new in5(2, account, num2.intValue(), googleSignInAccount);
            vm5 vm5Var2 = (vm5) dh4Var.s();
            an5 an5Var2 = new an5(1, in5Var2);
            Parcel obtain2 = Parcel.obtain();
            obtain2.writeInterfaceToken(vm5Var2.f);
            jm5.c(obtain2, an5Var2);
            obtain2.writeStrongBinder(this);
            vm5Var2.a(obtain2, 12);
        } catch (RemoteException e) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                this.f.post(new m30(this, new bn5(1, new ed0(8, null, null), null), false, (byte) 6));
            } catch (RemoteException unused2) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e);
            }
        }
    }
}
