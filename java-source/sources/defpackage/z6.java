package defpackage;

import android.media.MediaRecorder;
import android.view.ScrollCaptureSession;
import android.view.translation.ViewTranslationResponse;
import com.siddastic.launcher.core.data.record.ScreenRecordService;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract /* synthetic */ class z6 {
    public static /* synthetic */ MediaRecorder g(ScreenRecordService screenRecordService) {
        return new MediaRecorder(screenRecordService);
    }

    public static /* bridge */ /* synthetic */ ScrollCaptureSession j(Object obj) {
        return (ScrollCaptureSession) obj;
    }

    public static /* bridge */ /* synthetic */ ViewTranslationResponse n(Object obj) {
        return (ViewTranslationResponse) obj;
    }
}
