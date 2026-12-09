package defpackage;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.SoundPool;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class hz2 {
    public final AudioManager a;
    public final SoundPool b;
    public final LinkedHashMap c;

    public hz2(Context context) {
        this.a = (AudioManager) context.getSystemService(AudioManager.class);
        SoundPool build = new SoundPool.Builder().setMaxStreams(2).setAudioAttributes(new AudioAttributes.Builder().setUsage(13).setContentType(4).build()).build();
        build.getClass();
        this.b = build;
        x41 x41Var = gz2.r;
        int Y = v23.Y(w70.s(x41Var, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(Y < 16 ? 16 : Y);
        i0 i0Var = new i0(x41Var);
        while (i0Var.hasNext()) {
            Object next = i0Var.next();
            gz2 gz2Var = (gz2) next;
            File file = new File(context.getCacheDir(), "sounds");
            file.mkdirs();
            String lowerCase = gz2Var.name().toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            File file2 = new File(file, "lock-" + lowerCase + "-1.wav");
            if (!file2.exists()) {
                try {
                    a81.T(file2, ik2.f(ik2.d(gz2Var)));
                } catch (Throwable unused) {
                }
            }
            linkedHashMap.put(next, file2);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(v23.Y(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry.getKey(), Integer.valueOf(this.b.load(((File) entry.getValue()).getPath(), 1)));
        }
        this.c = linkedHashMap2;
    }

    public final void a(gz2 gz2Var) {
        Integer num;
        AudioManager audioManager = this.a;
        if (audioManager == null || audioManager.getRingerMode() != 2 || (num = (Integer) this.c.get(gz2Var)) == null) {
            return;
        }
        this.b.play(num.intValue(), 1.0f, 1.0f, 1, 0, 1.0f);
    }
}
