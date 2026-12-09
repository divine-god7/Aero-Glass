package defpackage;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.SoundPool;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class hk2 {
    public final Executor a;
    public final AudioManager b;
    public final SoundPool c;
    public final LinkedHashMap d;

    public hk2(Context context) {
        ThreadPoolExecutor threadPoolExecutor;
        threadPoolExecutor = ik2.a;
        context.getClass();
        threadPoolExecutor.getClass();
        this.a = threadPoolExecutor;
        this.b = (AudioManager) context.getSystemService(AudioManager.class);
        SoundPool build = new SoundPool.Builder().setMaxStreams(4).setAudioAttributes(new AudioAttributes.Builder().setUsage(13).setContentType(4).build()).build();
        build.getClass();
        this.c = build;
        x41 x41Var = uu1.t;
        int Y = v23.Y(w70.s(x41Var, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(Y < 16 ? 16 : Y);
        Iterator it = x41Var.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            uu1 uu1Var = (uu1) next;
            File file = new File(context.getCacheDir(), "sounds");
            file.mkdirs();
            String lowerCase = uu1Var.name().toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            File file2 = new File(file, lowerCase.concat("-1.wav"));
            if (!file2.exists()) {
                try {
                    a81.T(file2, ik2.f(ik2.c(uu1Var)));
                } catch (Throwable unused) {
                }
            }
            linkedHashMap.put(next, file2);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(v23.Y(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry.getKey(), Integer.valueOf(this.c.load(((File) entry.getValue()).getPath(), 1)));
        }
        this.d = linkedHashMap2;
    }
}
