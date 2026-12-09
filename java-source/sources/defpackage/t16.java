package defpackage;

import android.graphics.RenderEffect;
import android.graphics.RenderNode;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class t16 {
    public static void a(RenderNode renderNode, s04 s04Var) {
        RenderEffect renderEffect;
        if (s04Var != null) {
            renderEffect = s04Var.a;
            if (renderEffect == null) {
                renderEffect = s04Var.a();
                s04Var.a = renderEffect;
            }
        } else {
            renderEffect = null;
        }
        renderNode.setRenderEffect(renderEffect);
    }
}
