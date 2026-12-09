package defpackage;

import android.app.Activity;
import android.content.Intent;
import com.siddastic.launcher.HomeActivity;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class a22 {
    public static final ArrayList a = new ArrayList();

    public static void a(HomeActivity homeActivity) {
        a80.l0(a, new aw1(homeActivity, (byte) 3));
    }

    public static void b(HomeActivity homeActivity) {
        Intent intent;
        jq1 jq1Var = new jq1((byte) 15);
        ArrayList arrayList = a;
        a80.l0(arrayList, jq1Var);
        Intent intent2 = homeActivity.getIntent();
        if (intent2 != null && intent2.hasCategory("android.intent.category.HOME")) {
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                Activity activity = (Activity) ((WeakReference) obj).get();
                if (activity != null) {
                    arrayList2.add(activity);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            int size2 = arrayList2.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList2.get(i3);
                i3++;
                Activity activity2 = (Activity) obj2;
                if (activity2 != homeActivity && !activity2.isFinishing() && ((intent = activity2.getIntent()) == null || !intent.hasCategory("android.intent.category.HOME"))) {
                    arrayList3.add(obj2);
                }
            }
            int size3 = arrayList3.size();
            while (i < size3) {
                Object obj3 = arrayList3.get(i);
                i++;
                ((Activity) obj3).finishAndRemoveTask();
            }
        }
        arrayList.add(new WeakReference(homeActivity));
    }
}
