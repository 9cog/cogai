package androidx.core.text;

import android.annotation.NonNull;
import android.os.Build;
import android.os.LocaleList;
import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.MetricAffectingSpan;
/* loaded from: classes.dex */
public class i implements Spannable {

    /* renamed from: h  reason: collision with root package name */
    private static final Object f3513h = new Object();

    /* renamed from: e  reason: collision with root package name */
    private final Spannable f3514e;

    /* renamed from: f  reason: collision with root package name */
    private final a f3515f;

    /* renamed from: g  reason: collision with root package name */
    private final PrecomputedText f3516g;

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final TextPaint f3517a;

        /* renamed from: b  reason: collision with root package name */
        private final TextDirectionHeuristic f3518b;

        /* renamed from: c  reason: collision with root package name */
        private final int f3519c;

        /* renamed from: d  reason: collision with root package name */
        private final int f3520d;

        /* renamed from: e  reason: collision with root package name */
        final PrecomputedText.Params f3521e;

        /* renamed from: androidx.core.text.i$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0036a {

            /* renamed from: a  reason: collision with root package name */
            private final TextPaint f3522a;

            /* renamed from: b  reason: collision with root package name */
            private TextDirectionHeuristic f3523b;

            /* renamed from: c  reason: collision with root package name */
            private int f3524c;

            /* renamed from: d  reason: collision with root package name */
            private int f3525d;

            public C0036a(TextPaint textPaint) {
                this.f3522a = textPaint;
                if (Build.VERSION.SDK_INT >= 23) {
                    this.f3524c = 1;
                    this.f3525d = 1;
                } else {
                    this.f3525d = 0;
                    this.f3524c = 0;
                }
                this.f3523b = TextDirectionHeuristics.FIRSTSTRONG_LTR;
            }

            public a a() {
                return new a(this.f3522a, this.f3523b, this.f3524c, this.f3525d);
            }

            public C0036a b(int i10) {
                this.f3524c = i10;
                return this;
            }

            public C0036a c(int i10) {
                this.f3525d = i10;
                return this;
            }

