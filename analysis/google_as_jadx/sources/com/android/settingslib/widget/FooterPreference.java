package com.android.settingslib.widget;

import android.content.Context;
import android.content.Intent;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import androidx.preference.Preference;
import com.google.android.as.R;
import java.net.URISyntaxException;
/* compiled from: PG */
/* loaded from: classes.dex */
public class FooterPreference extends Preference {
    public View.OnClickListener a;
    private CharSequence b;
    private bis c;

    public FooterPreference(Context context) {
        this(context, null);
    }

    private final void j(TextView textView) {
        URLSpan uRLSpan;
        String url;
        CharSequence charSequence = this.p;
        if (charSequence instanceof Spanned) {
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ClickableSpan.class);
            if (clickableSpanArr.length != 0) {
                SpannableString spannableString = new SpannableString(charSequence);
                for (ClickableSpan clickableSpan : clickableSpanArr) {
                    if ((clickableSpan instanceof URLSpan) && (url = (uRLSpan = (URLSpan) clickableSpan).getURL()) != null && url.startsWith("intent:")) {
                        int spanStart = spannableString.getSpanStart(uRLSpan);
                        int spanEnd = spannableString.getSpanEnd(uRLSpan);
                        spannableString.removeSpan(uRLSpan);
                        try {
                            spannableString.setSpan(new bir(this, Intent.parseUri(url, 1)), spanStart, spanEnd, 33);
                        } catch (URISyntaxException e) {
                            Log.e("FooterPreference", "Invalid URI ".concat(url), e);
                        }
                    }
                }
                textView.setText(spannableString);
                textView.setMovementMethod(LinkMovementMethod.getInstance());
            }
        }
    }

    @Override // androidx.preference.Preference
    public final void a(afc afcVar) {
        super.a(afcVar);
        TextView textView = (TextView) afcVar.a.findViewById(16908310);
        if (textView != null) {
            if (!TextUtils.isEmpty(null)) {
                textView.setContentDescription(null);
            }
            j(textView);
        }
        TextView textView2 = (TextView) afcVar.a.findViewById(R.id.settingslib_learn_more);
        if (textView2 != null) {
            if (this.a != null) {
                textView2.setVisibility(0);
                if (TextUtils.isEmpty(this.b)) {
                    this.b = textView2.getText();
                } else {
                    textView2.setText(this.b);
                }
                SpannableString spannableString = new SpannableString(this.b);
                bis bisVar = this.c;
                if (bisVar != null) {
                    spannableString.removeSpan(bisVar);
                }
                bis bisVar2 = new bis(this.a);
                this.c = bisVar2;
                spannableString.setSpan(bisVar2, 0, spannableString.length(), 0);
                textView2.setText(spannableString);
                if (!TextUtils.isEmpty(null)) {
                    textView2.setContentDescription(null);
                }
            } else {
                textView2.setVisibility(8);
            }
        }
        View findViewById = afcVar.a.findViewById(R.id.icon_frame);
        if (findViewById != null) {
            findViewById.setVisibility(0);
        }
    }

    @Override // androidx.preference.Preference
    public final CharSequence m() {
        return this.p;
    }

    @Override // androidx.preference.Preference
    public final void n(CharSequence charSequence) {
        L(charSequence);
    }

    public FooterPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.footerPreferenceStyle);
        this.x = R.layout.preference_footer;
        if (q() == null) {
            G(R.drawable.settingslib_ic_info_outline_24);
        }
        J(2147483646);
        if (TextUtils.isEmpty(this.q)) {
            I("footer_preference");
        }
        Z();
    }
}
