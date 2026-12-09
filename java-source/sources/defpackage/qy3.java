package defpackage;

import android.R;
import android.graphics.RectF;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.DeleteGesture;
import android.view.inputmethod.DeleteRangeGesture;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;
import android.view.inputmethod.PreviewableHandwritingGesture;
import android.view.inputmethod.SelectGesture;
import android.view.inputmethod.SelectRangeGesture;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class qy3 implements InputConnection {
    public final tz5 a;
    public final boolean b;
    public final vp2 c;
    public final tu4 d;
    public final x75 e;
    public int f;
    public bv4 g;
    public int h;
    public boolean i;
    public final ArrayList j = new ArrayList();
    public boolean k = true;

    public qy3(bv4 bv4Var, tz5 tz5Var, boolean z, vp2 vp2Var, tu4 tu4Var, x75 x75Var) {
        this.a = tz5Var;
        this.b = z;
        this.c = vp2Var;
        this.d = tu4Var;
        this.e = x75Var;
        this.g = bv4Var;
    }

    public final void a(g21 g21Var) {
        this.f++;
        try {
            this.j.add(g21Var);
        } finally {
            b();
        }
    }

    public final boolean b() {
        int i = this.f - 1;
        this.f = i;
        if (i == 0) {
            ArrayList arrayList = this.j;
            if (!arrayList.isEmpty()) {
                ((wp2) this.a.p).c.k(new ArrayList(arrayList));
                arrayList.clear();
            }
        }
        return this.f > 0;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
        boolean z = this.k;
        if (!z) {
            return z;
        }
        this.f++;
        return true;
    }

    public final void c(int i) {
        sendKeyEvent(new KeyEvent(0, i));
        sendKeyEvent(new KeyEvent(1, i));
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean clearMetaKeyStates(int i) {
        boolean z = this.k;
        if (z) {
            return false;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final void closeConnection() {
        this.j.clear();
        this.f = 0;
        this.k = false;
        ArrayList arrayList = ((wp2) this.a.p).j;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (x92.j(((WeakReference) arrayList.get(i)).get(), this)) {
                arrayList.remove(i);
                return;
            }
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCompletion(CompletionInfo completionInfo) {
        boolean z = this.k;
        if (z) {
            return false;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        boolean z = this.k;
        if (z) {
            return false;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCorrection(CorrectionInfo correctionInfo) {
        boolean z = this.k;
        return z ? this.b : z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitText(CharSequence charSequence, int i) {
        boolean z = this.k;
        if (z) {
            a(new k90(i, String.valueOf(charSequence)));
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i, int i2) {
        boolean z = this.k;
        if (!z) {
            return z;
        }
        a(new ur0(i, i2));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i, int i2) {
        boolean z = this.k;
        if (!z) {
            return z;
        }
        a(new vr0(i, i2));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean endBatchEdit() {
        return b();
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean finishComposingText() {
        boolean z = this.k;
        if (!z) {
            return z;
        }
        a(new i81());
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final int getCursorCapsMode(int i) {
        bv4 bv4Var = this.g;
        return TextUtils.getCapsMode(bv4Var.a.p, aw4.f(bv4Var.b), i);
    }

    @Override // android.view.inputmethod.InputConnection
    public final ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i) {
        boolean z = (i & 1) != 0;
        this.i = z;
        if (z) {
            this.h = extractedTextRequest != null ? extractedTextRequest.token : 0;
        }
        return f16.a(this.g);
    }

    @Override // android.view.inputmethod.InputConnection
    public final Handler getHandler() {
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getSelectedText(int i) {
        if (aw4.c(this.g.b)) {
            return null;
        }
        return ii6.a(this.g).p;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextAfterCursor(int i, int i2) {
        return ii6.b(this.g, i).p;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextBeforeCursor(int i, int i2) {
        return ii6.c(this.g, i).p;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int i) {
        boolean z = this.k;
        if (z) {
            z = false;
            switch (i) {
                case R.id.selectAll:
                    a(new kd4(0, this.g.a.p.length()));
                    break;
                case R.id.cut:
                    c(277);
                    return false;
                case R.id.copy:
                    c(278);
                    return false;
                case R.id.paste:
                    c(279);
                    return false;
                default:
                    return false;
            }
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performEditorAction(int i) {
        int i2;
        boolean z = this.k;
        if (z) {
            z = true;
            if (i != 0) {
                switch (i) {
                    case su3.FLOAT_FIELD_NUMBER /* 2 */:
                        i2 = 2;
                        break;
                    case su3.INTEGER_FIELD_NUMBER /* 3 */:
                        i2 = 3;
                        break;
                    case su3.LONG_FIELD_NUMBER /* 4 */:
                        i2 = 4;
                        break;
                    case 5:
                        i2 = 6;
                        break;
                    case 6:
                        i2 = 7;
                        break;
                    case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                        i2 = 5;
                        break;
                    default:
                        Log.w("RecordingIC", "IME sends unsupported Editor Action: " + i);
                        break;
                }
                ((wp2) this.a.p).d.k(new h52(i2));
            }
            i2 = 1;
            ((wp2) this.a.p).d.k(new h52(i2));
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02d8  */
    @Override // android.view.inputmethod.InputConnection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void performHandwritingGesture(android.view.inputmethod.HandwritingGesture r19, java.util.concurrent.Executor r20, final java.util.function.IntConsumer r21) {
        /*
            Method dump skipped, instructions count: 923
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qy3.performHandwritingGesture(android.view.inputmethod.HandwritingGesture, java.util.concurrent.Executor, java.util.function.IntConsumer):void");
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(String str, Bundle bundle) {
        boolean z = this.k;
        if (z) {
            return true;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean previewHandwritingGesture(PreviewableHandwritingGesture previewableHandwritingGesture, CancellationSignal cancellationSignal) {
        vp2 vp2Var;
        rg rgVar;
        RectF deletionStartArea;
        RectF deletionEndArea;
        int granularity;
        RectF selectionStartArea;
        RectF selectionEndArea;
        int granularity2;
        RectF deletionArea;
        int granularity3;
        RectF selectionArea;
        int granularity4;
        pv4 pv4Var;
        if (Build.VERSION.SDK_INT >= 34 && (vp2Var = this.c) != null && (rgVar = vp2Var.j) != null) {
            rv4 d = vp2Var.d();
            if (rgVar.equals((d == null || (pv4Var = d.a.a) == null) ? null : pv4Var.a)) {
                boolean q = j9.q(previewableHandwritingGesture);
                byte b = 1;
                nu1 nu1Var = nu1.o;
                tu4 tu4Var = this.d;
                if (q) {
                    SelectGesture p = su1.p(previewableHandwritingGesture);
                    if (tu4Var != null) {
                        selectionArea = p.getSelectionArea();
                        vy3 d2 = i16.d(selectionArea);
                        granularity4 = p.getGranularity();
                        long c = d07.c(vp2Var, d2, granularity4 != 1 ? 0 : 1);
                        vp2 vp2Var2 = tu4Var.d;
                        if (vp2Var2 != null) {
                            vp2Var2.f(c);
                        }
                        vp2 vp2Var3 = tu4Var.d;
                        if (vp2Var3 != null) {
                            vp2Var3.e(aw4.b);
                        }
                        if (!aw4.c(c)) {
                            tu4Var.u(false);
                            tu4Var.r(nu1Var);
                        }
                    }
                } else if (su1.B(previewableHandwritingGesture)) {
                    DeleteGesture j = su1.j(previewableHandwritingGesture);
                    if (tu4Var != null) {
                        deletionArea = j.getDeletionArea();
                        vy3 d3 = i16.d(deletionArea);
                        granularity3 = j.getGranularity();
                        long c2 = d07.c(vp2Var, d3, granularity3 != 1 ? 0 : 1);
                        vp2 vp2Var4 = tu4Var.d;
                        if (vp2Var4 != null) {
                            vp2Var4.e(c2);
                        }
                        vp2 vp2Var5 = tu4Var.d;
                        if (vp2Var5 != null) {
                            vp2Var5.f(aw4.b);
                        }
                        if (!aw4.c(c2)) {
                            tu4Var.u(false);
                            tu4Var.r(nu1Var);
                        }
                    }
                } else if (su1.C(previewableHandwritingGesture)) {
                    SelectRangeGesture q2 = su1.q(previewableHandwritingGesture);
                    if (tu4Var != null) {
                        selectionStartArea = q2.getSelectionStartArea();
                        vy3 d4 = i16.d(selectionStartArea);
                        selectionEndArea = q2.getSelectionEndArea();
                        vy3 d5 = i16.d(selectionEndArea);
                        granularity2 = q2.getGranularity();
                        long d6 = d07.d(vp2Var, d4, d5, granularity2 != 1 ? 0 : 1);
                        vp2 vp2Var6 = tu4Var.d;
                        if (vp2Var6 != null) {
                            vp2Var6.f(d6);
                        }
                        vp2 vp2Var7 = tu4Var.d;
                        if (vp2Var7 != null) {
                            vp2Var7.e(aw4.b);
                        }
                        if (!aw4.c(d6)) {
                            tu4Var.u(false);
                            tu4Var.r(nu1Var);
                        }
                    }
                } else if (su1.D(previewableHandwritingGesture)) {
                    DeleteRangeGesture k = su1.k(previewableHandwritingGesture);
                    if (tu4Var != null) {
                        deletionStartArea = k.getDeletionStartArea();
                        vy3 d7 = i16.d(deletionStartArea);
                        deletionEndArea = k.getDeletionEndArea();
                        vy3 d8 = i16.d(deletionEndArea);
                        granularity = k.getGranularity();
                        long d9 = d07.d(vp2Var, d7, d8, granularity != 1 ? 0 : 1);
                        vp2 vp2Var8 = tu4Var.d;
                        if (vp2Var8 != null) {
                            vp2Var8.e(d9);
                        }
                        vp2 vp2Var9 = tu4Var.d;
                        if (vp2Var9 != null) {
                            vp2Var9.f(aw4.b);
                        }
                        if (!aw4.c(d9)) {
                            tu4Var.u(false);
                            tu4Var.r(nu1Var);
                        }
                    }
                }
                if (cancellationSignal != null) {
                    cancellationSignal.setOnCancelListener(new pb0(tu4Var, b));
                }
                return true;
            }
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean reportFullscreenMode(boolean z) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x005b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // android.view.inputmethod.InputConnection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean requestCursorUpdates(int r10) {
        /*
            r9 = this;
            boolean r0 = r9.k
            if (r0 == 0) goto L77
            r0 = r10 & 1
            r1 = 0
            r2 = 1
            if (r0 == 0) goto Lc
            r0 = r2
            goto Ld
        Lc:
            r0 = r1
        Ld:
            r3 = r10 & 2
            if (r3 == 0) goto L13
            r3 = r2
            goto L14
        L13:
            r3 = r1
        L14:
            int r4 = android.os.Build.VERSION.SDK_INT
            r5 = 33
            if (r4 < r5) goto L4d
            r5 = r10 & 16
            if (r5 == 0) goto L20
            r5 = r2
            goto L21
        L20:
            r5 = r1
        L21:
            r6 = r10 & 8
            if (r6 == 0) goto L27
            r6 = r2
            goto L28
        L27:
            r6 = r1
        L28:
            r7 = r10 & 4
            if (r7 == 0) goto L2e
            r7 = r2
            goto L2f
        L2e:
            r7 = r1
        L2f:
            r8 = 34
            if (r4 < r8) goto L38
            r10 = r10 & 32
            if (r10 == 0) goto L38
            r1 = r2
        L38:
            if (r5 != 0) goto L4a
            if (r6 != 0) goto L4a
            if (r7 != 0) goto L4a
            if (r1 != 0) goto L4a
            if (r4 < r8) goto L47
            r10 = r2
            r1 = r10
        L44:
            r5 = r1
        L45:
            r6 = r5
            goto L50
        L47:
            r10 = r1
            r1 = r2
            goto L44
        L4a:
            r10 = r1
            r1 = r7
            goto L50
        L4d:
            r10 = r1
            r5 = r2
            goto L45
        L50:
            tz5 r9 = r9.a
            java.lang.Object r9 = r9.p
            wp2 r9 = (defpackage.wp2) r9
            qp2 r9 = r9.m
            java.lang.Object r4 = r9.c
            monitor-enter(r4)
            r9.f = r5     // Catch: java.lang.Throwable -> L6f
            r9.g = r6     // Catch: java.lang.Throwable -> L6f
            r9.h = r1     // Catch: java.lang.Throwable -> L6f
            r9.i = r10     // Catch: java.lang.Throwable -> L6f
            if (r0 == 0) goto L71
            r9.e = r2     // Catch: java.lang.Throwable -> L6f
            bv4 r10 = r9.j     // Catch: java.lang.Throwable -> L6f
            if (r10 == 0) goto L71
            r9.a()     // Catch: java.lang.Throwable -> L6f
            goto L71
        L6f:
            r9 = move-exception
            goto L75
        L71:
            r9.d = r3     // Catch: java.lang.Throwable -> L6f
            monitor-exit(r4)
            return r2
        L75:
            monitor-exit(r4)
            throw r9
        L77:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qy3.requestCursorUpdates(int):boolean");
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(KeyEvent keyEvent) {
        boolean z = this.k;
        if (!z) {
            return z;
        }
        ((BaseInputConnection) ((wp2) this.a.p).k.getValue()).sendKeyEvent(keyEvent);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingRegion(int i, int i2) {
        boolean z = this.k;
        if (z) {
            a(new id4(i, i2));
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingText(CharSequence charSequence, int i) {
        boolean z = this.k;
        if (z) {
            a(new jd4(i, String.valueOf(charSequence)));
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setSelection(int i, int i2) {
        boolean z = this.k;
        if (!z) {
            return z;
        }
        a(new kd4(i, i2));
        return true;
    }
}
