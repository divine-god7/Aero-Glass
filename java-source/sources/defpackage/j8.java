package defpackage;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.provider.ContactsContract;
import android.telephony.TelephonyManager;
import android.view.Window;
import android.view.textclassifier.TextClassificationContext;
import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import com.siddastic.launcher.HomeActivity;
import com.siddastic.launcher.lock.LockScreenActivity;
import java.io.File;
import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class j8 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public final /* synthetic */ Object t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j8(Object obj, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.t = obj;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                return ((j8) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 1:
                ((j8) r((ne0) obj2, (ai0) obj)).t(t45Var);
                return t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((j8) r((ne0) obj2, (ai0) obj)).t(t45Var);
                return t45Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return ((j8) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return ((j8) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 5:
                return ((j8) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 6:
                ((j8) r((ne0) obj2, (ai0) obj)).t(t45Var);
                return t45Var;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                ((j8) r((ne0) obj2, (ai0) obj)).t(t45Var);
                return t45Var;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                ((j8) r((ne0) obj2, (ai0) obj)).t(t45Var);
                return t45Var;
            case 9:
                ((j8) r((ne0) obj2, (ai0) obj)).t(t45Var);
                return t45Var;
            case 10:
                return ((j8) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 11:
                return ((j8) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case w17.c /* 12 */:
                return ((j8) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 13:
                return ((j8) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 14:
                return ((j8) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case ho4.e /* 15 */:
                return ((j8) r((ne0) obj2, (hc4) obj)).t(t45Var);
            case 16:
                return ((j8) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 17:
                ((j8) r((ne0) obj2, (ai0) obj)).t(t45Var);
                return t45Var;
            case 18:
                return ((j8) r((ne0) obj2, (ai0) obj)).t(t45Var);
            default:
                return ((j8) r((ne0) obj2, (ai0) obj)).t(t45Var);
        }
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        Object obj2 = this.t;
        switch (b) {
            case u42.s /* 0 */:
                return new j8((k8) obj2, ne0Var, (byte) 0);
            case 1:
                return new j8((x10) obj2, ne0Var, (byte) 1);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return new j8((fv0) obj2, ne0Var, (byte) 2);
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return new j8((HomeActivity) obj2, ne0Var, (byte) 3);
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return new j8((a12) obj2, ne0Var, (byte) 4);
            case 5:
                return new j8((TelephonyManager) obj2, ne0Var, (byte) 5);
            case 6:
                return new j8((et2) obj2, ne0Var, (byte) 6);
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                return new j8((LockScreenActivity) obj2, ne0Var, (byte) 7);
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                return new j8((gx2) obj2, ne0Var, (byte) 8);
            case 9:
                return new j8((w83) obj2, ne0Var, (byte) 9);
            case 10:
                return new j8((rr3) obj2, ne0Var, (byte) 10);
            case 11:
                return new j8((bs3) obj2, ne0Var, (byte) 11);
            case w17.c /* 12 */:
                return new j8((c23) obj2, ne0Var, (byte) 12);
            case 13:
                return new j8((l14) obj2, ne0Var, (byte) 13);
            case 14:
                return new j8((q72) obj2, ne0Var, (byte) 14);
            case ho4.e /* 15 */:
                return new j8((hc4) obj2, ne0Var, (byte) 15);
            case 16:
                return new j8((sl4) obj2, ne0Var, (byte) 16);
            case 17:
                return new j8((dx4) obj2, ne0Var, (byte) 17);
            case 18:
                return new j8((File) obj2, ne0Var, (byte) 18);
            default:
                return new j8((c75) obj2, ne0Var, (byte) 19);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        boolean z;
        KeyguardManager keyguardManager;
        String str;
        byte b = this.s;
        boolean z2 = false;
        byte b2 = 4;
        ne0 ne0Var = null;
        t45 t45Var = t45.a;
        Object obj2 = this.t;
        switch (b) {
            case u42.s /* 0 */:
                u42.R(obj);
                ArrayList arrayList = new ArrayList();
                Cursor query = ((k8) obj2).a.getContentResolver().query(ContactsContract.Contacts.CONTENT_URI, new String[]{"_id", "lookup", "display_name", "photo_thumb_uri"}, "starred = 1", null, "display_name ASC");
                if (query != null) {
                    while (query.moveToNext() && arrayList.size() < 4) {
                        try {
                            Uri lookupUri = ContactsContract.Contacts.getLookupUri(query.getLong(0), query.getString(1));
                            if (lookupUri != null) {
                                String string = query.getString(2);
                                if (string == null) {
                                    string = "";
                                }
                                String uri = lookupUri.toString();
                                uri.getClass();
                                arrayList.add(new i61(string, uri, query.getString(3)));
                            }
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                kp0.w(query, th);
                                throw th2;
                            }
                        }
                    }
                    query.close();
                }
                return arrayList;
            case 1:
                u42.R(obj);
                new File(((x10) obj2).c, "crashed").delete();
                return t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                u42.R(obj);
                fv0 fv0Var = (fv0) obj2;
                iz3 iz3Var = fv0.m;
                ((p03) fv0Var.e.getValue()).a.delete();
                kn4 kn4Var = fv0Var.g;
                Boolean bool = Boolean.FALSE;
                kn4Var.getClass();
                kn4Var.k(null, bool);
                return t45Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                u42.R(obj);
                HomeActivity homeActivity = (HomeActivity) obj2;
                u7 u7Var = homeActivity.Q;
                if (u7Var == null) {
                    x92.g0("defaultHome");
                    throw null;
                }
                if (!u7Var.d()) {
                    u7 u7Var2 = homeActivity.Q;
                    if (u7Var2 == null) {
                        x92.g0("defaultHome");
                        throw null;
                    }
                    if (u7Var2.f() != null) {
                        z = true;
                        Boolean valueOf = Boolean.valueOf(z);
                        keyguardManager = (KeyguardManager) homeActivity.getSystemService(KeyguardManager.class);
                        if (keyguardManager != null && !keyguardManager.isDeviceSecure()) {
                            z2 = true;
                        }
                        return new dm3(valueOf, Boolean.valueOf(z2));
                    }
                }
                z = false;
                Boolean valueOf2 = Boolean.valueOf(z);
                keyguardManager = (KeyguardManager) homeActivity.getSystemService(KeyguardManager.class);
                if (keyguardManager != null) {
                    z2 = true;
                }
                return new dm3(valueOf2, Boolean.valueOf(z2));
            case su3.LONG_FIELD_NUMBER /* 4 */:
                u42.R(obj);
                return ((a12) obj2).b.a();
            case 5:
                u42.R(obj);
                return nb2.b.k((TelephonyManager) obj2);
            case 6:
                u42.R(obj);
                ((et2) obj2).a("as the launcher came into sight");
                return t45Var;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                u42.R(obj);
                LockScreenActivity lockScreenActivity = (LockScreenActivity) obj2;
                Window window = lockScreenActivity.getWindow();
                m04 m04Var = new m04(lockScreenActivity.getWindow().getDecorView());
                int i = Build.VERSION.SDK_INT;
                tn4 kf5Var = i >= 35 ? new kf5(window, m04Var) : i >= 30 ? new jf5(window, m04Var) : new gf5(window, m04Var);
                if (lockScreenActivity.r()) {
                    kf5Var.j(2);
                } else {
                    kf5Var.c(2);
                }
                return t45Var;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                u42.R(obj);
                ((gx2) obj2).c("com.siddastic.launcher.lock.CALL_ENDED", "");
                return t45Var;
            case 9:
                u42.R(obj);
                iw4 iw4Var = bz2.a;
                ((w83) obj2).setValue(Boolean.TRUE);
                return t45Var;
            case 10:
                u42.R(obj);
                rr3 rr3Var = (rr3) obj2;
                Context context = rr3Var.b;
                ba4 ba4Var = rr3Var.c;
                TextClassificationManager textClassificationManager = (TextClassificationManager) context.getSystemService(TextClassificationManager.class);
                int ordinal = ba4Var.ordinal();
                if (ordinal == 0) {
                    str = "edittext";
                } else {
                    if (ordinal != 1) {
                        g24.c();
                        return null;
                    }
                    str = "textview";
                }
                TextClassifier createTextClassificationSession = textClassificationManager.createTextClassificationSession(new TextClassificationContext.Builder(context.getPackageName(), str).build());
                rr3Var.f = createTextClassificationSession;
                return createTextClassificationSession;
            case 11:
                u42.R(obj);
                return ((bs3) obj2).b.a();
            case w17.c /* 12 */:
                u42.R(obj);
                return (SharedPreferences) ((gr4) ((c23) obj2).q).getValue();
            case 13:
                u42.R(obj);
                return ((l14) obj2).q.a.a();
            case 14:
                u42.R(obj);
                q72 q72Var = (q72) obj2;
                return Boolean.valueOf(q72Var != null ? q72Var.o() : true);
            case ho4.e /* 15 */:
                u42.R(obj);
                return (hc4) obj2;
            case 16:
                u42.R(obj);
                try {
                    return ((sl4) obj2).b.G();
                } catch (RuntimeException unused) {
                    return s31.o;
                }
            case 17:
                u42.R(obj);
                dx4 dx4Var = (dx4) obj2;
                kp0.M(dx4Var.d, dx4Var.c, new oj4(dx4Var, ne0Var, b2), 2);
                return t45Var;
            case 18:
                u42.R(obj);
                Bitmap decodeFile = BitmapFactory.decodeFile(((File) obj2).getPath());
                if (decodeFile != null) {
                    return new z8(decodeFile);
                }
                return null;
            default:
                u42.R(obj);
                return ((c75) obj2).b.a();
        }
    }
}
