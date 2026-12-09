package defpackage;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class ez5 {
    public static final ab0 a = new ab0(-1173688084, false, new db0((byte) 20));
    public static final ab0 b = new ab0(1789336931, false, new db0((byte) 21));

    public static ArrayList a(Context context) {
        List<ActivityManager.RunningAppProcessInfo> list;
        context.getClass();
        int i = context.getApplicationInfo().uid;
        String str = context.getApplicationInfo().processName;
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager == null || (list = activityManager.getRunningAppProcesses()) == null) {
            list = s31.o;
        }
        ArrayList t0 = v70.t0(list);
        ArrayList arrayList = new ArrayList();
        int size = t0.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = t0.get(i3);
            i3++;
            if (((ActivityManager.RunningAppProcessInfo) obj).uid == i) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(w70.s(arrayList, 10));
        int size2 = arrayList.size();
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) obj2;
            String str2 = runningAppProcessInfo.processName;
            str2.getClass();
            arrayList2.add(new rv3(str2, runningAppProcessInfo.pid, runningAppProcessInfo.importance, x92.j(runningAppProcessInfo.processName, str)));
        }
        return arrayList2;
    }

    public static rv3 b(Context context) {
        Object obj;
        String processName;
        context.getClass();
        int myPid = Process.myPid();
        ArrayList a2 = a(context);
        int size = a2.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = a2.get(i);
            i++;
            if (((rv3) obj).b == myPid) {
                break;
            }
        }
        rv3 rv3Var = (rv3) obj;
        if (rv3Var != null) {
            return rv3Var;
        }
        if (Build.VERSION.SDK_INT > 33) {
            processName = Process.myProcessName();
            processName.getClass();
        } else {
            processName = Application.getProcessName();
            if (processName == null) {
                processName = jz5.b;
                if (processName == null) {
                    processName = Application.getProcessName();
                    jz5.b = processName;
                }
                if (processName == null) {
                    processName = "";
                }
            }
        }
        return new rv3(processName, myPid, 0, false);
    }
}
