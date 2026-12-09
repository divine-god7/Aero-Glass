package defpackage;

import android.R;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.hardware.display.DisplayManager;
import android.hardware.display.VirtualDisplay;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaRecorder;
import android.media.projection.MediaProjection;
import android.os.Build;
import android.util.Log;
import android.view.Display;
import com.siddastic.launcher.core.data.record.ScreenRecordService;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.function.Predicate;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class sh implements na0 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public sh(z90 z90Var, na0 na0Var) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        Set<yu0> set = z90Var.c;
        Set set2 = z90Var.g;
        for (yu0 yu0Var : set) {
            byte b = yu0Var.c;
            byte b2 = yu0Var.b;
            boolean z = b == 0;
            jx3 jx3Var = yu0Var.a;
            if (z) {
                if (b2 == 2) {
                    hashSet4.add(jx3Var);
                } else {
                    hashSet.add(jx3Var);
                }
            } else if (b == 2) {
                hashSet3.add(jx3Var);
            } else if (b2 == 2) {
                hashSet5.add(jx3Var);
            } else {
                hashSet2.add(jx3Var);
            }
        }
        if (!set2.isEmpty()) {
            hashSet.add(jx3.a(gx3.class));
        }
        this.a = Collections.unmodifiableSet(hashSet);
        this.b = Collections.unmodifiableSet(hashSet2);
        this.c = Collections.unmodifiableSet(hashSet3);
        this.d = Collections.unmodifiableSet(hashSet4);
        this.e = Collections.unmodifiableSet(hashSet5);
        this.f = na0Var;
    }

    public static pt h(pt ptVar, q72 q72Var, q71 q71Var, Map map) {
        Map unmodifiableMap;
        Map unmodifiableMap2;
        Map unmodifiableMap3;
        ot a = ptVar.a();
        String e = ((f71) q72Var.q).e();
        if (e != null) {
            a.e = new du(e);
        } else if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "No log data to include with this event.", null);
        }
        boolean isEmpty = map.isEmpty();
        ij3 ij3Var = (ij3) q71Var.d;
        if (isEmpty) {
            pd2 pd2Var = (pd2) ((AtomicMarkableReference) ij3Var.b).getReference();
            synchronized (pd2Var) {
                unmodifiableMap2 = Collections.unmodifiableMap(new HashMap(pd2Var.a));
            }
        } else {
            pd2 pd2Var2 = (pd2) ((AtomicMarkableReference) ij3Var.b).getReference();
            synchronized (pd2Var2) {
                unmodifiableMap = Collections.unmodifiableMap(new HashMap(pd2Var2.a));
            }
            HashMap hashMap = new HashMap(unmodifiableMap);
            int i = 0;
            for (Map.Entry entry : map.entrySet()) {
                String a2 = pd2.a(1024, (String) entry.getKey());
                if (hashMap.size() < 64 || hashMap.containsKey(a2)) {
                    hashMap.put(a2, pd2.a(1024, (String) entry.getValue()));
                } else {
                    i++;
                }
            }
            if (i > 0) {
                Log.w("FirebaseCrashlytics", "Ignored " + i + " keys when adding event specific keys. Maximum allowable: 1024", null);
            }
            unmodifiableMap2 = Collections.unmodifiableMap(hashMap);
        }
        List q = q(unmodifiableMap2);
        pd2 pd2Var3 = (pd2) ((AtomicMarkableReference) ((ij3) q71Var.e).b).getReference();
        synchronized (pd2Var3) {
            unmodifiableMap3 = Collections.unmodifiableMap(new HashMap(pd2Var3.a));
        }
        List q2 = q(unmodifiableMap3);
        if (!q.isEmpty() || !q2.isEmpty()) {
            qt a3 = ptVar.c.a();
            a3.b = q;
            a3.c = q2;
            a.c = a3.a();
        }
        return a.a();
    }

    public static wj0 i(pt ptVar, q71 q71Var) {
        List unmodifiableList;
        kd1 kd1Var = (kd1) q71Var.f;
        synchronized (kd1Var) {
            unmodifiableList = Collections.unmodifiableList(new ArrayList(kd1Var.o));
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < unmodifiableList.size(); i++) {
            u34 u34Var = (u34) unmodifiableList.get(i);
            u34Var.getClass();
            eu euVar = new eu();
            gv gvVar = (gv) u34Var;
            String str = gvVar.e;
            if (str == null) {
                kp.t("Null variantId");
                return null;
            }
            String str2 = gvVar.b;
            if (str2 == null) {
                kp.t("Null rolloutId");
                return null;
            }
            euVar.a = new gu(str2, str);
            String str3 = gvVar.c;
            if (str3 == null) {
                kp.t("Null parameterKey");
                return null;
            }
            euVar.b = str3;
            euVar.c = gvVar.d;
            euVar.d = gvVar.f;
            euVar.e = (byte) (euVar.e | 1);
            arrayList.add(euVar.a());
        }
        if (arrayList.isEmpty()) {
            return ptVar;
        }
        ot a = ptVar.a();
        a.f = new hu(arrayList);
        return a.a();
    }

    public static boolean j(int[] iArr, int i) {
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public static String k(InputStream inputStream) {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bArr = new byte[8192];
                while (true) {
                    int read = bufferedInputStream.read(bArr);
                    if (read == -1) {
                        String byteArrayOutputStream2 = byteArrayOutputStream.toString(StandardCharsets.UTF_8.name());
                        byteArrayOutputStream.close();
                        bufferedInputStream.close();
                        return byteArrayOutputStream2;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                }
            } finally {
            }
        } catch (Throwable th) {
            try {
                bufferedInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static sh l(Context context, w42 w42Var, q71 q71Var, fi fiVar, q72 q72Var, q71 q71Var2, q72 q72Var2, fi fiVar2, c23 c23Var, li0 li0Var, ki0 ki0Var) {
        bk0 bk0Var = new bk0(context, w42Var, fiVar, q72Var2, fiVar2);
        fk0 fk0Var = new fk0(q71Var, fiVar2, li0Var);
        ck0 ck0Var = fp0.b;
        i25.b(context);
        fp0 fp0Var = new fp0(new e14(i25.a().c(new j20(fp0.c, fp0.d)).a("FIREBASE_CRASHLYTICS_REPORT", new b41("json"), fp0.e), fiVar2.d(), c23Var));
        sh shVar = new sh();
        shVar.a = bk0Var;
        shVar.b = fk0Var;
        shVar.c = fp0Var;
        shVar.d = q72Var;
        shVar.e = q71Var2;
        shVar.f = w42Var;
        return shVar;
    }

    public static ColorStateList m(Context context, int i) {
        int b = nx4.b(context, 2130903132);
        int a = nx4.a(context, 2130903130);
        int[] iArr = nx4.b;
        int[] iArr2 = nx4.d;
        int e = v80.e(b, i);
        return new ColorStateList(new int[][]{iArr, iArr2, nx4.c, nx4.f}, new int[]{a, e, v80.e(b, i), i});
    }

    public static LayerDrawable p(y14 y14Var, Context context, int i) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
        Drawable d = y14Var.d(context, 2131165247);
        Drawable d2 = y14Var.d(context, 2131165248);
        if ((d instanceof BitmapDrawable) && d.getIntrinsicWidth() == dimensionPixelSize && d.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable = (BitmapDrawable) d;
            bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
        } else {
            Bitmap createBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            d.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            d.draw(canvas);
            bitmapDrawable = new BitmapDrawable(createBitmap);
            bitmapDrawable2 = new BitmapDrawable(createBitmap);
        }
        bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
        if ((d2 instanceof BitmapDrawable) && d2.getIntrinsicWidth() == dimensionPixelSize && d2.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable3 = (BitmapDrawable) d2;
        } else {
            Bitmap createBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(createBitmap2);
            d2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            d2.draw(canvas2);
            bitmapDrawable3 = new BitmapDrawable(createBitmap2);
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
        layerDrawable.setId(0, R.id.background);
        layerDrawable.setId(1, R.id.secondaryProgress);
        layerDrawable.setId(2, R.id.progress);
        return layerDrawable;
    }

    public static List q(Map map) {
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            if (str == null) {
                kp.t("Null key");
                return null;
            }
            String str2 = (String) entry.getValue();
            if (str2 == null) {
                kp.t("Null value");
                return null;
            }
            arrayList.add(new bt(str, str2));
        }
        Collections.sort(arrayList, new ji0((byte) 5));
        return Collections.unmodifiableList(arrayList);
    }

    public static void t(Drawable drawable, int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter f;
        int[] iArr = m01.a;
        Drawable mutate = drawable.mutate();
        if (mode == null) {
            mode = th.b;
        }
        PorterDuff.Mode mode2 = th.b;
        synchronized (th.class) {
            f = y14.f(i, mode);
        }
        mutate.setColorFilter(f);
    }

    @Override // defpackage.na0
    public Object a(Class cls) {
        if (!((Set) this.a).contains(jx3.a(cls))) {
            g24.h("Attempting to request an undeclared dependency ", cls, ".");
            return null;
        }
        Object a = ((na0) this.f).a(cls);
        if (!cls.equals(gx3.class)) {
            return a;
        }
        return new h24();
    }

    @Override // defpackage.na0
    public zw3 b(jx3 jx3Var) {
        if (((Set) this.e).contains(jx3Var)) {
            return ((na0) this.f).b(jx3Var);
        }
        g24.h("Attempting to request an undeclared dependency Provider<Set<", jx3Var, ">>.");
        return null;
    }

    @Override // defpackage.na0
    public Set c(jx3 jx3Var) {
        if (((Set) this.d).contains(jx3Var)) {
            return ((na0) this.f).c(jx3Var);
        }
        g24.h("Attempting to request an undeclared dependency Set<", jx3Var, ">.");
        return null;
    }

    @Override // defpackage.na0
    public zw3 d(Class cls) {
        return f(jx3.a(cls));
    }

    @Override // defpackage.na0
    public ii3 e(jx3 jx3Var) {
        if (((Set) this.c).contains(jx3Var)) {
            return ((na0) this.f).e(jx3Var);
        }
        g24.h("Attempting to request an undeclared dependency Deferred<", jx3Var, ">.");
        return null;
    }

    @Override // defpackage.na0
    public zw3 f(jx3 jx3Var) {
        if (((Set) this.b).contains(jx3Var)) {
            return ((na0) this.f).f(jx3Var);
        }
        g24.h("Attempting to request an undeclared dependency Provider<", jx3Var, ">.");
        return null;
    }

    @Override // defpackage.na0
    public Object g(jx3 jx3Var) {
        if (((Set) this.a).contains(jx3Var)) {
            return ((na0) this.f).g(jx3Var);
        }
        g24.h("Attempting to request an undeclared dependency ", jx3Var, ".");
        return null;
    }

    public ApplicationExitInfo n(String str, List list, Predicate predicate) {
        long timestamp;
        long lastModified = ((fk0) this.b).b.b(str, "start-time").lastModified();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ApplicationExitInfo d = f3.d(it.next());
            timestamp = d.getTimestamp();
            if (timestamp >= lastModified && predicate.test(d)) {
                return d;
            }
        }
        return null;
    }

    public ii3 o(Class cls) {
        return e(jx3.a(cls));
    }

    public ColorStateList r(Context context, int i) {
        if (i == 2131165204) {
            return o35.G(context, 2131034133);
        }
        if (i == 2131165250) {
            return o35.G(context, 2131034136);
        }
        if (i != 2131165249) {
            if (i == 2131165192) {
                return m(context, nx4.b(context, 2130903130));
            }
            if (i == 2131165186) {
                return m(context, 0);
            }
            if (i == 2131165191) {
                return m(context, nx4.b(context, 2130903128));
            }
            if (i == 2131165245 || i == 2131165246) {
                return o35.G(context, 2131034135);
            }
            if (j((int[]) this.b, i)) {
                return nx4.c(context, 2130903133);
            }
            if (j((int[]) this.e, i)) {
                return o35.G(context, 2131034132);
            }
            if (j((int[]) this.f, i)) {
                return o35.G(context, 2131034131);
            }
            if (i == 2131165242) {
                return o35.G(context, 2131034134);
            }
            return null;
        }
        int[][] iArr = new int[3][];
        int[] iArr2 = new int[3];
        ColorStateList c = nx4.c(context, 2130903138);
        if (c == null || !c.isStateful()) {
            iArr[0] = nx4.b;
            iArr2[0] = nx4.a(context, 2130903138);
            iArr[1] = nx4.e;
            iArr2[1] = nx4.b(context, 2130903131);
            iArr[2] = nx4.f;
            iArr2[2] = nx4.b(context, 2130903138);
        } else {
            int[] iArr3 = nx4.b;
            iArr[0] = iArr3;
            iArr2[0] = c.getColorForState(iArr3, 0);
            iArr[1] = nx4.e;
            iArr2[1] = nx4.b(context, 2130903131);
            iArr[2] = nx4.f;
            iArr2[2] = c.getDefaultColor();
        }
        return new ColorStateList(iArr, iArr2);
    }

    public t67 s(String str, Executor executor) {
        ms4 ms4Var;
        ArrayList c = ((fk0) this.b).c();
        ArrayList arrayList = new ArrayList();
        int size = c.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            File file = (File) c.get(i);
            try {
                ck0 ck0Var = fk0.g;
                String f = fk0.f(file);
                ck0Var.getClass();
                arrayList.add(new xs(ck0.j(f), file.getName(), file));
            } catch (IOException e) {
                Log.w("FirebaseCrashlytics", "Could not load report file " + file + "; deleting", e);
                file.delete();
            }
            i = i2;
        }
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayList.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj = arrayList.get(i3);
            i3++;
            xs xsVar = (xs) obj;
            if (str == null || str.equals(xsVar.b)) {
                fp0 fp0Var = (fp0) this.c;
                ws wsVar = xsVar.a;
                if (wsVar.f == null || wsVar.g == null) {
                    r81 b = ((w42) this.f).b(true);
                    ws wsVar2 = xsVar.a;
                    String str2 = b.a;
                    vs a = wsVar2.a();
                    a.e = str2;
                    ws a2 = a.a();
                    String str3 = b.b;
                    vs a3 = a2.a();
                    a3.f = str3;
                    xsVar = new xs(a3.a(), xsVar.b, xsVar.c);
                }
                boolean z = str != null;
                e14 e14Var = fp0Var.a;
                synchronized (e14Var.f) {
                    try {
                        ms4Var = new ms4();
                        if (z) {
                            ((AtomicInteger) e14Var.i.p).getAndIncrement();
                            if (e14Var.f.size() < e14Var.e) {
                                av6 av6Var = av6.w;
                                av6Var.i("Enqueueing report: " + xsVar.b);
                                av6Var.i("Queue size: " + e14Var.f.size());
                                e14Var.g.execute(new d14(e14Var, xsVar, ms4Var, (byte) 0));
                                av6Var.i("Closing task for report: " + xsVar.b);
                                ms4Var.b(xsVar);
                            } else {
                                e14Var.a();
                                String str4 = "Dropping report due to queue being full: " + xsVar.b;
                                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                    Log.d("FirebaseCrashlytics", str4, null);
                                }
                                ((AtomicInteger) e14Var.i.q).getAndIncrement();
                                ms4Var.b(xsVar);
                            }
                        } else {
                            e14Var.b(xsVar, ms4Var);
                        }
                    } finally {
                    }
                }
                arrayList2.add(ms4Var.a.e(executor, new g24(this)));
            }
        }
        return dh6.k(arrayList2);
    }

    public void u(File file) {
        eh1 eh1Var;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        n75 c;
        ScreenRecordService screenRecordService = (ScreenRecordService) this.a;
        Display display = ((DisplayManager) screenRecordService.getSystemService(DisplayManager.class)).getDisplay(0);
        Display.Mode mode = display.getMode();
        boolean z = true;
        if (display.getRotation() != 1 && display.getRotation() != 3) {
            z = false;
        }
        int physicalHeight = z ? mode.getPhysicalHeight() : mode.getPhysicalWidth();
        int physicalWidth = z ? mode.getPhysicalWidth() : mode.getPhysicalHeight();
        int i = screenRecordService.getResources().getDisplayMetrics().densityDpi;
        MediaCodecInfo[] codecInfos = new MediaCodecList(0).getCodecInfos();
        codecInfos.getClass();
        ArrayList arrayList = new ArrayList();
        for (MediaCodecInfo mediaCodecInfo : codecInfos) {
            if (mediaCodecInfo.isEncoder()) {
                String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
                supportedTypes.getClass();
                if (aq.x0(supportedTypes, "video/avc") >= 0) {
                    arrayList.add(mediaCodecInfo);
                }
            }
        }
        Iterator it = v70.J0(arrayList, new cd1((byte) 25)).iterator();
        while (true) {
            eh1Var = null;
            if (it.hasNext()) {
                videoCapabilities = ((MediaCodecInfo) it.next()).getCapabilitiesForType("video/avc").getVideoCapabilities();
                if (videoCapabilities != null) {
                    break;
                }
            } else {
                videoCapabilities = null;
                break;
            }
        }
        if (videoCapabilities != null) {
            int widthAlignment = videoCapabilities.getWidthAlignment();
            int heightAlignment = videoCapabilities.getHeightAlignment();
            Integer upper = videoCapabilities.getBitrateRange().getUpper();
            upper.getClass();
            eh1Var = new eh1(widthAlignment, heightAlignment, upper.intValue(), new fr1(videoCapabilities, (byte) 13), (byte) 2);
        }
        double d = 1.0d;
        int i2 = 30;
        if (eh1Var != null) {
            fr1 fr1Var = (fr1) eh1Var.e;
            int i3 = eh1Var.d;
            while (true) {
                if (d < 0.25d) {
                    c = km6.c(km6.a(physicalHeight, 2), km6.a(physicalWidth, 2), i2, i3);
                    break;
                }
                int a = km6.a(physicalHeight * d, eh1Var.b);
                int a2 = km6.a(physicalWidth * d, eh1Var.c);
                int i4 = i2;
                if (((Boolean) fr1Var.e(Integer.valueOf(a), Integer.valueOf(a2), 60)).booleanValue()) {
                    c = km6.c(a, a2, 60, i3);
                    break;
                } else if (((Boolean) fr1Var.e(Integer.valueOf(a), Integer.valueOf(a2), Integer.valueOf(i4))).booleanValue()) {
                    c = km6.c(a, a2, i4, i3);
                    break;
                } else {
                    d *= 0.95d;
                    i2 = i4;
                }
            }
        } else {
            double min = Math.min(1.0d, 1920.0d / Math.max(physicalHeight, physicalWidth));
            c = km6.c(km6.a(physicalHeight * min, 2), km6.a(physicalWidth * min, 2), 30, Integer.MAX_VALUE);
        }
        MediaRecorder g = Build.VERSION.SDK_INT >= 31 ? z6.g(screenRecordService) : new MediaRecorder();
        g.setVideoSource(2);
        g.setOutputFormat(2);
        g.setVideoEncoder(2);
        g.setVideoSize(c.a, c.b);
        g.setVideoFrameRate(c.c);
        g.setVideoEncodingBitRate(c.d);
        g.setOutputFile(file);
        g.setOnErrorListener(new MediaRecorder.OnErrorListener() { // from class: jw3
            @Override // android.media.MediaRecorder.OnErrorListener
            public final void onError(MediaRecorder mediaRecorder, int i5, int i6) {
                ((vf3) sh.this.c).a();
            }
        });
        g.prepare();
        this.e = g;
        this.f = ((MediaProjection) this.b).createVirtualDisplay("Liquid OS screen recording", c.a, c.b, i, 16, g.getSurface(), null, null);
        g.start();
    }

    public boolean v() {
        MediaProjection mediaProjection = (MediaProjection) this.b;
        MediaRecorder mediaRecorder = (MediaRecorder) this.e;
        boolean z = false;
        if (mediaRecorder != null) {
            try {
                mediaRecorder.stop();
                mediaRecorder.release();
                z = true;
            } catch (RuntimeException unused) {
                mediaRecorder.release();
            } catch (Throwable th) {
                mediaRecorder.release();
                throw th;
            }
        }
        this.e = null;
        VirtualDisplay virtualDisplay = (VirtualDisplay) this.f;
        if (virtualDisplay != null) {
            virtualDisplay.release();
        }
        this.f = null;
        mediaProjection.unregisterCallback((kw3) this.d);
        mediaProjection.stop();
        return z;
    }

    public sh(Set set, String str, String str2) {
        Set unmodifiableSet = set == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(set);
        this.a = unmodifiableSet;
        Map map = Collections.EMPTY_MAP;
        this.c = str;
        this.d = str2;
        this.e = eh4.b;
        HashSet hashSet = new HashSet(unmodifiableSet);
        Iterator it = map.values().iterator();
        if (!it.hasNext()) {
            this.b = Collections.unmodifiableSet(hashSet);
        } else {
            it.next().getClass();
            kp.x();
            throw null;
        }
    }
}
