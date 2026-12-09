package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.pm.ShortcutInfo;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.TransactionTooLargeException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class gn6 {
    public static final ExecutorService a() {
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new k91((byte) 3));
        newSingleThreadExecutor.getClass();
        return newSingleThreadExecutor;
    }

    public static final boolean b(RuntimeException runtimeException) {
        for (Throwable th : tb4.e0(runtimeException, new hc5((byte) 0))) {
            if ((th instanceof TransactionTooLargeException) || (th instanceof DeadObjectException)) {
                return true;
            }
        }
        return false;
    }

    public static final void c(je jeVar) {
        if (x92.j(Looper.myLooper(), Looper.getMainLooper())) {
            jeVar.a();
            return;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        ez3 ez3Var = new ez3();
        new Handler(Looper.getMainLooper()).post(new oc(jeVar, ez3Var, countDownLatch, (byte) 2));
        countDownLatch.await();
        RuntimeException runtimeException = (RuntimeException) ez3Var.o;
        if (runtimeException != null) {
            throw runtimeException;
        }
    }

    public static final Context d(Context context) {
        Object obj;
        Iterator it = tb4.e0(context, new hc5((byte) 1)).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((Context) obj) instanceof Activity) {
                break;
            }
        }
        Context context2 = (Context) obj;
        return context2 == null ? context : context2;
    }

    public static final List e(uk ukVar, List list) {
        ukVar.getClass();
        List<ShortcutInfo> J0 = v70.J0(list, new cd1((byte) 10));
        ArrayList arrayList = new ArrayList(w70.s(J0, 10));
        for (ShortcutInfo shortcutInfo : J0) {
            String id = shortcutInfo.getId();
            id.getClass();
            CharSequence shortLabel = shortcutInfo.getShortLabel();
            if (shortLabel == null && (shortLabel = shortcutInfo.getLongLabel()) == null) {
                shortLabel = "";
            }
            arrayList.add(new sn(id, ukVar, shortLabel.toString()));
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (!ko4.C(((sn) obj).c)) {
                arrayList2.add(obj);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            if (hashSet.add(((sn) obj2).c)) {
                arrayList3.add(obj2);
            }
        }
        return v70.K0(arrayList3, 4);
    }
}
