package androidx.media;

import android.media.AudioAttributes;
import defpackage.g75;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(g75 g75Var) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.a = (AudioAttributes) g75Var.g(audioAttributesImplApi26.a, 1);
        audioAttributesImplApi26.b = g75Var.f(audioAttributesImplApi26.b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, g75 g75Var) {
        g75Var.getClass();
        g75Var.k(audioAttributesImplApi26.a, 1);
        g75Var.j(audioAttributesImplApi26.b, 2);
    }
}
