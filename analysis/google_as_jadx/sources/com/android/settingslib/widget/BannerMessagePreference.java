package com.android.settingslib.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.preference.Preference;
import com.google.android.as.R;
/* compiled from: PG */
/* loaded from: classes.dex */
public class BannerMessagePreference extends Preference {
    private biq a;
    private String b;
    private final kob c;
    private final kob d;
    private final ndp e;

    public BannerMessagePreference(Context context) {
        super(context);
        this.c = new kob();
        this.d = new kob();
        this.e = new ndp();
        this.a = biq.HIGH;
        o(context, null);
    }

    private final void o(Context context, AttributeSet attributeSet) {
        biq[] values;
        Z();
        this.x = R.layout.settingslib_banner_message;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, bim.a);
            int i = obtainStyledAttributes.getInt(0, 0);
            for (biq biqVar : biq.values()) {
                if (biqVar.e == i) {
                    this.a = biqVar;
                    this.b = obtainStyledAttributes.getString(1);
                    obtainStyledAttributes.recycle();
                    return;
                }
            }
            throw new IllegalArgumentException();
        }
    }

    @Override // androidx.preference.Preference
    public final void a(afc afcVar) {
        int i;
        super.a(afcVar);
        TextView textView = (TextView) afcVar.C(R.id.banner_title);
        CharSequence charSequence = this.p;
        textView.setText(charSequence);
        int i2 = 8;
        if (charSequence == null) {
            i = 8;
        } else {
            i = 0;
        }
        textView.setVisibility(i);
        ((TextView) afcVar.C(R.id.banner_summary)).setText(m());
        this.c.c = (Button) afcVar.C(R.id.banner_positive_btn);
        this.d.c = (Button) afcVar.C(R.id.banner_negative_btn);
        Context context = this.i;
        Resources.Theme theme = context.getTheme();
        int color = context.getResources().getColor(this.a.g, theme);
        ImageView imageView = (ImageView) afcVar.C(R.id.banner_icon);
        if (imageView != null) {
            Drawable q = q();
            if (q == null) {
                q = this.i.getDrawable(R.drawable.ic_warning);
            }
            imageView.setImageDrawable(q);
            if (this.a != biq.NONE) {
                imageView.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
            }
        }
        int color2 = context.getResources().getColor(this.a.f, theme);
        afcVar.u = false;
        afcVar.v = false;
        afcVar.a.getBackground().setTint(color2);
        this.c.a = color;
        this.d.a = color;
        this.e.a = (ImageButton) afcVar.C(R.id.banner_dismiss_btn);
        ndp ndpVar = this.e;
        ((ImageButton) ndpVar.a).setOnClickListener(null);
        ((ImageButton) ndpVar.a).setVisibility(8);
        TextView textView2 = (TextView) afcVar.C(R.id.banner_subtitle);
        textView2.setText(this.b);
        if (this.b != null) {
            i2 = 0;
        }
        textView2.setVisibility(i2);
        this.c.b();
        this.d.b();
    }

    public final void j(View.OnClickListener onClickListener) {
        kob kobVar = this.c;
        if (onClickListener != kobVar.d) {
            kobVar.d = onClickListener;
            e();
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.CharSequence, java.lang.Object] */
    public final void l(int i) {
        String string = this.i.getString(i);
        if (!TextUtils.equals(string, this.c.b)) {
            this.c.b = string;
            e();
        }
    }

    public BannerMessagePreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = new kob();
        this.d = new kob();
        this.e = new ndp();
        this.a = biq.HIGH;
        o(context, attributeSet);
    }

    public BannerMessagePreference(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.c = new kob();
        this.d = new kob();
        this.e = new ndp();
        this.a = biq.HIGH;
        o(context, attributeSet);
    }

    public BannerMessagePreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.c = new kob();
        this.d = new kob();
        this.e = new ndp();
        this.a = biq.HIGH;
        o(context, attributeSet);
    }
}
