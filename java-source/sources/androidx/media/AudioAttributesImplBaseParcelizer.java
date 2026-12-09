package androidx.media;

import defpackage.g75;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(g75 g75Var) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.a = 0;
        audioAttributesImplBase.b = 0;
        audioAttributesImplBase.c = 0;
        audioAttributesImplBase.d = -1;
        audioAttributesImplBase.a = g75Var.f(0, 1);
        audioAttributesImplBase.b = g75Var.f(audioAttributesImplBase.b, 2);
        audioAttributesImplBase.c = g75Var.f(audioAttributesImplBase.c, 3);
        audioAttributesImplBase.d = g75Var.f(audioAttributesImplBase.d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, g75 g75Var) {
        g75Var.getClass();
        g75Var.j(audioAttributesImplBase.a, 1);
        g75Var.j(audioAttributesImplBase.b, 2);
        g75Var.j(audioAttributesImplBase.c, 3);
        g75Var.j(audioAttributesImplBase.d, 4);
    }
}
