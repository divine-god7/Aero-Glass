package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class x8 implements x32 {
    public static final List c = w70.R("org.adw.launcher.THEMES", "com.novalauncher.THEME");
    public final Context a;
    public final ki0 b = new ki0(new w8(this));

    public x8(Context context) {
        this.a = context;
        d57.a(context, new e6(this, (byte) 1));
    }

    @Override // defpackage.x32
    public final List a() {
        Context context;
        int i;
        List list = c;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            context = this.a;
            i = 0;
            if (!hasNext) {
                break;
            }
            List<ResolveInfo> queryIntentActivities = context.getPackageManager().queryIntentActivities(new Intent((String) it.next()), 0);
            queryIntentActivities.getClass();
            a80.k0(arrayList, queryIntentActivities);
        }
        ArrayList arrayList2 = new ArrayList(w70.s(arrayList, 10));
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ResolveInfo resolveInfo = (ResolveInfo) obj;
            String str = resolveInfo.activityInfo.packageName;
            str.getClass();
            arrayList2.add(new u32(str, resolveInfo.loadLabel(context.getPackageManager()).toString()));
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            if (hashSet.add(((u32) obj2).a())) {
                arrayList3.add(obj2);
            }
        }
        return v70.J0(arrayList3, new cd1((byte) 6));
    }
}
