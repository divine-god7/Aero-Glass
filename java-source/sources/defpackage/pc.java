package defpackage;

import android.media.SoundPool;
import android.view.ActionMode;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class pc implements Runnable {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;

    public /* synthetic */ pc(Object obj, byte b) {
        this.o = b;
        this.p = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View findFocus;
        byte b = this.o;
        Boolean bool = null;
        Map map = null;
        Object obj = this.p;
        switch (b) {
            case u42.s /* 0 */:
                ActionMode actionMode = ((rc) obj).h;
                if (actionMode != null) {
                    actionMode.finish();
                    return;
                }
                return;
            case 1:
                ((yg) obj).t++;
                return;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((fi1) obj).a();
                return;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                yd2 yd2Var = (yd2) obj;
                try {
                    yd2Var.c = (Boolean) yd2Var.b.a();
                    return;
                } finally {
                    yd2Var.d.set(false);
                }
            case su3.LONG_FIELD_NUMBER /* 4 */:
                ((SoundPool) obj).release();
                return;
            case 5:
                m40 m40Var = (m40) obj;
                if (((Boolean) ((je) m40Var.q).a()).booleanValue()) {
                    ((qw2) m40Var.o).a();
                    return;
                }
                return;
            case 6:
                p34.setRippleState$lambda$1((p34) obj);
                return;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                View view = (View) obj;
                ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                return;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                iv4 iv4Var = (iv4) obj;
                sk skVar = iv4Var.b;
                iv4Var.n = null;
                z83 z83Var = iv4Var.m;
                View view2 = iv4Var.a;
                if (!view2.isFocused() && (findFocus = view2.getRootView().findFocus()) != null && findFocus.onCheckIsTextEditor()) {
                    z83Var.g();
                    return;
                }
                Object[] objArr = z83Var.o;
                int i = z83Var.q;
                Boolean bool2 = null;
                for (int i2 = 0; i2 < i; i2++) {
                    hv4 hv4Var = (hv4) objArr[i2];
                    int ordinal = hv4Var.ordinal();
                    if (ordinal == 0) {
                        bool = Boolean.TRUE;
                    } else if (ordinal == 1) {
                        bool = Boolean.FALSE;
                    } else if (ordinal != 2 && ordinal != 3) {
                        g24.c();
                        return;
                    } else {
                        if (!x92.j(bool, Boolean.FALSE)) {
                            bool2 = Boolean.valueOf(hv4Var == hv4.q);
                        }
                    }
                    bool2 = bool;
                }
                z83Var.g();
                if (x92.j(bool, Boolean.TRUE)) {
                    ((InputMethodManager) ((yl2) skVar.p).getValue()).restartInput((View) skVar.o);
                }
                if (bool2 != null) {
                    if (bool2.booleanValue()) {
                        ((n13) ((m04) skVar.q).p).o();
                    } else {
                        ((n13) ((m04) skVar.q).p).j();
                    }
                }
                if (x92.j(bool, Boolean.FALSE)) {
                    ((InputMethodManager) ((yl2) skVar.p).getValue()).restartInput((View) skVar.o);
                    return;
                }
                return;
            case 9:
                ij3 ij3Var = (ij3) obj;
                ((AtomicReference) ij3Var.c).set(null);
                synchronized (ij3Var) {
                    if (((AtomicMarkableReference) ij3Var.b).isMarked()) {
                        pd2 pd2Var = (pd2) ((AtomicMarkableReference) ij3Var.b).getReference();
                        synchronized (pd2Var) {
                            map = Collections.unmodifiableMap(new HashMap(pd2Var.a));
                        }
                        AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) ij3Var.b;
                        atomicMarkableReference.set((pd2) atomicMarkableReference.getReference(), false);
                    }
                }
                if (map != null) {
                    q71 q71Var = (q71) ij3Var.d;
                    ((j43) q71Var.b).h((String) q71Var.a, map, ij3Var.a);
                    return;
                }
                return;
            default:
                m40 m40Var2 = (m40) obj;
                ((h54) m40Var2.r).l(new yc(m40Var2, (byte) 13));
                return;
        }
    }
}