            public C0036a d(TextDirectionHeuristic textDirectionHeuristic) {
                this.f3523b = textDirectionHeuristic;
                return this;
            }
        }

        public a(PrecomputedText.Params params) {
            this.f3517a = params.getTextPaint();
            this.f3518b = params.getTextDirection();
            this.f3519c = params.getBreakStrategy();
            this.f3520d = params.getHyphenationFrequency();
            this.f3521e = Build.VERSION.SDK_INT < 29 ? null : params;
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [android.text.PrecomputedText$Params$Builder] */
        a(TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, int i10, int i11) {
            this.f3521e = Build.VERSION.SDK_INT >= 29 ? new Object(textPaint) { // from class: android.text.PrecomputedText.Params.Builder
                static {
                    throw new NoClassDefFoundError();
                }

                @NonNull
                public native /* synthetic */ Params build();

                public native /* synthetic */ Builder setBreakStrategy(int i12);

                public native /* synthetic */ Builder setHyphenationFrequency(int i12);

                public native /* synthetic */ Builder setTextDirection(@NonNull TextDirectionHeuristic textDirectionHeuristic2);
            }.setBreakStrategy(i10).setHyphenationFrequency(i11).setTextDirection(textDirectionHeuristic).build() : null;
            this.f3517a = textPaint;
            this.f3518b = textDirectionHeuristic;
            this.f3519c = i10;
            this.f3520d = i11;
        }

        public boolean a(a aVar) {
            LocaleList textLocales;
            LocaleList textLocales2;
            int i10 = Build.VERSION.SDK_INT;
            if ((i10 < 23 || (this.f3519c == aVar.b() && this.f3520d == aVar.c())) && this.f3517a.getTextSize() == aVar.e().getTextSize() && this.f3517a.getTextScaleX() == aVar.e().getTextScaleX() && this.f3517a.getTextSkewX() == aVar.e().getTextSkewX() && this.f3517a.getLetterSpacing() == aVar.e().getLetterSpacing() && TextUtils.equals(this.f3517a.getFontFeatureSettings(), aVar.e().getFontFeatureSettings()) && this.f3517a.getFlags() == aVar.e().getFlags()) {
                if (i10 >= 24) {
                    textLocales = this.f3517a.getTextLocales();
                    textLocales2 = aVar.e().getTextLocales();
                    if (!textLocales.equals(textLocales2)) {
                        return false;
                    }
                } else if (!this.f3517a.getTextLocale().equals(aVar.e().getTextLocale())) {
                    return false;
                }
                return this.f3517a.getTypeface() == null ? aVar.e().getTypeface() == null : this.f3517a.getTypeface().equals(aVar.e().getTypeface());
            }
            return false;
        }

        public int b() {
            return this.f3519c;
        }

        public int c() {
            return this.f3520d;
        }

        public TextDirectionHeuristic d() {
            return this.f3518b;
        }

        public TextPaint e() {
            return this.f3517a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof a) {
                a aVar = (a) obj;
                return a(aVar) && this.f3518b == aVar.d();
            }
            return false;
        }

        public int hashCode() {
            LocaleList textLocales;
            if (Build.VERSION.SDK_INT >= 24) {
                textLocales = this.f3517a.getTextLocales();
                return w0.c.b(Float.valueOf(this.f3517a.getTextSize()), Float.valueOf(this.f3517a.getTextScaleX()), Float.valueOf(this.f3517a.getTextSkewX()), Float.valueOf(this.f3517a.getLetterSpacing()), Integer.valueOf(this.f3517a.getFlags()), textLocales, this.f3517a.getTypeface(), Boolean.valueOf(this.f3517a.isElegantTextHeight()), this.f3518b, Integer.valueOf(this.f3519c), Integer.valueOf(this.f3520d));
            }
            return w0.c.b(Float.valueOf(this.f3517a.getTextSize()), Float.valueOf(this.f3517a.getTextScaleX()), Float.valueOf(this.f3517a.getTextSkewX()), Float.valueOf(this.f3517a.getLetterSpacing()), Integer.valueOf(this.f3517a.getFlags()), this.f3517a.getTextLocale(), this.f3517a.getTypeface(), Boolean.valueOf(this.f3517a.isElegantTextHeight()), this.f3518b, Integer.valueOf(this.f3519c), Integer.valueOf(this.f3520d));
        }

        public String toString() {
            StringBuilder sb;
            Object textLocale;
            String fontVariationSettings;
            StringBuilder sb2 = new StringBuilder("{");
            sb2.append("textSize=" + this.f3517a.getTextSize());
            sb2.append(", textScaleX=" + this.f3517a.getTextScaleX());
            sb2.append(", textSkewX=" + this.f3517a.getTextSkewX());
            int i10 = Build.VERSION.SDK_INT;
            sb2.append(", letterSpacing=" + this.f3517a.getLetterSpacing());
            sb2.append(", elegantTextHeight=" + this.f3517a.isElegantTextHeight());
            if (i10 >= 24) {
                sb = new StringBuilder();
                sb.append(", textLocale=");
                textLocale = this.f3517a.getTextLocales();
            } else {
                sb = new StringBuilder();
                sb.append(", textLocale=");
                textLocale = this.f3517a.getTextLocale();
            }
            sb.append(textLocale);
            sb2.append(sb.toString());
            sb2.append(", typeface=" + this.f3517a.getTypeface());
            if (i10 >= 26) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(", variationSettings=");
                fontVariationSettings = this.f3517a.getFontVariationSettings();
                sb3.append(fontVariationSettings);
                sb2.append(sb3.toString());
            }
            sb2.append(", textDir=" + this.f3518b);
            sb2.append(", breakStrategy=" + this.f3519c);
            sb2.append(", hyphenationFrequency=" + this.f3520d);
            sb2.append("}");
            return sb2.toString();
        }
    }

    public a a() {
        return this.f3515f;
    }

    public PrecomputedText b() {
        Spannable spannable = this.f3514e;
        if (spannable instanceof PrecomputedText) {
            return (PrecomputedText) spannable;
        }
        return null;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i10) {
        return this.f3514e.charAt(i10);
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        return this.f3514e.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        return this.f3514e.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        return this.f3514e.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public <T> T[] getSpans(int i10, int i11, Class<T> cls) {
        return Build.VERSION.SDK_INT >= 29 ? (T[]) this.f3516g.getSpans(i10, i11, cls) : (T[]) this.f3514e.getSpans(i10, i11, cls);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f3514e.length();
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i10, int i11, Class cls) {
        return this.f3514e.nextSpanTransition(i10, i11, cls);
    }

    @Override // android.text.Spannable
    public void removeSpan(Object obj) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be removed from PrecomputedText.");
        }
        if (Build.VERSION.SDK_INT >= 29) {
            this.f3516g.removeSpan(obj);
        } else {
            this.f3514e.removeSpan(obj);
        }
    }

    @Override // android.text.Spannable
    public void setSpan(Object obj, int i10, int i11, int i12) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be set to PrecomputedText.");
        }
        if (Build.VERSION.SDK_INT >= 29) {
            this.f3516g.setSpan(obj, i10, i11, i12);
        } else {
            this.f3514e.setSpan(obj, i10, i11, i12);
        }
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i10, int i11) {
        return this.f3514e.subSequence(i10, i11);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.f3514e.toString();
    }
}
