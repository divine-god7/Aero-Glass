package defpackage;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.bluetooth.BluetoothClass;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.telephony.TelephonyManager;
import android.text.TextPaint;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class c23 implements c54, ep4, di3, oe0, k04 {
    public final /* synthetic */ byte o;
    public Object p;
    public Object q;

    public c23(byte b) {
        this.o = b;
        switch (b) {
            case 13:
                n35 n35Var = w70.f;
                Float valueOf = Float.valueOf(0.0f);
                this.q = new gg(n35Var, valueOf, (lg) n35Var.a.k(valueOf), Long.MIN_VALUE, Long.MIN_VALUE, false);
                break;
            case 16:
                this.p = new AtomicInteger();
                this.q = new AtomicInteger();
                break;
            case 25:
                this.p = Collections.synchronizedMap(new WeakHashMap());
                this.q = Collections.synchronizedMap(new WeakHashMap());
                break;
            default:
                this.p = new b75(true);
                this.q = new b75(true);
                break;
        }
    }

    public static void D(LinkedHashMap linkedHashMap, BluetoothDevice bluetoothDevice, int i) {
        String str;
        wv0 wv0Var = wv0.y;
        try {
            str = bluetoothDevice.getAddress();
        } catch (SecurityException unused) {
            str = null;
        }
        if (str == null) {
            return;
        }
        if (i < 0 || i >= 101) {
            linkedHashMap.remove(str);
            return;
        }
        try {
            BluetoothClass bluetoothClass = bluetoothDevice.getBluetoothClass();
            if (bluetoothClass != null) {
                av6 av6Var = wv0.o;
                int majorDeviceClass = bluetoothClass.getMajorDeviceClass();
                int deviceClass = bluetoothClass.getDeviceClass();
                av6Var.getClass();
                if (majorDeviceClass == 256) {
                    wv0Var = wv0.w;
                } else if (majorDeviceClass == 512) {
                    wv0Var = wv0.x;
                } else if (majorDeviceClass == 1024) {
                    if (deviceClass != 1044 && deviceClass != 1052) {
                        if (deviceClass == 1056) {
                            wv0Var = wv0.v;
                        } else if (deviceClass != 1064) {
                            wv0Var = wv0.p;
                        }
                    }
                    wv0Var = wv0.q;
                } else if (majorDeviceClass != 1280) {
                    if (majorDeviceClass == 1792) {
                        wv0Var = wv0.r;
                    }
                } else if ((deviceClass & 64) != 0) {
                    wv0Var = wv0.s;
                } else if ((deviceClass & 128) != 0) {
                    wv0Var = wv0.t;
                } else {
                    int i2 = deviceClass & 60;
                    if (i2 == 4 || i2 == 8) {
                        wv0Var = wv0.u;
                    }
                }
            }
        } catch (SecurityException unused2) {
        }
        linkedHashMap.put(str, new tv0(wv0Var, i));
    }

    public int A(int i) {
        switch (this.o) {
            case 11:
                TextPaint textPaint = (TextPaint) this.q;
                CharSequence charSequence = (CharSequence) this.p;
                return textPaint.getTextRunCursor(charSequence, 0, charSequence.length(), false, i, 2);
        }
        do {
            i = ((uh) this.q).o(i);
            if (i == -1) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.p).charAt(i)));
        return i;
    }

    public void B(int i, long j) {
        SharedPreferences.Editor edit = ((SharedPreferences) ((gr4) this.q).getValue()).edit();
        edit.getClass();
        edit.putInt("putOffVersion", i);
        edit.putLong("putOffUntil", j);
        edit.apply();
    }

    public void C() {
        zm4 zm4Var = (zm4) this.p;
        lg lgVar = null;
        if (zm4Var != null) {
            zm4Var.e(null);
        }
        this.q = new gg(w70.f, Float.valueOf(0.0f), lgVar, 60);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void E(float f, tu0 tu0Var, ai0 ai0Var) {
        if (f <= tu0Var.D(1.0f)) {
            return;
        }
        xi4 x = x92.x();
        ne0 ne0Var = null;
        Object[] objArr = 0;
        bg1 e = x != null ? x.e() : null;
        xi4 I = x92.I(x);
        try {
            float floatValue = ((Number) ((gg) this.q).p.getValue()).floatValue();
            zm4 zm4Var = (zm4) this.p;
            if (zm4Var != null) {
                zm4Var.e(null);
            }
            gg ggVar = (gg) this.q;
            if (ggVar.t) {
                this.q = o35.D(ggVar, floatValue - f, 0.0f, 30);
            } else {
                this.q = new gg(w70.f, Float.valueOf(-f), objArr == true ? 1 : 0, 60);
            }
            this.p = kp0.M(ai0Var, null, new ej((Object) this, ne0Var, (byte) 10), 3);
            x92.Z(x, I, e);
        } catch (Throwable th) {
            x92.Z(x, I, e);
            throw th;
        }
    }

    public boolean F() {
        boolean isDeviceVoiceCapable;
        TelephonyManager telephonyManager = (TelephonyManager) this.q;
        if (telephonyManager == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT < 35) {
            return telephonyManager.isVoiceCapable();
        }
        isDeviceVoiceCapable = telephonyManager.isDeviceVoiceCapable();
        return isDeviceVoiceCapable;
    }

    public int G(int i) {
        return ((AudioManager) this.p).getStreamVolume(i);
    }

    public void H(boolean z, Status status) {
        HashMap hashMap;
        HashMap hashMap2;
        synchronized (((Map) this.p)) {
            hashMap = new HashMap((Map) this.p);
        }
        synchronized (((Map) this.q)) {
            hashMap2 = new HashMap((Map) this.q);
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            if (z || ((Boolean) entry.getValue()).booleanValue()) {
                entry.getKey().getClass();
                kp.x();
                return;
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            if (z || ((Boolean) entry2.getValue()).booleanValue()) {
                ((ms4) entry2.getKey()).a(new ih(status));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00bc A[Catch: all -> 0x00bd, TRY_ENTER, TryCatch #6 {all -> 0x00bd, blocks: (B:61:0x00bc, B:62:0x00bf, B:63:0x00d7), top: B:59:0x00ba }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00bf A[Catch: all -> 0x00bd, TryCatch #6 {all -> 0x00bd, blocks: (B:61:0x00bc, B:62:0x00bf, B:63:0x00d7), top: B:59:0x00ba }] */
    @Override // defpackage.c54
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public defpackage.b54 a(java.lang.String r8) {
        /*
            Method dump skipped, instructions count: 220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c23.a(java.lang.String):b54");
    }

    @Override // defpackage.k04
    public void accept(Object obj, Object obj2) {
        int i = ju6.j;
        ot6 ot6Var = new ot6((ms4) obj2);
        zu6 zu6Var = (zu6) ((cv6) obj).s();
        String[] strArr = (String[]) this.q;
        String str = (String) this.p;
        Parcel I = zu6Var.I();
        gz5.c(I, ot6Var);
        I.writeString(str);
        I.writeInt(0);
        I.writeStringArray(strArr);
        I.writeByteArray(null);
        zu6Var.K(I, 1);
    }

    @Override // defpackage.ep4
    public fp4 apply() {
        return ((ul2) this.p).e(this.q);
    }

    @Override // defpackage.c54
    public boolean b() {
        return ((c54) this.p).b();
    }

    @Override // defpackage.di3
    public List c(Integer num) {
        List c = ((di3) this.p).c(null);
        fi4 fi4Var = (fi4) this.q;
        int i = fi4Var.v;
        return i < 0 ? c : v70.F0(yr6.b(fi4Var, num, i, Integer.valueOf(fi4Var.F(fi4Var.b, i))), c);
    }

    @Override // defpackage.di3
    public boolean d() {
        return ((di3) this.p).d();
    }

    @Override // defpackage.ep4
    public boolean e() {
        return true;
    }

    @Override // defpackage.ep4
    public boolean f(tu3 tu3Var) {
        return true;
    }

    @Override // defpackage.oe0
    public Object g(t67 t67Var) {
        Exception g = t67Var.g();
        if (g != null) {
            int i = 0;
            while (true) {
                Object[] objArr = {k55.class, ih.class, ih.class};
                while (i < 3) {
                    Object obj = objArr[i];
                    if (obj instanceof Class) {
                        if (((Class) obj).isInstance(g)) {
                            break;
                        }
                        i++;
                    } else {
                        if (obj.equals(g)) {
                            break;
                        }
                        i++;
                    }
                }
                ay6 ay6Var = (ay6) this.q;
                ju6 ju6Var = (ju6) this.p;
                if (i == 0) {
                    return ju6Var.c(ay6Var.t());
                }
                if (i != 1) {
                    if (i != 2) {
                        break;
                    }
                    Status status = ((ih) g).o;
                    if (status.o != 17) {
                        i = 3;
                    } else {
                        ed0 ed0Var = status.r;
                        if (ed0Var != null && ed0Var.p == 26) {
                            return ju6Var.c(ay6Var.t());
                        }
                    }
                } else {
                    if (((ih) g).o.o == 29514) {
                        return ju6Var.c(ay6Var.t());
                    }
                    i = 2;
                }
            }
        }
        return t67Var;
    }

    public float h(float f) {
        ArrayList arrayList = (ArrayList) this.q;
        ArrayList arrayList2 = (ArrayList) this.p;
        if (f <= ((Number) v70.v0(arrayList2)).floatValue()) {
            return ((Number) v70.v0(arrayList)).floatValue();
        }
        if (f >= ((Number) v70.C0(arrayList2)).floatValue()) {
            return ((Number) v70.C0(arrayList)).floatValue();
        }
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i = -1;
                break;
            }
            Object obj = arrayList2.get(i2);
            i2++;
            if (((Number) obj).floatValue() > f) {
                break;
            }
            i++;
        }
        int i3 = i - 1;
        return ((((Number) arrayList.get(i)).floatValue() - ((Number) arrayList.get(i3)).floatValue()) * ((f - ((Number) arrayList2.get(i3)).floatValue()) / (((Number) arrayList2.get(i)).floatValue() - ((Number) arrayList2.get(i3)).floatValue()))) + ((Number) arrayList.get(i3)).floatValue();
    }

    public void i() {
        String str = (String) this.p;
        try {
            new File((File) ((q71) this.q).c, str).createNewFile();
        } catch (IOException e) {
            Log.e("FirebaseCrashlytics", "Error creating marker: ".concat(str), e);
        }
    }

    public boolean j() {
        return ((AudioManager) this.p).isVolumeFixed();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.google.android.datatransport.cct.CctBackendFactory k(java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c23.k(java.lang.String):com.google.android.datatransport.cct.CctBackendFactory");
    }

    public Map l() {
        return (LinkedHashMap) this.q;
    }

    public List m() {
        return (List) this.p;
    }

    public String n(String str) {
        String str2 = (String) this.q;
        Resources resources = (Resources) this.p;
        int identifier = resources.getIdentifier(str, "string", str2);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }

    public boolean o() {
        Context context = (Context) this.p;
        String str = (String) this.q;
        if (str == null) {
            str = "android.permission.BLUETOOTH";
        }
        return o35.y(context, str) == 0;
    }

    public boolean p(int i, long j) {
        gr4 gr4Var = (gr4) this.q;
        return ((SharedPreferences) gr4Var.getValue()).getInt("putOffVersion", -1) == i && j < ((SharedPreferences) gr4Var.getValue()).getLong("putOffUntil", 0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object q(defpackage.ne0 r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof defpackage.is3
            if (r0 == 0) goto L13
            r0 = r6
            is3 r0 = (defpackage.is3) r0
            int r1 = r0.t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.t = r1
            goto L1a
        L13:
            is3 r0 = new is3
            pe0 r6 = (defpackage.pe0) r6
            r0.<init>(r5, r6)
        L1a:
            java.lang.Object r6 = r0.r
            int r1 = r0.t
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L2e
            if (r1 != r3) goto L28
            defpackage.u42.R(r6)
            goto L47
        L28:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r5)
            return r2
        L2e:
            defpackage.u42.R(r6)
            java.lang.Object r6 = r5.p
            th0 r6 = (defpackage.th0) r6
            j8 r1 = new j8
            r4 = 12
            r1.<init>(r5, r2, r4)
            r0.t = r3
            java.lang.Object r5 = defpackage.kp0.Z(r6, r1, r0)
            bi0 r6 = defpackage.bi0.o
            if (r5 != r6) goto L47
            return r6
        L47:
            t45 r5 = defpackage.t45.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c23.q(ne0):java.lang.Object");
    }

    public int r(int i) {
        return ((AudioManager) this.p).getStreamMaxVolume(i);
    }

    public int s(int i) {
        return ((AudioManager) this.p).getStreamMinVolume(i);
    }

    public int t() {
        return ((AudioManager) this.p).getMode();
    }

    public String toString() {
        switch (this.o) {
            case u42.s /* 0 */:
                ki0 ki0Var = new ki0(c23.class.getSimpleName());
                j23 j23Var = (j23) this.p;
                byte b = 15;
                boolean z = false;
                if (j23Var != null) {
                    String obj = j23Var.toString();
                    int length = obj.length();
                    int i = 0;
                    while (true) {
                        if (i < length) {
                            char charAt = obj.charAt(i);
                            if (charAt < 'A' || charAt > 'Z') {
                                i++;
                            } else {
                                char[] charArray = obj.toCharArray();
                                while (i < length) {
                                    char c = charArray[i];
                                    if (c >= 'A' && c <= 'Z') {
                                        charArray[i] = (char) (c ^ ' ');
                                    }
                                    i++;
                                }
                                obj = String.valueOf(charArray);
                            }
                        }
                    }
                    ki0 ki0Var2 = new ki0(b, z);
                    ((ki0) ki0Var.r).p = ki0Var2;
                    ki0Var.r = ki0Var2;
                    ki0Var2.r = obj;
                    ki0Var2.q = "keyStrength";
                }
                if (((xv6) this.q) != null) {
                    ki0 ki0Var3 = new ki0(b, z);
                    ((ki0) ki0Var.r).p = ki0Var3;
                    ki0Var.r = ki0Var3;
                    ki0Var3.r = "keyEquivalence";
                }
                return ki0Var.toString();
            default:
                return super.toString();
        }
    }

    public int u(int i) {
        switch (this.o) {
            case 11:
                TextPaint textPaint = (TextPaint) this.q;
                CharSequence charSequence = (CharSequence) this.p;
                return textPaint.getTextRunCursor(charSequence, 0, charSequence.length(), false, i, 0);
        }
        do {
            i = ((uh) this.q).l(i);
            if (i == -1) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.p).charAt(i - 1)));
        return i;
    }

    public int v(int i) {
        switch (this.o) {
            case 11:
                TextPaint textPaint = (TextPaint) this.q;
                CharSequence charSequence = (CharSequence) this.p;
                int textRunCursor = textPaint.getTextRunCursor(charSequence, 0, charSequence.length(), false, i, 0);
                if (textRunCursor == -1 || ((TextPaint) this.q).getTextRunCursor(charSequence, 0, charSequence.length(), false, textRunCursor, 0) == -1) {
                    return -1;
                }
                return textRunCursor;
            default:
                CharSequence charSequence2 = (CharSequence) this.p;
                do {
                    i = ((uh) this.q).l(i);
                    if (i == -1 || i == charSequence2.length()) {
                        return -1;
                    }
                } while (Character.isWhitespace(charSequence2.charAt(i)));
                return i;
        }
    }

    public void w(int i, Bundle bundle) {
        Locale locale = Locale.US;
        String str = "Analytics listener received message. ID: " + i + ", Extras: " + bundle;
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", str, null);
        }
        String string = bundle.getString("name");
        if (string != null) {
            Bundle bundle2 = bundle.getBundle("params");
            if (bundle2 == null) {
                bundle2 = new Bundle();
            }
            e5 e5Var = "clx".equals(bundle2.getString("_o")) ? (ki0) this.p : (k44) this.q;
            if (e5Var == null) {
                return;
            }
            e5Var.b(string, bundle2);
        }
    }

    public String x() {
        String str = (String) this.q;
        if (str == null || o()) {
            return null;
        }
        return str;
    }

    public void y(wb3 wb3Var) {
        NotificationManager notificationManager = (NotificationManager) this.q;
        if (notificationManager.areNotificationsEnabled()) {
            notificationManager.createNotificationChannel(new NotificationChannel("screen_recording", ((Context) this.p).getString(2131755078), 2));
            wb3Var.q.icon = 2131165290;
            wb3Var.c(16);
            wb3Var.r = true;
            notificationManager.notify(2702, wb3Var.a());
        }
    }

    public int z(int i) {
        switch (this.o) {
            case 11:
                TextPaint textPaint = (TextPaint) this.q;
                CharSequence charSequence = (CharSequence) this.p;
                int textRunCursor = textPaint.getTextRunCursor(charSequence, 0, charSequence.length(), false, i, 2);
                if (textRunCursor == -1 || ((TextPaint) this.q).getTextRunCursor(charSequence, 0, charSequence.length(), false, textRunCursor, 2) == -1) {
                    return -1;
                }
                return textRunCursor;
        }
        do {
            i = ((uh) this.q).o(i);
            if (i == -1 || i == 0) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.p).charAt(i - 1)));
        return i;
    }

    public /* synthetic */ c23(Object obj, byte b) {
        this.o = b;
        this.q = null;
        this.p = obj;
    }

    public /* synthetic */ c23(Object obj, Object obj2, byte b) {
        this.o = b;
        this.p = obj;
        this.q = obj2;
    }

    public c23(wh6 wh6Var) {
        this.o = (byte) 26;
        this.q = new Handler(Looper.getMainLooper());
        this.p = wh6Var;
    }

    public c23(ki6 ki6Var, String str) {
        this.o = (byte) 27;
        this.p = str;
        this.q = ki6Var;
    }

    public /* synthetic */ c23(byte b, boolean z) {
        this.o = b;
    }

    public c23(Context context, byte b) {
        this.o = b;
        switch (b) {
            case 19:
                this.p = context;
                this.q = (NotificationManager) context.getSystemService(NotificationManager.class);
                break;
            case 20:
            default:
                v7 v7Var = v7.v;
                w7 w7Var = w7.v;
                this.p = context;
                this.q = Build.VERSION.SDK_INT >= 31 ? "android.permission.BLUETOOTH_CONNECT" : null;
                break;
            case 21:
                o35.t(context);
                Resources resources = context.getResources();
                this.p = resources;
                this.q = resources.getResourcePackageName(2131755066);
                break;
        }
    }

    public c23(f33 f33Var, c54 c54Var) {
        this.o = (byte) 4;
        c54Var.getClass();
        this.q = f33Var;
        this.p = c54Var;
    }

    public c23(wv1 wv1Var) {
        this.o = (byte) 18;
        lq0 lq0Var = vw0.a;
        bq0 bq0Var = bq0.q;
        bq0Var.getClass();
        this.p = bq0Var;
        this.q = new gr4(wv1Var);
    }

    public c23(Context context, vb vbVar) {
        this.o = (byte) 2;
        vbVar.getClass();
        this.p = context;
        this.q = vbVar;
    }

    public c23(dm3[] dm3VarArr) {
        this.o = (byte) 20;
        ArrayList arrayList = new ArrayList(dm3VarArr.length);
        for (dm3 dm3Var : dm3VarArr) {
            arrayList.add(Float.valueOf(((Number) dm3Var.o).intValue()));
        }
        this.p = arrayList;
        ArrayList arrayList2 = new ArrayList(dm3VarArr.length);
        for (dm3 dm3Var2 : dm3VarArr) {
            arrayList2.add(Float.valueOf(((Number) dm3Var2.p).floatValue()));
        }
        this.q = arrayList2;
    }

    public c23(qh qhVar) {
        this.o = (byte) 9;
        this.p = qhVar;
        l31 l31Var = new l31(qhVar);
        this.q = l31Var;
        qhVar.addTextChangedListener(l31Var);
        if (c31.b == null) {
            synchronized (c31.a) {
                try {
                    if (c31.b == null) {
                        c31 c31Var = new c31();
                        try {
                            c31.c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, c31.class.getClassLoader());
                        } catch (Throwable unused) {
                        }
                        c31.b = c31Var;
                    }
                } finally {
                }
            }
        }
        qhVar.setEditableFactory(c31.b);
    }

    public c23(List list, LinkedHashMap linkedHashMap) {
        this.o = (byte) 23;
        list.getClass();
        this.p = list;
        this.q = linkedHashMap;
    }

    @Override // defpackage.ep4
    public void cancel() {
    }
}
