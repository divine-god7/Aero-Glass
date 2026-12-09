package androidx.appcompat.widget;

import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import defpackage.ds2;
import defpackage.h94;
import defpackage.i94;
import defpackage.j94;
import defpackage.k94;
import defpackage.ki0;
import defpackage.l94;
import defpackage.m94;
import defpackage.n94;
import defpackage.o94;
import defpackage.p94;
import defpackage.q94;
import defpackage.qh;
import defpackage.qx3;
import defpackage.r94;
import defpackage.s94;
import defpackage.t75;
import defpackage.v75;
import defpackage.wk0;
import defpackage.xp4;
import defpackage.y05;
import defpackage.y14;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public class SearchView extends ds2 {
    public static final /* synthetic */ int s0 = 0;
    public final SearchAutoComplete D;
    public final View E;
    public final View F;
    public final View G;
    public final ImageView H;
    public final ImageView I;
    public final ImageView J;
    public final ImageView K;
    public final View L;
    public s94 M;
    public final Rect N;
    public final Rect O;
    public final int[] P;
    public final int[] Q;
    public final ImageView R;
    public final Drawable S;
    public final int T;
    public final int U;
    public final Intent V;
    public final Intent W;
    public final CharSequence a0;
    public View.OnFocusChangeListener b0;
    public View.OnClickListener c0;
    public boolean d0;
    public boolean e0;
    public wk0 f0;
    public boolean g0;
    public CharSequence h0;
    public boolean i0;
    public boolean j0;
    public int k0;
    public boolean l0;
    public Editable m0;
    public SearchableInfo n0;
    public Bundle o0;
    public final i94 p0;
    public final i94 q0;
    public final WeakHashMap r0;

    public SearchView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        int resourceId;
        byte b = 1;
        this.o = true;
        this.p = -1;
        byte b2 = 0;
        this.q = 0;
        this.s = 8388659;
        int[] iArr = qx3.d;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, 0);
        int i2 = v75.a;
        t75.a(this, context, iArr, attributeSet, obtainStyledAttributes, i, 0);
        int i3 = obtainStyledAttributes.getInt(1, -1);
        if (i3 >= 0) {
            setOrientation(i3);
        }
        int i4 = obtainStyledAttributes.getInt(0, -1);
        if (i4 >= 0) {
            setGravity(i4);
        }
        boolean z = obtainStyledAttributes.getBoolean(2, true);
        if (!z) {
            setBaselineAligned(z);
        }
        this.u = obtainStyledAttributes.getFloat(4, -1.0f);
        this.p = obtainStyledAttributes.getInt(3, -1);
        this.v = obtainStyledAttributes.getBoolean(7, false);
        setDividerDrawable((!obtainStyledAttributes.hasValue(5) || (resourceId = obtainStyledAttributes.getResourceId(5, 0)) == 0) ? obtainStyledAttributes.getDrawable(5) : y14.c().d(context, resourceId));
        this.B = obtainStyledAttributes.getInt(8, 0);
        this.C = obtainStyledAttributes.getDimensionPixelSize(6, 0);
        obtainStyledAttributes.recycle();
        this.N = new Rect();
        this.O = new Rect();
        this.P = new int[2];
        this.Q = new int[2];
        this.p0 = new i94(this, b2);
        this.q0 = new i94(this, b);
        this.r0 = new WeakHashMap();
        a aVar = new a(this);
        b bVar = new b(this);
        l94 l94Var = new l94(this);
        m94 m94Var = new m94(this);
        n94 n94Var = new n94(this);
        h94 h94Var = new h94(this);
        int[] iArr2 = qx3.e;
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i, 0);
        ki0 ki0Var = new ki0(context, obtainStyledAttributes2);
        t75.a(this, context, iArr2, attributeSet, obtainStyledAttributes2, i, 0);
        LayoutInflater.from(context).inflate(obtainStyledAttributes2.getResourceId(9, 2131492889), (ViewGroup) this, true);
        SearchAutoComplete searchAutoComplete = (SearchAutoComplete) findViewById(2131296419);
        this.D = searchAutoComplete;
        searchAutoComplete.setSearchView(this);
        this.E = findViewById(2131296415);
        View findViewById = findViewById(2131296418);
        this.F = findViewById;
        View findViewById2 = findViewById(2131296435);
        this.G = findViewById2;
        ImageView imageView = (ImageView) findViewById(2131296413);
        this.H = imageView;
        ImageView imageView2 = (ImageView) findViewById(2131296416);
        this.I = imageView2;
        ImageView imageView3 = (ImageView) findViewById(2131296414);
        this.J = imageView3;
        ImageView imageView4 = (ImageView) findViewById(2131296420);
        this.K = imageView4;
        ImageView imageView5 = (ImageView) findViewById(2131296417);
        this.R = imageView5;
        findViewById.setBackground(ki0Var.n(10));
        findViewById2.setBackground(ki0Var.n(14));
        imageView.setImageDrawable(ki0Var.n(13));
        imageView2.setImageDrawable(ki0Var.n(7));
        imageView3.setImageDrawable(ki0Var.n(4));
        imageView4.setImageDrawable(ki0Var.n(16));
        imageView5.setImageDrawable(ki0Var.n(13));
        this.S = ki0Var.n(12);
        y05.a(imageView, getResources().getString(2131755029));
        this.T = obtainStyledAttributes2.getResourceId(15, 2131492888);
        this.U = obtainStyledAttributes2.getResourceId(5, 0);
        imageView.setOnClickListener(aVar);
        imageView3.setOnClickListener(aVar);
        imageView2.setOnClickListener(aVar);
        imageView4.setOnClickListener(aVar);
        searchAutoComplete.setOnClickListener(aVar);
        searchAutoComplete.addTextChangedListener(h94Var);
        searchAutoComplete.setOnEditorActionListener(l94Var);
        searchAutoComplete.setOnItemClickListener(m94Var);
        searchAutoComplete.setOnItemSelectedListener(n94Var);
        searchAutoComplete.setOnKeyListener(bVar);
        searchAutoComplete.setOnFocusChangeListener(new j94(this));
        setIconifiedByDefault(obtainStyledAttributes2.getBoolean(8, true));
        int dimensionPixelSize = obtainStyledAttributes2.getDimensionPixelSize(1, -1);
        if (dimensionPixelSize != -1) {
            setMaxWidth(dimensionPixelSize);
        }
        this.a0 = obtainStyledAttributes2.getText(6);
        this.h0 = obtainStyledAttributes2.getText(11);
        int i5 = obtainStyledAttributes2.getInt(3, -1);
        if (i5 != -1) {
            setImeOptions(i5);
        }
        int i6 = obtainStyledAttributes2.getInt(2, -1);
        if (i6 != -1) {
            setInputType(i6);
        }
        setFocusable(obtainStyledAttributes2.getBoolean(0, true));
        ki0Var.w();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.V = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.W = intent2;
        intent2.addFlags(268435456);
        View findViewById3 = findViewById(searchAutoComplete.getDropDownAnchor());
        this.L = findViewById3;
        if (findViewById3 != null) {
            findViewById3.addOnLayoutChangeListener(new k94(this));
        }
        p(this.d0);
        m();
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(2131099702);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(2131099703);
    }

    private void setQuery(CharSequence charSequence) {
        SearchAutoComplete searchAutoComplete = this.D;
        searchAutoComplete.setText(charSequence);
        searchAutoComplete.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void clearFocus() {
        this.j0 = true;
        super.clearFocus();
        SearchAutoComplete searchAutoComplete = this.D;
        searchAutoComplete.clearFocus();
        searchAutoComplete.setImeVisibility(false);
        this.j0 = false;
    }

    public final Intent d(String str, Uri uri, String str2, String str3) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.m0);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.o0;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        intent.setComponent(this.n0.getSearchActivity());
        return intent;
    }

    public final Intent e(Intent intent, SearchableInfo searchableInfo) {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1107296256);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.o0;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        Resources resources = getResources();
        String string = searchableInfo.getVoiceLanguageModeId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageModeId()) : "free_form";
        String string2 = searchableInfo.getVoicePromptTextId() != 0 ? resources.getString(searchableInfo.getVoicePromptTextId()) : null;
        String string3 = searchableInfo.getVoiceLanguageId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageId()) : null;
        int voiceMaxResults = searchableInfo.getVoiceMaxResults() != 0 ? searchableInfo.getVoiceMaxResults() : 1;
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", string);
        intent3.putExtra("android.speech.extra.PROMPT", string2);
        intent3.putExtra("android.speech.extra.LANGUAGE", string3);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", voiceMaxResults);
        intent3.putExtra("calling_package", searchActivity != null ? searchActivity.flattenToShortString() : null);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    public final void f() {
        SearchAutoComplete searchAutoComplete = this.D;
        if (!TextUtils.isEmpty(searchAutoComplete.getText())) {
            searchAutoComplete.setText("");
            searchAutoComplete.requestFocus();
            searchAutoComplete.setImeVisibility(true);
        } else if (this.d0) {
            clearFocus();
            p(true);
        }
    }

    public final void g(int i) {
        int i2;
        String g;
        Cursor cursor = this.f0.c;
        if (cursor != null && cursor.moveToPosition(i)) {
            Intent intent = null;
            try {
                int i3 = xp4.x;
                String g2 = xp4.g(cursor, cursor.getColumnIndex("suggest_intent_action"));
                if (g2 == null) {
                    g2 = this.n0.getSuggestIntentAction();
                }
                if (g2 == null) {
                    g2 = "android.intent.action.SEARCH";
                }
                String g3 = xp4.g(cursor, cursor.getColumnIndex("suggest_intent_data"));
                if (g3 == null) {
                    g3 = this.n0.getSuggestIntentData();
                }
                if (g3 != null && (g = xp4.g(cursor, cursor.getColumnIndex("suggest_intent_data_id"))) != null) {
                    g3 = g3 + "/" + Uri.encode(g);
                }
                intent = d(g2, g3 == null ? null : Uri.parse(g3), xp4.g(cursor, cursor.getColumnIndex("suggest_intent_extra_data")), xp4.g(cursor, cursor.getColumnIndex("suggest_intent_query")));
            } catch (RuntimeException e) {
                try {
                    i2 = cursor.getPosition();
                } catch (RuntimeException unused) {
                    i2 = -1;
                }
                Log.w("SearchView", "Search suggestions cursor at row " + i2 + " returned exception.", e);
            }
            if (intent != null) {
                try {
                    getContext().startActivity(intent);
                } catch (RuntimeException e2) {
                    Log.e("SearchView", "Failed launch activity: " + intent, e2);
                }
            }
        }
        SearchAutoComplete searchAutoComplete = this.D;
        searchAutoComplete.setImeVisibility(false);
        searchAutoComplete.dismissDropDown();
    }

    public int getImeOptions() {
        return this.D.getImeOptions();
    }

    public int getInputType() {
        return this.D.getInputType();
    }

    public int getMaxWidth() {
        return this.k0;
    }

    public CharSequence getQuery() {
        return this.D.getText();
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence = this.h0;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.n0;
        return (searchableInfo == null || searchableInfo.getHintId() == 0) ? this.a0 : getContext().getText(this.n0.getHintId());
    }

    public int getSuggestionCommitIconResId() {
        return this.U;
    }

    public int getSuggestionRowLayout() {
        return this.T;
    }

    public wk0 getSuggestionsAdapter() {
        return this.f0;
    }

    public final void h(int i) {
        Editable text = this.D.getText();
        Cursor cursor = this.f0.c;
        if (cursor == null) {
            return;
        }
        if (!cursor.moveToPosition(i)) {
            setQuery(text);
            return;
        }
        String c = this.f0.c(cursor);
        if (c != null) {
            setQuery(c);
        } else {
            setQuery(text);
        }
    }

    public final void i(CharSequence charSequence) {
        setQuery(charSequence);
    }

    public final void j() {
        SearchAutoComplete searchAutoComplete = this.D;
        Editable text = searchAutoComplete.getText();
        if (text == null || TextUtils.getTrimmedLength(text) <= 0) {
            return;
        }
        if (this.n0 != null) {
            getContext().startActivity(d("android.intent.action.SEARCH", null, null, text.toString()));
        }
        searchAutoComplete.setImeVisibility(false);
        searchAutoComplete.dismissDropDown();
    }

    public final void k() {
        boolean isEmpty = TextUtils.isEmpty(this.D.getText());
        int i = !isEmpty || this.d0 ? 0 : 8;
        ImageView imageView = this.J;
        imageView.setVisibility(i);
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            drawable.setState(!isEmpty ? ViewGroup.ENABLED_STATE_SET : ViewGroup.EMPTY_STATE_SET);
        }
    }

    public final void l() {
        int[] iArr = this.D.hasFocus() ? ViewGroup.FOCUSED_STATE_SET : ViewGroup.EMPTY_STATE_SET;
        Drawable background = this.F.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.G.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    public final void m() {
        Drawable drawable;
        CharSequence queryHint = getQueryHint();
        if (queryHint == null) {
            queryHint = "";
        }
        boolean z = this.d0;
        SearchAutoComplete searchAutoComplete = this.D;
        if (z && (drawable = this.S) != null) {
            int textSize = (int) (searchAutoComplete.getTextSize() * 1.25d);
            drawable.setBounds(0, 0, textSize, textSize);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
            spannableStringBuilder.setSpan(new ImageSpan(drawable), 1, 2, 33);
            spannableStringBuilder.append(queryHint);
            queryHint = spannableStringBuilder;
        }
        searchAutoComplete.setHint(queryHint);
    }

    public final void n() {
        this.G.setVisibility(((this.g0 || this.l0) && !this.e0 && (this.I.getVisibility() == 0 || this.K.getVisibility() == 0)) ? 0 : 8);
    }

    public final void o(boolean z) {
        boolean z2 = this.g0;
        this.I.setVisibility((!z2 || !(z2 || this.l0) || this.e0 || !hasFocus() || (!z && this.l0)) ? 8 : 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.p0);
        post(this.q0);
        super.onDetachedFromWindow();
    }

    @Override // defpackage.ds2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            SearchAutoComplete searchAutoComplete = this.D;
            int[] iArr = this.P;
            searchAutoComplete.getLocationInWindow(iArr);
            int[] iArr2 = this.Q;
            getLocationInWindow(iArr2);
            int i5 = iArr[1] - iArr2[1];
            int i6 = iArr[0] - iArr2[0];
            int width = searchAutoComplete.getWidth() + i6;
            int height = searchAutoComplete.getHeight() + i5;
            Rect rect = this.N;
            rect.set(i6, i5, width, height);
            int i7 = rect.left;
            int i8 = rect.right;
            int i9 = i4 - i2;
            Rect rect2 = this.O;
            rect2.set(i7, 0, i8, i9);
            s94 s94Var = this.M;
            if (s94Var == null) {
                s94 s94Var2 = new s94(rect2, rect, searchAutoComplete);
                this.M = s94Var2;
                setTouchDelegate(s94Var2);
            } else {
                s94Var.b.set(rect2);
                Rect rect3 = s94Var.d;
                rect3.set(rect2);
                int i10 = -s94Var.e;
                rect3.inset(i10, i10);
                s94Var.c.set(rect);
            }
        }
    }

    @Override // defpackage.ds2, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        if (this.e0) {
            super.onMeasure(i, i2);
            return;
        }
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE) {
            int i4 = this.k0;
            size = i4 > 0 ? Math.min(i4, size) : Math.min(getPreferredWidth(), size);
        } else if (mode == 0) {
            size = this.k0;
            if (size <= 0) {
                size = getPreferredWidth();
            }
        } else if (mode == 1073741824 && (i3 = this.k0) > 0) {
            size = Math.min(i3, size);
        }
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(getPreferredHeight(), size2);
        } else if (mode2 == 0) {
            size2 = getPreferredHeight();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof r94)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        r94 r94Var = (r94) parcelable;
        super.onRestoreInstanceState(r94Var.o);
        p(r94Var.q);
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        r94 r94Var = new r94(super.onSaveInstanceState());
        r94Var.q = this.e0;
        return r94Var;
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        post(this.p0);
    }

    public final void p(boolean z) {
        this.e0 = z;
        int i = 8;
        int i2 = z ? 0 : 8;
        boolean isEmpty = TextUtils.isEmpty(this.D.getText());
        this.H.setVisibility(i2);
        o(!isEmpty);
        this.E.setVisibility(z ? 8 : 0);
        ImageView imageView = this.R;
        imageView.setVisibility((imageView.getDrawable() == null || this.d0) ? 8 : 0);
        k();
        if (this.l0 && !this.e0 && isEmpty) {
            this.I.setVisibility(8);
            i = 0;
        }
        this.K.setVisibility(i);
        n();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i, Rect rect) {
        if (this.j0 || !isFocusable()) {
            return false;
        }
        if (this.e0) {
            return super.requestFocus(i, rect);
        }
        boolean requestFocus = this.D.requestFocus(i, rect);
        if (requestFocus) {
            p(false);
        }
        return requestFocus;
    }

    public void setAppSearchData(Bundle bundle) {
        this.o0 = bundle;
    }

    public void setIconified(boolean z) {
        if (z) {
            f();
            return;
        }
        p(false);
        SearchAutoComplete searchAutoComplete = this.D;
        searchAutoComplete.requestFocus();
        searchAutoComplete.setImeVisibility(true);
        View.OnClickListener onClickListener = this.c0;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    public void setIconifiedByDefault(boolean z) {
        if (this.d0 == z) {
            return;
        }
        this.d0 = z;
        p(z);
        m();
    }

    public void setImeOptions(int i) {
        this.D.setImeOptions(i);
    }

    public void setInputType(int i) {
        this.D.setInputType(i);
    }

    public void setMaxWidth(int i) {
        this.k0 = i;
        requestLayout();
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.b0 = onFocusChangeListener;
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.c0 = onClickListener;
    }

    public void setQueryHint(CharSequence charSequence) {
        this.h0 = charSequence;
        m();
    }

    public void setQueryRefinementEnabled(boolean z) {
        this.i0 = z;
        wk0 wk0Var = this.f0;
        if (wk0Var instanceof xp4) {
            ((xp4) wk0Var).p = z ? 2 : 1;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0095, code lost:
    
        if (getContext().getPackageManager().resolveActivity(r0, 65536) != null) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setSearchableInfo(android.app.SearchableInfo r7) {
        /*
            r6 = this;
            r6.n0 = r7
            r0 = 0
            r1 = 1
            androidx.appcompat.widget.SearchView$SearchAutoComplete r2 = r6.D
            if (r7 == 0) goto L65
            int r7 = r7.getSuggestThreshold()
            r2.setThreshold(r7)
            android.app.SearchableInfo r7 = r6.n0
            int r7 = r7.getImeOptions()
            r2.setImeOptions(r7)
            android.app.SearchableInfo r7 = r6.n0
            int r7 = r7.getInputType()
            r3 = r7 & 15
            if (r3 != r1) goto L31
            r3 = -65537(0xfffffffffffeffff, float:NaN)
            r7 = r7 & r3
            android.app.SearchableInfo r3 = r6.n0
            java.lang.String r3 = r3.getSuggestAuthority()
            if (r3 == 0) goto L31
            r3 = 589824(0x90000, float:8.2652E-40)
            r7 = r7 | r3
        L31:
            r2.setInputType(r7)
            wk0 r7 = r6.f0
            if (r7 == 0) goto L3b
            r7.b(r0)
        L3b:
            android.app.SearchableInfo r7 = r6.n0
            java.lang.String r7 = r7.getSuggestAuthority()
            if (r7 == 0) goto L62
            xp4 r7 = new xp4
            android.content.Context r3 = r6.getContext()
            android.app.SearchableInfo r4 = r6.n0
            java.util.WeakHashMap r5 = r6.r0
            r7.<init>(r3, r6, r4, r5)
            r6.f0 = r7
            r2.setAdapter(r7)
            wk0 r7 = r6.f0
            xp4 r7 = (defpackage.xp4) r7
            boolean r3 = r6.i0
            if (r3 == 0) goto L5f
            r3 = 2
            goto L60
        L5f:
            r3 = r1
        L60:
            r7.p = r3
        L62:
            r6.m()
        L65:
            android.app.SearchableInfo r7 = r6.n0
            r3 = 0
            if (r7 == 0) goto L98
            boolean r7 = r7.getVoiceSearchEnabled()
            if (r7 == 0) goto L98
            android.app.SearchableInfo r7 = r6.n0
            boolean r7 = r7.getVoiceSearchLaunchWebSearch()
            if (r7 == 0) goto L7b
            android.content.Intent r0 = r6.V
            goto L85
        L7b:
            android.app.SearchableInfo r7 = r6.n0
            boolean r7 = r7.getVoiceSearchLaunchRecognizer()
            if (r7 == 0) goto L85
            android.content.Intent r0 = r6.W
        L85:
            if (r0 == 0) goto L98
            android.content.Context r7 = r6.getContext()
            android.content.pm.PackageManager r7 = r7.getPackageManager()
            r4 = 65536(0x10000, float:9.18355E-41)
            android.content.pm.ResolveInfo r7 = r7.resolveActivity(r0, r4)
            if (r7 == 0) goto L98
            goto L99
        L98:
            r1 = r3
        L99:
            r6.l0 = r1
            if (r1 == 0) goto La2
            java.lang.String r7 = "nm"
            r2.setPrivateImeOptions(r7)
        La2:
            boolean r7 = r6.e0
            r6.p(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.SearchView.setSearchableInfo(android.app.SearchableInfo):void");
    }

    public void setSubmitButtonEnabled(boolean z) {
        this.g0 = z;
        p(this.e0);
    }

    public void setSuggestionsAdapter(wk0 wk0Var) {
        this.f0 = wk0Var;
        this.D.setAdapter(wk0Var);
    }

    /* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
    public static class SearchAutoComplete extends qh {
        public int s;
        public SearchView t;
        public boolean u;
        public final d v;

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.v = new d(this);
            this.s = getThreshold();
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration configuration = getResources().getConfiguration();
            int i = configuration.screenWidthDp;
            int i2 = configuration.screenHeightDp;
            if (i >= 960 && i2 >= 720 && configuration.orientation == 2) {
                return 256;
            }
            if (i < 600) {
                return (i < 640 || i2 < 480) ? 160 : 192;
            }
            return 192;
        }

        @Override // android.widget.AutoCompleteTextView
        public final boolean enoughToFilter() {
            return this.s <= 0 || super.enoughToFilter();
        }

        @Override // defpackage.qh, android.widget.TextView, android.view.View
        public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.u) {
                d dVar = this.v;
                removeCallbacks(dVar);
                post(dVar);
            }
            return onCreateInputConnection;
        }

        @Override // android.view.View
        public final void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final void onFocusChanged(boolean z, int i, Rect rect) {
            super.onFocusChanged(z, i, rect);
            SearchView searchView = this.t;
            searchView.p(searchView.e0);
            searchView.post(searchView.p0);
            SearchAutoComplete searchAutoComplete = searchView.D;
            if (searchAutoComplete.hasFocus()) {
                c.a(searchAutoComplete);
            }
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final boolean onKeyPreIme(int i, KeyEvent keyEvent) {
            if (i == 4) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                    if (keyDispatcherState != null) {
                        keyDispatcherState.startTracking(keyEvent, this);
                    }
                    return true;
                }
                if (keyEvent.getAction() == 1) {
                    KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                    if (keyDispatcherState2 != null) {
                        keyDispatcherState2.handleUpEvent(keyEvent);
                    }
                    if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                        this.t.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i, keyEvent);
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final void onWindowFocusChanged(boolean z) {
            super.onWindowFocusChanged(z);
            if (z && this.t.hasFocus() && getVisibility() == 0) {
                this.u = true;
                Context context = getContext();
                int i = SearchView.s0;
                if (context.getResources().getConfiguration().orientation == 2) {
                    c.b(this, 1);
                    if (enoughToFilter()) {
                        showDropDown();
                    }
                }
            }
        }

        public void setImeVisibility(boolean z) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            d dVar = this.v;
            if (!z) {
                this.u = false;
                removeCallbacks(dVar);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else {
                if (!inputMethodManager.isActive(this)) {
                    this.u = true;
                    return;
                }
                this.u = false;
                removeCallbacks(dVar);
                inputMethodManager.showSoftInput(this, 0);
            }
        }

        public void setSearchView(SearchView searchView) {
            this.t = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i) {
            super.setThreshold(i);
            this.s = i;
        }

        public SearchAutoComplete(Context context) {
            this(context, null);
        }

        @Override // android.widget.AutoCompleteTextView
        public final void replaceText(CharSequence charSequence) {
        }

        @Override // android.widget.AutoCompleteTextView
        public final void performCompletion() {
        }
    }

    public SearchView(Context context) {
        this(context, null);
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 2130903272);
    }

    public void setOnCloseListener(o94 o94Var) {
    }

    public void setOnQueryTextListener(p94 p94Var) {
    }

    public void setOnSuggestionListener(q94 q94Var) {
    }
}
