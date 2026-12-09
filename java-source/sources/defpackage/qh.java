package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AutoCompleteTextView;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class qh extends AutoCompleteTextView {
    public static final int[] r = {R.attr.popupBackground};
    public final rh o;
    public final ai p;
    public final tz5 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qh(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130903089);
        th thVar;
        boolean z;
        boolean z2;
        String str;
        String str2;
        boolean z3;
        char c;
        int resourceId;
        ColorStateList G;
        int i;
        int resourceId2;
        ColorStateList colorStateList;
        int resourceId3;
        ColorStateList g;
        int resourceId4;
        int[] iArr = qx3.b;
        Object obj = sy4.a;
        if (!(context.getResources() instanceof uy4)) {
            context.getResources();
            int i2 = k65.a;
        }
        Context context2 = getContext();
        ThreadLocal threadLocal = nx4.a;
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(qx3.c);
        try {
            if (!obtainStyledAttributes.hasValue(117)) {
                Log.e("ThemeUtils", "View " + getClass() + " is an AppCompat widget that can only be used with a Theme.AppCompat theme (or descendant).");
            }
            obtainStyledAttributes.recycle();
            Context context3 = getContext();
            TypedArray obtainStyledAttributes2 = context3.obtainStyledAttributes(attributeSet, r, 2130903089, 0);
            if (obtainStyledAttributes2.hasValue(0)) {
                setDropDownBackgroundDrawable((!obtainStyledAttributes2.hasValue(0) || (resourceId4 = obtainStyledAttributes2.getResourceId(0, 0)) == 0) ? obtainStyledAttributes2.getDrawable(0) : y14.c().d(context3, resourceId4));
            }
            obtainStyledAttributes2.recycle();
            rh rhVar = new rh(this);
            this.o = rhVar;
            Context context4 = getContext();
            int[] iArr2 = qx3.g;
            TypedArray obtainStyledAttributes3 = context4.obtainStyledAttributes(attributeSet, iArr2, 2130903089, 0);
            Context context5 = getContext();
            int i3 = v75.a;
            t75.a(this, context5, iArr2, attributeSet, obtainStyledAttributes3, 2130903089, 0);
            try {
                if (obtainStyledAttributes3.hasValue(0)) {
                    rhVar.c = obtainStyledAttributes3.getResourceId(0, -1);
                    th thVar2 = rhVar.b;
                    Context context6 = getContext();
                    int i4 = rhVar.c;
                    synchronized (thVar2) {
                        g = thVar2.a.g(context6, i4);
                    }
                    if (g != null) {
                        rhVar.b(g);
                    }
                }
                if (obtainStyledAttributes3.hasValue(1)) {
                    if (!obtainStyledAttributes3.hasValue(1) || (resourceId3 = obtainStyledAttributes3.getResourceId(1, 0)) == 0 || (colorStateList = o35.G(context4, resourceId3)) == null) {
                        colorStateList = obtainStyledAttributes3.getColorStateList(1);
                    }
                    setBackgroundTintList(colorStateList);
                }
                if (obtainStyledAttributes3.hasValue(2)) {
                    setBackgroundTintMode(m01.a(obtainStyledAttributes3.getInt(2, -1)));
                }
                obtainStyledAttributes3.recycle();
                ai aiVar = new ai(this);
                this.p = aiVar;
                int[] iArr3 = qx3.f;
                ei eiVar = aiVar.i;
                Context context7 = getContext();
                synchronized (th.class) {
                    try {
                        if (th.c == null) {
                            th.b();
                        }
                        thVar = th.c;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                int[] iArr4 = qx3.a;
                TypedArray obtainStyledAttributes4 = context7.obtainStyledAttributes(attributeSet, iArr4, 2130903089, 0);
                t75.a(this, getContext(), iArr4, attributeSet, obtainStyledAttributes4, 2130903089, 0);
                int resourceId5 = obtainStyledAttributes4.getResourceId(0, -1);
                if (obtainStyledAttributes4.hasValue(3)) {
                    aiVar.b = ai.c(context7, thVar, obtainStyledAttributes4.getResourceId(3, 0));
                }
                if (obtainStyledAttributes4.hasValue(1)) {
                    aiVar.c = ai.c(context7, thVar, obtainStyledAttributes4.getResourceId(1, 0));
                }
                if (obtainStyledAttributes4.hasValue(4)) {
                    aiVar.d = ai.c(context7, thVar, obtainStyledAttributes4.getResourceId(4, 0));
                }
                if (obtainStyledAttributes4.hasValue(2)) {
                    aiVar.e = ai.c(context7, thVar, obtainStyledAttributes4.getResourceId(2, 0));
                }
                if (obtainStyledAttributes4.hasValue(5)) {
                    aiVar.f = ai.c(context7, thVar, obtainStyledAttributes4.getResourceId(5, 0));
                }
                if (obtainStyledAttributes4.hasValue(6)) {
                    aiVar.g = ai.c(context7, thVar, obtainStyledAttributes4.getResourceId(6, 0));
                }
                obtainStyledAttributes4.recycle();
                boolean z4 = getTransformationMethod() instanceof PasswordTransformationMethod;
                if (resourceId5 != -1) {
                    TypedArray obtainStyledAttributes5 = context7.obtainStyledAttributes(resourceId5, iArr3);
                    ki0 ki0Var = new ki0(context7, obtainStyledAttributes5);
                    if (z4 || !obtainStyledAttributes5.hasValue(14)) {
                        z = false;
                        z2 = false;
                    } else {
                        z2 = obtainStyledAttributes5.getBoolean(14, false);
                        z = true;
                    }
                    aiVar.d(context7, ki0Var);
                    str2 = obtainStyledAttributes5.hasValue(15) ? obtainStyledAttributes5.getString(15) : null;
                    str = obtainStyledAttributes5.hasValue(13) ? obtainStyledAttributes5.getString(13) : null;
                    ki0Var.w();
                } else {
                    z = false;
                    z2 = false;
                    str = null;
                    str2 = null;
                }
                TypedArray obtainStyledAttributes6 = context7.obtainStyledAttributes(attributeSet, iArr3, 2130903089, 0);
                ki0 ki0Var2 = new ki0(context7, obtainStyledAttributes6);
                if (!z4 && obtainStyledAttributes6.hasValue(14)) {
                    z2 = obtainStyledAttributes6.getBoolean(14, false);
                    z = true;
                }
                boolean z5 = z2;
                str2 = obtainStyledAttributes6.hasValue(15) ? obtainStyledAttributes6.getString(15) : str2;
                str = obtainStyledAttributes6.hasValue(13) ? obtainStyledAttributes6.getString(13) : str;
                if (obtainStyledAttributes6.hasValue(0) && obtainStyledAttributes6.getDimensionPixelSize(0, -1) == 0) {
                    setTextSize(0, 0.0f);
                }
                aiVar.d(context7, ki0Var2);
                ki0Var2.w();
                if (!z4 && z) {
                    setAllCaps(z5);
                }
                Typeface typeface = aiVar.l;
                if (typeface != null) {
                    if (aiVar.k == -1) {
                        setTypeface(typeface, aiVar.j);
                    } else {
                        setTypeface(typeface);
                    }
                }
                if (str != null) {
                    yh.d(this, str);
                }
                if (str2 != null) {
                    xh.b(this, xh.a(str2));
                }
                Context context8 = eiVar.h;
                TypedArray obtainStyledAttributes7 = context8.obtainStyledAttributes(attributeSet, iArr, 2130903089, 0);
                qh qhVar = eiVar.g;
                t75.a(qhVar, qhVar.getContext(), iArr, attributeSet, obtainStyledAttributes7, 2130903089, 0);
                if (obtainStyledAttributes7.hasValue(5)) {
                    eiVar.a = obtainStyledAttributes7.getInt(5, 0);
                }
                float dimension = obtainStyledAttributes7.hasValue(4) ? obtainStyledAttributes7.getDimension(4, -1.0f) : -1.0f;
                float dimension2 = obtainStyledAttributes7.hasValue(2) ? obtainStyledAttributes7.getDimension(2, -1.0f) : -1.0f;
                float dimension3 = obtainStyledAttributes7.hasValue(1) ? obtainStyledAttributes7.getDimension(1, -1.0f) : -1.0f;
                if (!obtainStyledAttributes7.hasValue(3) || (resourceId2 = obtainStyledAttributes7.getResourceId(3, 0)) <= 0) {
                    z3 = false;
                    c = 3;
                } else {
                    c = 3;
                    TypedArray obtainTypedArray = obtainStyledAttributes7.getResources().obtainTypedArray(resourceId2);
                    int length = obtainTypedArray.length();
                    int[] iArr5 = new int[length];
                    z3 = false;
                    if (length > 0) {
                        for (int i5 = 0; i5 < length; i5++) {
                            iArr5[i5] = obtainTypedArray.getDimensionPixelSize(i5, -1);
                        }
                        int[] a = ei.a(iArr5);
                        eiVar.e = a;
                        boolean z6 = a.length > 0;
                        eiVar.f = z6;
                        if (z6) {
                            eiVar.a = 1;
                            eiVar.c = a[0];
                            eiVar.d = a[r5 - 1];
                            eiVar.b = -1.0f;
                        }
                    }
                    obtainTypedArray.recycle();
                }
                obtainStyledAttributes7.recycle();
                int i6 = eiVar.a;
                if (i6 == 1) {
                    boolean z7 = eiVar.f;
                    if (!z7) {
                        DisplayMetrics displayMetrics = context8.getResources().getDisplayMetrics();
                        if (dimension2 == -1.0f) {
                            i = 2;
                            dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                        } else {
                            i = 2;
                        }
                        dimension3 = dimension3 == -1.0f ? TypedValue.applyDimension(i, 112.0f, displayMetrics) : dimension3;
                        dimension = dimension == -1.0f ? 1.0f : dimension;
                        if (dimension2 <= 0.0f) {
                            throw new IllegalArgumentException("Minimum auto-size text size (" + dimension2 + "px) is less or equal to (0px)");
                        }
                        if (dimension3 <= dimension2) {
                            kp.q(ru3.m("Maximum auto-size text size (", dimension3, "px) is less or equal to minimum auto-size text size (", dimension2, "px)"));
                            throw null;
                        }
                        if (dimension <= 0.0f) {
                            throw new IllegalArgumentException("The auto-size step granularity (" + dimension + "px) is less or equal to (0px)");
                        }
                        eiVar.a = 1;
                        eiVar.c = dimension2;
                        eiVar.d = dimension3;
                        eiVar.b = dimension;
                        eiVar.f = z3;
                        i6 = 1;
                        z7 = false;
                    }
                    if (i6 == 1 && (!z7 || eiVar.e.length == 0)) {
                        int floor = ((int) Math.floor((eiVar.d - eiVar.c) / eiVar.b)) + 1;
                        int[] iArr6 = new int[floor];
                        for (int i7 = 0; i7 < floor; i7++) {
                            iArr6[i7] = Math.round((i7 * eiVar.b) + eiVar.c);
                        }
                        eiVar.e = ei.a(iArr6);
                    }
                }
                int i8 = k85.a;
                if (eiVar.a != 0) {
                    int[] iArr7 = eiVar.e;
                    if (iArr7.length > 0) {
                        if (yh.a(this) != -1.0f) {
                            yh.b(this, Math.round(eiVar.c), Math.round(eiVar.d), Math.round(eiVar.b), 0);
                        } else {
                            yh.c(this, iArr7, 0);
                        }
                    }
                }
                TypedArray obtainStyledAttributes8 = context7.obtainStyledAttributes(attributeSet, iArr);
                int resourceId6 = obtainStyledAttributes8.getResourceId(8, -1);
                Drawable a2 = resourceId6 != -1 ? thVar.a(context7, resourceId6) : null;
                int resourceId7 = obtainStyledAttributes8.getResourceId(13, -1);
                Drawable a3 = resourceId7 != -1 ? thVar.a(context7, resourceId7) : null;
                int resourceId8 = obtainStyledAttributes8.getResourceId(9, -1);
                Drawable a4 = resourceId8 != -1 ? thVar.a(context7, resourceId8) : null;
                int resourceId9 = obtainStyledAttributes8.getResourceId(6, -1);
                Drawable a5 = resourceId9 != -1 ? thVar.a(context7, resourceId9) : null;
                int resourceId10 = obtainStyledAttributes8.getResourceId(10, -1);
                Drawable a6 = resourceId10 != -1 ? thVar.a(context7, resourceId10) : null;
                int resourceId11 = obtainStyledAttributes8.getResourceId(7, -1);
                Drawable a7 = resourceId11 != -1 ? thVar.a(context7, resourceId11) : null;
                if (a6 != null || a7 != null) {
                    Drawable[] a8 = wh.a(this);
                    wh.b(this, a6 == null ? a8[0] : a6, a3 == null ? a8[1] : a3, a7 == null ? a8[2] : a7, a5 == null ? a8[c] : a5);
                } else if (a2 != null || a3 != null || a4 != null || a5 != null) {
                    Drawable[] a9 = wh.a(this);
                    Drawable drawable = a9[0];
                    if (drawable == null && a9[2] == null) {
                        Drawable[] compoundDrawables = getCompoundDrawables();
                        setCompoundDrawablesWithIntrinsicBounds(a2 == null ? compoundDrawables[0] : a2, a3 == null ? compoundDrawables[1] : a3, a4 == null ? compoundDrawables[2] : a4, a5 == null ? compoundDrawables[c] : a5);
                    } else {
                        wh.b(this, drawable, a3 == null ? a9[1] : a3, a9[2], a5 == null ? a9[c] : a5);
                    }
                }
                if (obtainStyledAttributes8.hasValue(11)) {
                    setCompoundDrawableTintList((!obtainStyledAttributes8.hasValue(11) || (resourceId = obtainStyledAttributes8.getResourceId(11, 0)) == 0 || (G = o35.G(context7, resourceId)) == null) ? obtainStyledAttributes8.getColorStateList(11) : G);
                }
                int i9 = -1;
                if (obtainStyledAttributes8.hasValue(12)) {
                    setCompoundDrawableTintMode(m01.a(obtainStyledAttributes8.getInt(12, -1)));
                }
                int dimensionPixelSize = obtainStyledAttributes8.getDimensionPixelSize(15, -1);
                int dimensionPixelSize2 = obtainStyledAttributes8.getDimensionPixelSize(18, -1);
                int dimensionPixelSize3 = obtainStyledAttributes8.getDimensionPixelSize(19, -1);
                obtainStyledAttributes8.recycle();
                if (dimensionPixelSize != -1) {
                    if (dimensionPixelSize < 0) {
                        kp.k();
                        throw null;
                    }
                    setFirstBaselineToTopHeight(dimensionPixelSize);
                }
                if (dimensionPixelSize2 != -1) {
                    if (dimensionPixelSize2 < 0) {
                        kp.k();
                        throw null;
                    }
                    Paint.FontMetricsInt fontMetricsInt = getPaint().getFontMetricsInt();
                    int i10 = getIncludeFontPadding() ? fontMetricsInt.bottom : fontMetricsInt.descent;
                    if (dimensionPixelSize2 > Math.abs(i10)) {
                        setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), dimensionPixelSize2 - i10);
                    }
                    i9 = -1;
                }
                if (dimensionPixelSize3 != i9) {
                    if (dimensionPixelSize3 < 0) {
                        kp.k();
                        throw null;
                    }
                    if (dimensionPixelSize3 != getPaint().getFontMetricsInt(null)) {
                        setLineSpacing(dimensionPixelSize3 - r0, 1.0f);
                    }
                }
                this.p.b();
                tz5 tz5Var = new tz5(this);
                this.q = tz5Var;
                obtainStyledAttributes3 = getContext().obtainStyledAttributes(attributeSet, iArr, 2130903089, 0);
                try {
                    boolean z8 = obtainStyledAttributes3.hasValue(14) ? obtainStyledAttributes3.getBoolean(14, true) : true;
                    obtainStyledAttributes3.recycle();
                    tz5Var.z(z8);
                    KeyListener keyListener = getKeyListener();
                    if (keyListener instanceof NumberKeyListener) {
                        return;
                    }
                    boolean isFocusable = super.isFocusable();
                    boolean isClickable = super.isClickable();
                    boolean isLongClickable = super.isLongClickable();
                    int inputType = super.getInputType();
                    KeyListener m = tz5Var.m(keyListener);
                    if (m == keyListener) {
                        return;
                    }
                    super.setKeyListener(m);
                    super.setRawInputType(inputType);
                    super.setFocusable(isFocusable);
                    super.setClickable(isClickable);
                    super.setLongClickable(isLongClickable);
                } finally {
                }
            } finally {
            }
        } catch (Throwable th2) {
            obtainStyledAttributes.recycle();
            throw th2;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        rh rhVar = this.o;
        if (rhVar != null) {
            rhVar.a();
        }
        ai aiVar = this.p;
        if (aiVar != null) {
            aiVar.b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return super.getCustomSelectionActionModeCallback();
    }

    public ColorStateList getSupportBackgroundTintList() {
        ty4 ty4Var;
        rh rhVar = this.o;
        if (rhVar == null || (ty4Var = rhVar.e) == null) {
            return null;
        }
        return ty4Var.a;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        ty4 ty4Var;
        rh rhVar = this.o;
        if (rhVar == null || (ty4Var = rhVar.e) == null) {
            return null;
        }
        return ty4Var.b;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        ty4 ty4Var = this.p.h;
        if (ty4Var != null) {
            return ty4Var.a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        ty4 ty4Var = this.p.h;
        if (ty4Var != null) {
            return ty4Var.b;
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (onCreateInputConnection != null && editorInfo.hintText == null) {
            for (ViewParent parent = getParent(); parent instanceof View; parent = parent.getParent()) {
            }
        }
        qs1 qs1Var = (qs1) this.q.p;
        if (onCreateInputConnection == null) {
            return null;
        }
        return onCreateInputConnection instanceof e31 ? onCreateInputConnection : new e31((qh) ((c23) qs1Var.o).p, onCreateInputConnection, editorInfo);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        rh rhVar = this.o;
        if (rhVar != null) {
            rhVar.c = -1;
            rhVar.b(null);
            rhVar.a();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        ColorStateList colorStateList;
        super.setBackgroundResource(i);
        rh rhVar = this.o;
        if (rhVar != null) {
            rhVar.c = i;
            th thVar = rhVar.b;
            if (thVar != null) {
                Context context = rhVar.a.getContext();
                synchronized (thVar) {
                    colorStateList = thVar.a.g(context, i);
                }
            } else {
                colorStateList = null;
            }
            rhVar.b(colorStateList);
            rhVar.a();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        ai aiVar = this.p;
        if (aiVar != null) {
            aiVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        ai aiVar = this.p;
        if (aiVar != null) {
            aiVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(callback);
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i) {
        setDropDownBackgroundDrawable(y14.c().d(getContext(), i));
    }

    public void setEmojiCompatEnabled(boolean z) {
        this.q.z(z);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.q.m(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        rh rhVar = this.o;
        if (rhVar != null) {
            ty4 ty4Var = rhVar.e;
            if (ty4Var == null) {
                ty4Var = new ty4();
                rhVar.e = ty4Var;
            }
            ty4Var.a = colorStateList;
            ty4Var.d = true;
            rhVar.a();
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        rh rhVar = this.o;
        if (rhVar != null) {
            ty4 ty4Var = rhVar.e;
            if (ty4Var == null) {
                ty4Var = new ty4();
                rhVar.e = ty4Var;
            }
            ty4Var.b = mode;
            ty4Var.c = true;
            rhVar.a();
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        ai aiVar = this.p;
        ty4 ty4Var = aiVar.h;
        if (ty4Var == null) {
            ty4Var = new ty4();
            aiVar.h = ty4Var;
        }
        ty4 ty4Var2 = ty4Var;
        ty4Var.a = colorStateList;
        ty4Var.d = colorStateList != null;
        aiVar.b = ty4Var2;
        aiVar.c = ty4Var2;
        aiVar.d = ty4Var2;
        aiVar.e = ty4Var2;
        aiVar.f = ty4Var2;
        aiVar.g = ty4Var2;
        aiVar.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        ai aiVar = this.p;
        ty4 ty4Var = aiVar.h;
        if (ty4Var == null) {
            ty4Var = new ty4();
            aiVar.h = ty4Var;
        }
        ty4 ty4Var2 = ty4Var;
        ty4Var.b = mode;
        ty4Var.c = mode != null;
        aiVar.b = ty4Var2;
        aiVar.c = ty4Var2;
        aiVar.d = ty4Var2;
        aiVar.e = ty4Var2;
        aiVar.f = ty4Var2;
        aiVar.g = ty4Var2;
        aiVar.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        String string;
        super.setTextAppearance(context, i);
        ai aiVar = this.p;
        if (aiVar != null) {
            qh qhVar = aiVar.a;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i, qx3.f);
            ki0 ki0Var = new ki0(context, obtainStyledAttributes);
            if (obtainStyledAttributes.hasValue(14)) {
                qhVar.setAllCaps(obtainStyledAttributes.getBoolean(14, false));
            }
            if (obtainStyledAttributes.hasValue(0) && obtainStyledAttributes.getDimensionPixelSize(0, -1) == 0) {
                qhVar.setTextSize(0, 0.0f);
            }
            aiVar.d(context, ki0Var);
            if (obtainStyledAttributes.hasValue(13) && (string = obtainStyledAttributes.getString(13)) != null) {
                yh.d(qhVar, string);
            }
            ki0Var.w();
            Typeface typeface = aiVar.l;
            if (typeface != null) {
                qhVar.setTypeface(typeface, aiVar.j);
            }
        }
    }
}
