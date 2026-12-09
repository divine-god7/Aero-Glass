package defpackage;

import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.SpannableString;
import java.util.stream.IntStream;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class b55 implements Spannable {
    public boolean o = false;
    public Spannable p;

    public b55(CharSequence charSequence) {
        this.p = new SpannableString(charSequence);
    }

    public final Spannable a() {
        return this.p;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.p.charAt(i);
    }

    @Override // java.lang.CharSequence
    public final IntStream chars() {
        return this.p.chars();
    }

    @Override // java.lang.CharSequence
    public final IntStream codePoints() {
        return this.p.codePoints();
    }

    @Override // android.text.Spanned
    public final int getSpanEnd(Object obj) {
        return this.p.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanFlags(Object obj) {
        return this.p.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanStart(Object obj) {
        return this.p.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public final Object[] getSpans(int i, int i2, Class cls) {
        return this.p.getSpans(i, i2, cls);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.p.length();
    }

    @Override // android.text.Spanned
    public final int nextSpanTransition(int i, int i2, Class cls) {
        return this.p.nextSpanTransition(i, i2, cls);
    }

    @Override // android.text.Spannable
    public final void removeSpan(Object obj) {
        Spannable spannable = this.p;
        if (!this.o && (spannable instanceof PrecomputedText)) {
            SpannableString spannableString = new SpannableString(spannable);
            this.p = spannableString;
            spannable = spannableString;
        }
        this.o = true;
        spannable.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public final void setSpan(Object obj, int i, int i2, int i3) {
        Spannable spannable = this.p;
        if (!this.o && (spannable instanceof PrecomputedText)) {
            SpannableString spannableString = new SpannableString(spannable);
            this.p = spannableString;
            spannable = spannableString;
        }
        this.o = true;
        spannable.setSpan(obj, i, i2, i3);
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i, int i2) {
        return this.p.subSequence(i, i2);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.p.toString();
    }

    public b55(Spannable spannable) {
        this.p = spannable;
    }
}
