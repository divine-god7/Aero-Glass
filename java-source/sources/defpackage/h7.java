package defpackage;

import android.app.job.JobParameters;
import android.appwidget.AppWidgetHostView;
import android.appwidget.AppWidgetProviderInfo;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Process;
import android.os.StrictMode;
import android.util.LongSparseArray;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class h7 implements Runnable {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;

    public /* synthetic */ h7(Object obj, Object obj2, byte b) {
        this.o = b;
        this.p = obj;
        this.q = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.o;
        Object obj = this.q;
        Object obj2 = this.p;
        switch (b) {
            case u42.s /* 0 */:
                i7.b((k7) obj2, (LongSparseArray) obj);
                break;
            case 1:
                ke keVar = (ke) obj2;
                keVar.a.a();
                keVar.k = false;
                for (Map.Entry entry : ((LinkedHashMap) obj).entrySet()) {
                    int intValue = ((Number) entry.getKey()).intValue();
                    AppWidgetHostView appWidgetHostView = (AppWidgetHostView) entry.getValue();
                    ConcurrentHashMap concurrentHashMap = keVar.g;
                    AppWidgetProviderInfo appWidgetProviderInfo = (AppWidgetProviderInfo) concurrentHashMap.get(Integer.valueOf(intValue));
                    if (appWidgetProviderInfo == null) {
                        appWidgetProviderInfo = keVar.b.getAppWidgetInfo(intValue);
                        Integer valueOf = Integer.valueOf(intValue);
                        if (appWidgetProviderInfo != null) {
                            concurrentHashMap.put(valueOf, appWidgetProviderInfo);
                        } else {
                            concurrentHashMap.remove(valueOf);
                        }
                    }
                    if (appWidgetProviderInfo != null) {
                        keVar.s(appWidgetHostView, intValue, appWidgetProviderInfo);
                    }
                }
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((qi0) obj2).c((String) obj, Boolean.FALSE);
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                el0 el0Var = (el0) obj2;
                Runnable runnable = (Runnable) obj;
                Process.setThreadPriority(el0Var.c);
                StrictMode.ThreadPolicy threadPolicy = el0Var.d;
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                runnable.run();
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                k44 k44Var = (k44) obj;
                try {
                    Object call = ((Callable) obj2).call();
                    pr0 pr0Var = (pr0) k44Var.o;
                    if (call == null) {
                        call = f1.u;
                    }
                    if (f1.t.b(pr0Var, null, call)) {
                        f1.d(pr0Var);
                        break;
                    }
                } catch (Exception e) {
                    k44Var.t(e);
                    return;
                }
                break;
            case 5:
                c5 c5Var = (c5) obj;
                FirebaseAnalytics firebaseAnalytics = (FirebaseAnalytics) ((l91) obj2).d.getValue();
                if (firebaseAnalytics != null) {
                    try {
                        Bundle bundle = new Bundle();
                        for (Map.Entry entry2 : c5Var.b.entrySet()) {
                            String str = (String) entry2.getKey();
                            Object value = entry2.getValue();
                            if (value instanceof Long) {
                                bundle.putLong(str, ((Number) value).longValue());
                            } else if (value instanceof Integer) {
                                bundle.putLong(str, ((Number) value).intValue());
                            } else if (value instanceof Double) {
                                bundle.putDouble(str, ((Number) value).doubleValue());
                            } else {
                                bundle.putString(str, value.toString());
                            }
                        }
                        String str2 = c5Var.a;
                        a86 a86Var = firebaseAnalytics.a;
                        a86Var.getClass();
                        a86Var.a(new n56(a86Var, (String) null, str2, bundle, false));
                        break;
                    } catch (RuntimeException unused) {
                        return;
                    }
                }
                break;
            case 6:
                ((x30) obj2).D((pu1) obj);
                break;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                int i = JobInfoSchedulerService.o;
                ((JobInfoSchedulerService) obj2).jobFinished((JobParameters) obj, false);
                break;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                try {
                    i25.a().d.a(((e14) obj2).h.a.b(jv3.q), 1);
                } catch (Exception unused2) {
                }
                countDownLatch.countDown();
                break;
            default:
                ((uh) obj2).n((Typeface) obj);
                break;
        }
    }
}
