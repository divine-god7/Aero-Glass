package androidx.media;

import android.media.AudioAttributes;
import defpackage.g75;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(g75 g75Var) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.a = (AudioAttributes) g75Var.g(audioAttributesImplApi21.a, 1);
        audioAttributesImplApi21.b = g75Var.f(audioAttributesImplApi21.b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, g75 g75Var) {
        g75Var.getClass();
        g75Var.k(audioAttributesImplApi21.a, 1);
        g75Var.j(audioAttributesImplApi21.b, 2);
    }
}
