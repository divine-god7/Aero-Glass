package defpackage;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ja0 {
    public final LinkedHashMap a = new LinkedHashMap();
    public final LinkedHashMap b = new LinkedHashMap();
    public final LinkedHashMap c = new LinkedHashMap();
    public final ArrayList d = new ArrayList();
    public final transient LinkedHashMap e = new LinkedHashMap();
    public final LinkedHashMap f = new LinkedHashMap();
    public final Bundle g = new Bundle();
    public final /* synthetic */ la0 h;

    public ja0(la0 la0Var) {
        this.h = la0Var;
    }

    public final boolean a(int i, int i2, Intent intent) {
        String str = (String) this.a.get(Integer.valueOf(i));
        if (str == null) {
            return false;
        }
        m3 m3Var = (m3) this.e.get(str);
        if ((m3Var != null ? m3Var.a : null) != null) {
            ArrayList arrayList = this.d;
            if (arrayList.contains(str)) {
                m3Var.a.b(m3Var.b.G(intent, i2));
                arrayList.remove(str);
                return true;
            }
        }
        this.f.remove(str);
        this.g.putParcelable(str, new b3(intent, i2));
        return true;
    }

    public final void b(final int i, d7 d7Var, Object obj) {
        Bundle bundle;
        final int i2;
        la0 la0Var = this.h;
        final k44 A = d7Var.A(la0Var, obj);
        final byte b = 0;
        if (A != null) {
            new Handler(Looper.getMainLooper()).post(new Runnable(this) { // from class: ia0
                public final /* synthetic */ ja0 p;

                {
                    this.p = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    Object obj2 = A;
                    int i3 = i;
                    ja0 ja0Var = this.p;
                    switch (b2) {
                        case u42.s /* 0 */:
                            Object obj3 = ((k44) obj2).o;
                            String str = (String) ja0Var.a.get(Integer.valueOf(i3));
                            if (str != null) {
                                m3 m3Var = (m3) ja0Var.e.get(str);
                                if ((m3Var != null ? m3Var.a : null) != null) {
                                    c3 c3Var = m3Var.a;
                                    if (ja0Var.d.remove(str)) {
                                        c3Var.b(obj3);
                                        break;
                                    }
                                } else {
                                    ja0Var.g.remove(str);
                                    ja0Var.f.put(str, obj3);
                                    break;
                                }
                            }
                            break;
                        default:
                            ja0Var.a(i3, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) obj2));
                            break;
                    }
                }
            });
            return;
        }
        Intent l = d7Var.l(la0Var, obj);
        if (l.getExtras() != null) {
            Bundle extras = l.getExtras();
            extras.getClass();
            if (extras.getClassLoader() == null) {
                l.setExtrasClassLoader(la0Var.getClassLoader());
            }
        }
        if (l.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
            bundle = l.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            l.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
        } else {
            bundle = null;
        }
        Bundle bundle2 = bundle;
        if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(l.getAction())) {
            String[] stringArrayExtra = l.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
            if (stringArrayExtra == null) {
                stringArrayExtra = new String[0];
            }
            x2.c0(la0Var, stringArrayExtra, i);
            return;
        }
        if (!"androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(l.getAction())) {
            x2.d0(la0Var, l, i, bundle2);
            return;
        }
        d92 d92Var = (d92) l.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
        try {
            d92Var.getClass();
            i2 = i;
            try {
                x2.e0(la0Var, d92Var.d(), i2, d92Var.a(), d92Var.b(), d92Var.c(), bundle2);
            } catch (IntentSender.SendIntentException e) {
                e = e;
                final IntentSender.SendIntentException sendIntentException = e;
                final byte b2 = 1;
                new Handler(Looper.getMainLooper()).post(new Runnable(this) { // from class: ia0
                    public final /* synthetic */ ja0 p;

                    {
                        this.p = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        Object obj2 = sendIntentException;
                        int i3 = i2;
                        ja0 ja0Var = this.p;
                        switch (b22) {
                            case u42.s /* 0 */:
                                Object obj3 = ((k44) obj2).o;
                                String str = (String) ja0Var.a.get(Integer.valueOf(i3));
                                if (str != null) {
                                    m3 m3Var = (m3) ja0Var.e.get(str);
                                    if ((m3Var != null ? m3Var.a : null) != null) {
                                        c3 c3Var = m3Var.a;
                                        if (ja0Var.d.remove(str)) {
                                            c3Var.b(obj3);
                                            break;
                                        }
                                    } else {
                                        ja0Var.g.remove(str);
                                        ja0Var.f.put(str, obj3);
                                        break;
                                    }
                                }
                                break;
                            default:
                                ja0Var.a(i3, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) obj2));
                                break;
                        }
                    }
                });
            }
        } catch (IntentSender.SendIntentException e2) {
            e = e2;
            i2 = i;
        }
    }

    public final void c(String str) {
        LinkedHashMap linkedHashMap = this.b;
        if (((Integer) linkedHashMap.get(str)) != null) {
            return;
        }
        l3 l3Var = new l3((byte) 0);
        Iterator it = new nd0(new xh1(l3Var, new e6(l3Var, (byte) 26))).iterator();
        while (it.hasNext()) {
            Number number = (Number) it.next();
            Integer valueOf = Integer.valueOf(number.intValue());
            LinkedHashMap linkedHashMap2 = this.a;
            if (!linkedHashMap2.containsKey(valueOf)) {
                int intValue = number.intValue();
                linkedHashMap2.put(Integer.valueOf(intValue), str);
                linkedHashMap.put(str, Integer.valueOf(intValue));
                return;
            }
        }
        kp.g("Sequence contains no element matching the predicate.");
    }

    public final void d(String str) {
        Integer num;
        str.getClass();
        if (!this.d.contains(str) && (num = (Integer) this.b.remove(str)) != null) {
            this.a.remove(num);
        }
        this.e.remove(str);
        LinkedHashMap linkedHashMap = this.f;
        if (linkedHashMap.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + linkedHashMap.get(str));
            linkedHashMap.remove(str);
        }
        Bundle bundle = this.g;
        if (bundle.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + ((b3) w70.H(bundle, str, b3.class)));
            bundle.remove(str);
        }
        LinkedHashMap linkedHashMap2 = this.c;
        n3 n3Var = (n3) linkedHashMap2.get(str);
        if (n3Var != null) {
            ArrayList arrayList = n3Var.b;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                n3Var.a.f((zq2) obj);
            }
            arrayList.clear();
            linkedHashMap2.remove(str);
        }
    }
}
