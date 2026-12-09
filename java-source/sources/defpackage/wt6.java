package defpackage;

import android.content.ClipData;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class wt6 {
    public static final Intent a(PackageManager packageManager, String str, String str2, Uri uri) {
        List<ResolveInfo> queryIntentActivities;
        List<ResolveInfo> queryIntentActivities2;
        PackageManager.ResolveInfoFlags of;
        PackageManager.ResolveInfoFlags of2;
        str.getClass();
        StringBuilder sb = new StringBuilder("subject=");
        sb.append(Uri.encode(str));
        if (str2 != null) {
            sb.append("&body=");
            sb.append(Uri.encode(str2));
        }
        Uri parse = Uri.parse("mailto:sid5173@proton.me?".concat(sb.toString()));
        parse.getClass();
        Intent putExtra = new Intent("android.intent.action.SENDTO", parse).putExtra("android.intent.extra.EMAIL", new String[]{"sid5173@proton.me"}).putExtra("android.intent.extra.SUBJECT", str);
        if (str2 != null) {
            putExtra.putExtra("android.intent.extra.TEXT", str2);
        }
        putExtra.getClass();
        if (uri != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                of2 = PackageManager.ResolveInfoFlags.of(0L);
                queryIntentActivities = packageManager.queryIntentActivities(putExtra, of2);
                queryIntentActivities.getClass();
            } else {
                queryIntentActivities = packageManager.queryIntentActivities(putExtra, 0);
                queryIntentActivities.getClass();
            }
            List<ResolveInfo> list = queryIntentActivities;
            ArrayList arrayList = new ArrayList(w70.s(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((ResolveInfo) it.next()).activityInfo.packageName);
            }
            List<String> q0 = v70.q0(arrayList);
            ArrayList arrayList2 = new ArrayList(w70.s(q0, 10));
            for (String str3 : q0) {
                Intent addFlags = new Intent("android.intent.action.SEND").setType("application/zip").putExtra("android.intent.extra.EMAIL", new String[]{"sid5173@proton.me"}).putExtra("android.intent.extra.SUBJECT", str).putExtra("android.intent.extra.STREAM", uri).addFlags(1);
                addFlags.getClass();
                if (str2 != null) {
                    addFlags.putExtra("android.intent.extra.TEXT", str2);
                }
                addFlags.setClipData(ClipData.newRawUri(uri.getLastPathSegment(), uri));
                arrayList2.add(addFlags.setPackage(str3));
            }
            ArrayList arrayList3 = new ArrayList();
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                Intent intent = (Intent) obj;
                intent.getClass();
                if (Build.VERSION.SDK_INT >= 33) {
                    of = PackageManager.ResolveInfoFlags.of(0L);
                    queryIntentActivities2 = packageManager.queryIntentActivities(intent, of);
                    queryIntentActivities2.getClass();
                } else {
                    queryIntentActivities2 = packageManager.queryIntentActivities(intent, 0);
                    queryIntentActivities2.getClass();
                }
                if (!queryIntentActivities2.isEmpty()) {
                    arrayList3.add(obj);
                }
            }
            int size2 = arrayList3.size();
            if (size2 != 0) {
                if (size2 != 1) {
                    Intent addFlags2 = Intent.createChooser((Intent) v70.v0(arrayList3), null).putExtra("android.intent.extra.INITIAL_INTENTS", (Parcelable[]) v70.r0(arrayList3, 1).toArray(new Intent[0])).addFlags(1);
                    addFlags2.getClass();
                    return addFlags2;
                }
                Object H0 = v70.H0(arrayList3);
                H0.getClass();
                return (Intent) H0;
            }
        }
        return putExtra;
    }
}
