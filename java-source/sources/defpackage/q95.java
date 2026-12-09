package defpackage;

import android.graphics.ImageDecoder;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class q95 implements ImageDecoder.OnHeaderDecodedListener {
    public final /* synthetic */ byte a;

    public /* synthetic */ q95(byte b) {
        this.a = b;
    }

    @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
    public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        switch (this.a) {
            case u42.s /* 0 */:
                imageDecoder.getClass();
                imageInfo.getClass();
                source.getClass();
                int max = Math.max(imageInfo.getSize().getWidth(), imageInfo.getSize().getHeight());
                if (max > 2560) {
                    float f = 2560.0f / max;
                    imageDecoder.setTargetSize(b33.W(imageInfo.getSize().getWidth() * f), b33.W(imageInfo.getSize().getHeight() * f));
                    break;
                }
                break;
            default:
                int max2 = Math.max(imageInfo.getSize().getWidth(), imageInfo.getSize().getHeight());
                if (max2 > 1600) {
                    imageDecoder.setTargetSize((imageInfo.getSize().getWidth() * 1600) / max2, (imageInfo.getSize().getHeight() * 1600) / max2);
                }
                imageDecoder.setAllocator(1);
                break;
        }
    }
}
