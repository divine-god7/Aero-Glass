package androidx.media;

import defpackage.g75;
import defpackage.i75;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(g75 g75Var) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        i75 i75Var = audioAttributesCompat.a;
        if (g75Var.e(1)) {
            i75Var = g75Var.h();
        }
        audioAttributesCompat.a = (AudioAttributesImpl) i75Var;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, g75 g75Var) {
        g75Var.getClass();
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.a;
        g75Var.i(1);
        g75Var.l(audioAttributesImpl);
    }
}
