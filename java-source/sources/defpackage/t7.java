package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class t7 {
    public static final List b = w70.R("com.whatsapp", "com.instagram.android", "org.telegram.messenger", "com.facebook.orca", "com.snapchat.android", "com.whatsapp.w4b", "com.facebook.katana", "com.discord", "jp.naver.line.android", "com.viber.voip", "com.tencent.mm", "com.kakao.talk", "org.thoughtcrime.securesms", "com.zhiliaoapp.musically", "com.twitter.android");
    public final Context a;

    public t7(Context context) {
        this.a = context;
    }

    public final String a(Intent intent) {
        ActivityInfo activityInfo;
        String str;
        ResolveInfo resolveActivity = this.a.getPackageManager().resolveActivity(intent, 65536);
        if (resolveActivity == null || (activityInfo = resolveActivity.activityInfo) == null || (str = activityInfo.packageName) == null || str.equals("android")) {
            return null;
        }
        return str;
    }

    public final List b() {
        Object obj;
        Iterator it = b.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (this.a.getPackageManager().getLaunchIntentForPackage((String) obj) != null) {
                break;
            }
        }
        String str = (String) obj;
        String a = a(new Intent("android.intent.action.DIAL"));
        if (str == null) {
            Uri parse = Uri.parse("smsto:");
            parse.getClass();
            str = a(new Intent("android.intent.action.SENDTO", parse));
        }
        Uri parse2 = Uri.parse("https://");
        parse2.getClass();
        return v70.q0(aq.u0(new String[]{a, str, a(new Intent("android.intent.action.VIEW", parse2)), a(new Intent("android.media.action.IMAGE_CAPTURE"))}));
    }
}
