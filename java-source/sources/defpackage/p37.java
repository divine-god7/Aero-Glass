package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.text.TextUtils;
import android.util.Log;
import java.util.HashMap;
import org.json.JSONObject;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class p37 implements g31, k04 {
    public static final Object p = new Object();
    public static volatile pz3 q;
    public final String o;

    public p37(Context context, s37 s37Var) {
        this.o = s37Var.u() ? gw6.b(context, s37Var.t()) : s37Var.t();
    }

    public static void b(ki0 ki0Var, zd4 zd4Var) {
        String str = zd4Var.a;
        if (str != null) {
            ki0Var.q("X-CRASHLYTICS-GOOGLE-APP-ID", str);
        }
        ki0Var.q("X-CRASHLYTICS-API-CLIENT-TYPE", "android");
        ki0Var.q("X-CRASHLYTICS-API-CLIENT-VERSION", "21.0.1");
        ki0Var.q("Accept", "application/json");
        ki0Var.q("X-CRASHLYTICS-DEVICE-MODEL", zd4Var.b);
        String str2 = zd4Var.c;
        if (str2 != null) {
            ki0Var.q("X-CRASHLYTICS-OS-BUILD-VERSION", str2);
        }
        String str3 = zd4Var.d;
        if (str3 != null) {
            ki0Var.q("X-CRASHLYTICS-OS-DISPLAY-VERSION", str3);
        }
        String str4 = zd4Var.e.c().a;
        if (str4 != null) {
            ki0Var.q("X-CRASHLYTICS-INSTALLATION-ID", str4);
        }
    }

    public static HashMap d(zd4 zd4Var) {
        HashMap hashMap = new HashMap();
        hashMap.put("build_version", zd4Var.h);
        hashMap.put("display_version", zd4Var.g);
        hashMap.put("source", Integer.toString(zd4Var.i));
        String str = zd4Var.f;
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("instance", str);
        }
        return hashMap;
    }

    @Override // defpackage.k04
    public void accept(Object obj, Object obj2) {
        int i = ju6.j;
        ot6 ot6Var = new ot6((ms4) obj2);
        zu6 zu6Var = (zu6) ((cv6) obj).s();
        Parcel I = zu6Var.I();
        gz5.c(I, ot6Var);
        I.writeString(this.o);
        zu6Var.K(I, 5);
    }

    @Override // defpackage.g31
    public boolean c(CharSequence charSequence, int i, int i2, v35 v35Var) {
        if (!TextUtils.equals(charSequence.subSequence(i, i2), this.o)) {
            return true;
        }
        v35Var.c = (v35Var.c & 3) | 4;
        return false;
    }

    public JSONObject e(x20 x20Var) {
        int i = x20Var.a;
        av6 av6Var = av6.w;
        av6Var.p("Settings response code was: " + i);
        String str = this.o;
        if (i == 200 || i == 201 || i == 202 || i == 203) {
            String str2 = x20Var.b;
            try {
                return new JSONObject(str2);
            } catch (Exception e) {
                av6Var.q("Failed to parse settings JSON from ".concat(str), e);
                av6Var.q("Settings response " + str2, null);
                return null;
            }
        }
        String str3 = "Settings request failed; (status: " + i + ") from " + str;
        if (av6Var.e(6)) {
            Log.e("FirebaseCrashlytics", str3, null);
        }
        return null;
    }

    public /* synthetic */ p37(String str) {
        this.o = str;
    }

    public p37(String str, av1 av1Var) {
        this.o = str;
    }

    @Override // defpackage.g31
    public Object a() {
        return this;
    }
}
