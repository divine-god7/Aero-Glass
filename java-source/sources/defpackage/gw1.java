package defpackage;

import android.net.Uri;
import com.siddastic.launcher.HomeActivity;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class gw1 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public boolean t;
    public final /* synthetic */ HomeActivity u;
    public final /* synthetic */ Uri v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gw1(HomeActivity homeActivity, Uri uri, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = homeActivity;
        this.v = uri;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((gw1) r(ne0Var, ai0Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        Uri uri = this.v;
        HomeActivity homeActivity = this.u;
        switch (b) {
            case u42.s /* 0 */:
                return new gw1(homeActivity, uri, ne0Var, (byte) 0);
            default:
                return new gw1(homeActivity, uri, ne0Var, (byte) 1);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        t45 t45Var = t45.a;
        Uri uri = this.v;
        bi0 bi0Var = bi0.o;
        HomeActivity homeActivity = this.u;
        switch (b) {
            case u42.s /* 0 */:
                boolean z = this.t;
                if (!z) {
                    u42.R(obj);
                    k5 k5Var = homeActivity.r0;
                    if (k5Var == null) {
                        x92.g0("backups");
                        throw null;
                    }
                    this.t = true;
                    obj = k5Var.c(uri, this);
                    if (obj == bi0Var) {
                        return bi0Var;
                    }
                } else {
                    if (!z) {
                        kp.w("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    u42.R(obj);
                }
                boolean booleanValue = ((Boolean) obj).booleanValue();
                b32 b32Var = homeActivity.y0;
                String string = homeActivity.getString(booleanValue ? 2131756106 : 2131756109);
                string.getClass();
                b32Var.a(string, !booleanValue);
                return t45Var;
            default:
                boolean z2 = this.t;
                if (!z2) {
                    u42.R(obj);
                    k5 k5Var2 = homeActivity.r0;
                    if (k5Var2 == null) {
                        x92.g0("backups");
                        throw null;
                    }
                    this.t = true;
                    obj = k5Var2.f(uri, this);
                    if (obj == bi0Var) {
                        return bi0Var;
                    }
                } else {
                    if (!z2) {
                        kp.w("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    u42.R(obj);
                }
                boolean booleanValue2 = ((Boolean) obj).booleanValue();
                b32 b32Var2 = homeActivity.y0;
                String string2 = homeActivity.getString(booleanValue2 ? 2131756108 : 2131756110);
                string2.getClass();
                b32Var2.a(string2, !booleanValue2);
                return t45Var;
        }
    }
}
