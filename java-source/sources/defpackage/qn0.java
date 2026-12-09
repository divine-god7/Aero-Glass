package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Binder;
import android.os.Process;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class qn0 implements bq4 {
    public Context o;

    public /* synthetic */ qn0(Context context) {
        this.o = context;
    }

    public rn0 a() {
        Context context = this.o;
        if (context == null) {
            throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
        }
        rn0 rn0Var = new rn0();
        rn0Var.o = zx0.a(f16.a);
        byte b = 1;
        lk0 lk0Var = new lk0(context, b);
        rn0Var.p = lk0Var;
        byte b2 = 0;
        rn0Var.q = zx0.a(new l43(lk0Var, new lk0(lk0Var, b2), b2));
        lk0 lk0Var2 = rn0Var.p;
        rn0Var.r = new j51(lk0Var2, (byte) 1);
        dx3 a = zx0.a(new l43(rn0Var.r, zx0.a(new j51(lk0Var2, (byte) 0)), b));
        rn0Var.s = a;
        o51 o51Var = new o51(b);
        lk0 lk0Var3 = rn0Var.p;
        y64 y64Var = new y64(lk0Var3, a, o51Var, b2);
        dx3 dx3Var = rn0Var.o;
        dx3 dx3Var2 = rn0Var.q;
        rn0Var.t = zx0.a(new y64(new nq0(dx3Var, dx3Var2, y64Var, a, a), new r55(lk0Var3, dx3Var2, a, y64Var, dx3Var, a, a), new lg5(dx3Var, a, y64Var, a), b));
        return rn0Var;
    }

    public PackageInfo b(int i, String str) {
        return this.o.getPackageManager().getPackageInfo(str, i);
    }

    public boolean c() {
        int callingUid = Binder.getCallingUid();
        int myUid = Process.myUid();
        Context context = this.o;
        if (callingUid == myUid) {
            return l82.c(context);
        }
        String nameForUid = context.getPackageManager().getNameForUid(Binder.getCallingUid());
        if (nameForUid != null) {
            return context.getPackageManager().isInstantApp(nameForUid);
        }
        return false;
    }

    @Override // defpackage.bq4
    public Object get() {
        Object obj = ow6.i;
        return new wy6(new ju6(this.o, gt6.a, ah.a, gt1.c));
    }
}
