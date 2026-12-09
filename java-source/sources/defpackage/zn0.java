package defpackage;

import android.content.SharedPreferences;
import com.siddastic.launcher.HomeActivity;
import java.io.IOException;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class zn0 extends rq4 implements bg1 {
    public final /* synthetic */ byte s;
    public boolean t;
    public final /* synthetic */ Object u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zn0(Object obj, ne0 ne0Var, byte b) {
        super(1, ne0Var);
        this.s = b;
        this.u = obj;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.s;
        t45 t45Var = t45.a;
        Object obj2 = this.u;
        ne0 ne0Var = (ne0) obj;
        switch (b) {
            case u42.s /* 0 */:
                return new zn0((gg4) obj2, ne0Var, (byte) 0).t(t45Var);
            case 1:
                return new zn0((bp0) obj2, ne0Var, (byte) 1).t(t45Var);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return new zn0((HomeActivity) obj2, ne0Var, (byte) 2).t(t45Var);
            default:
                return new zn0((gk2) obj2, ne0Var, (byte) 3).t(t45Var);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        t45 t45Var = t45.a;
        Object obj2 = this.u;
        bi0 bi0Var = bi0.o;
        switch (b) {
            case u42.s /* 0 */:
                boolean z = this.t;
                if (z) {
                    if (z) {
                        u42.R(obj);
                        return t45Var;
                    }
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u42.R(obj);
                gg4 gg4Var = (gg4) obj2;
                this.t = true;
                SharedPreferences.Editor edit = ((SharedPreferences) gg4Var.e.getValue()).edit();
                Set set = gg4Var.f;
                if (set == null) {
                    edit.clear();
                } else {
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        edit.remove((String) it.next());
                    }
                }
                if (!edit.commit()) {
                    throw new IOException("Unable to delete migrated keys from SharedPreferences.");
                }
                if (((SharedPreferences) gg4Var.e.getValue()).getAll().isEmpty()) {
                    gg4Var.c.deleteSharedPreferences(gg4Var.d);
                }
                if (set != null) {
                    set.clear();
                }
                return t45Var == bi0Var ? bi0Var : t45Var;
            case 1:
                boolean z2 = this.t;
                if (!z2) {
                    u42.R(obj);
                    this.t = true;
                    Object k = ((bp0) obj2).k(this);
                    return k == bi0Var ? bi0Var : k;
                }
                if (z2) {
                    u42.R(obj);
                    return obj;
                }
                kp.w("call to 'resume' before 'invoke' with coroutine");
                return null;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                HomeActivity homeActivity = (HomeActivity) obj2;
                boolean z3 = this.t;
                if (z3) {
                    if (z3) {
                        u42.R(obj);
                        return t45Var;
                    }
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u42.R(obj);
                int i = HomeActivity.J0;
                bs3 bs3Var = (bs3) homeActivity.g0.getValue();
                this.t = true;
                return bs3Var.a(homeActivity, this) == bi0Var ? bi0Var : t45Var;
            default:
                boolean z4 = this.t;
                if (!z4) {
                    u42.R(obj);
                    this.t = true;
                    obj = ((gk2) obj2).k(this);
                    if (obj == bi0Var) {
                        return bi0Var;
                    }
                } else {
                    if (!z4) {
                        kp.w("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    u42.R(obj);
                }
                return ((xf2) obj).C;
        }
    }
}
