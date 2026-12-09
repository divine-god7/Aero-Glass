package defpackage;

import android.app.LocaleManager;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.os.LocaleList;
import com.siddastic.launcher.LauncherApplication;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ve2 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public final /* synthetic */ LauncherApplication t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ve2(LauncherApplication launcherApplication, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.t = launcherApplication;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
            case u42.s /* 0 */:
                ((ve2) r(ne0Var, ai0Var)).t(t45Var);
                break;
            default:
                ((ve2) r(ne0Var, ai0Var)).t(t45Var);
                break;
        }
        return t45Var;
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        LauncherApplication launcherApplication = this.t;
        switch (b) {
            case u42.s /* 0 */:
                return new ve2(launcherApplication, ne0Var, (byte) 0);
            default:
                return new ve2(launcherApplication, ne0Var, (byte) 1);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        Object k24Var;
        String h;
        LocaleManager b;
        LocaleList applicationLocales;
        LocaleManager b2;
        byte b3 = this.s;
        t45 t45Var = t45.a;
        LauncherApplication launcherApplication = this.t;
        switch (b3) {
            case u42.s /* 0 */:
                u42.R(obj);
                SharedPreferences sharedPreferences = launcherApplication.getSharedPreferences("install_cohort", 0);
                sharedPreferences.getClass();
                String string = sharedPreferences.getString("install_version", null);
                if (string == null) {
                    try {
                        PackageInfo packageInfo = launcherApplication.getPackageManager().getPackageInfo(launcherApplication.getPackageName(), 0);
                        String str = packageInfo.versionName;
                        if (str != null) {
                            k24Var = new i82(str, packageInfo.lastUpdateTime > packageInfo.firstInstallTime);
                        } else {
                            k24Var = null;
                        }
                    } catch (Throwable th) {
                        k24Var = new k24(th);
                    }
                    if (k24Var instanceof k24) {
                        k24Var = null;
                    }
                    i82 i82Var = (i82) k24Var;
                    if (i82Var == null) {
                        string = null;
                    } else {
                        string = i82Var.b ? "updated" : i82Var.a;
                        SharedPreferences.Editor edit = sharedPreferences.edit();
                        edit.getClass();
                        edit.putString("install_version", string);
                        edit.commit();
                    }
                }
                if (string != null) {
                    l91 l91Var = launcherApplication.A;
                    if (l91Var == null) {
                        x92.g0("usage");
                        throw null;
                    }
                    l91Var.b(v55.I, string);
                }
                return t45Var;
            default:
                u42.R(obj);
                List list = xk.a;
                if (xk.d() && (h = xk.h(launcherApplication)) != null && (b = e3.b(launcherApplication.getSystemService(e3.l()))) != null) {
                    applicationLocales = b.getApplicationLocales();
                    if (applicationLocales.isEmpty() && (b2 = e3.b(launcherApplication.getSystemService(e3.l()))) != null) {
                        try {
                            b2.setApplicationLocales(LocaleList.forLanguageTags(h));
                        } catch (IllegalStateException unused) {
                        }
                    }
                    xk.g(launcherApplication, null);
                }
                return t45Var;
        }
    }
}
