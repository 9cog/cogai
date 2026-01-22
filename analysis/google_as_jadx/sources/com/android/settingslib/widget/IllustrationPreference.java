package com.android.settingslib.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Animatable2;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.preference.Preference;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.as.R;
import java.io.IOException;
import java.io.InputStream;
/* compiled from: PG */
/* loaded from: classes.dex */
public class IllustrationPreference extends Preference {
    public int a;
    private final int b;
    private boolean c;
    private boolean d;
    private CharSequence e;
    private final Animatable2.AnimationCallback f;
    private final akr g;

    public IllustrationPreference(Context context) {
        super(context);
        this.b = -1;
        this.c = true;
        this.f = new biu();
        this.g = new biv();
        l(context, null);
    }

    private final void l(Context context, AttributeSet attributeSet) {
        this.x = R.layout.illustration_preference;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, bag.a, 0, 0);
            this.a = obtainStyledAttributes.getResourceId(12, 0);
            this.c = obtainStyledAttributes.getBoolean(1, true);
            TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, bjg.a, 0, 0);
            this.d = obtainStyledAttributes2.getBoolean(0, false);
            obtainStyledAttributes2.recycle();
        }
    }

    @Override // androidx.preference.Preference
    public final void a(afc afcVar) {
        InputStream openRawResource;
        super.a(afcVar);
        FrameLayout frameLayout = (FrameLayout) afcVar.C(R.id.illustration_frame);
        ImageView imageView = (ImageView) afcVar.C(R.id.background_view);
        FrameLayout frameLayout2 = (FrameLayout) afcVar.C(R.id.middleground_layout);
        LottieAnimationView lottieAnimationView = (LottieAnimationView) afcVar.C(R.id.lottie_view);
        if (lottieAnimationView != null && !TextUtils.isEmpty(this.e)) {
            lottieAnimationView.setContentDescription(this.e);
            lottieAnimationView.setImportantForAccessibility(1);
            ((View) frameLayout.getParent()).setImportantForAccessibility(1);
        }
        int i = this.i.getResources().getDisplayMetrics().widthPixels;
        int i2 = this.i.getResources().getDisplayMetrics().heightPixels;
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        if (i >= i2) {
            i = i2;
        }
        layoutParams.width = i;
        frameLayout.setLayoutParams(layoutParams);
        lottieAnimationView.e = this.c;
        if (this.a > 0) {
            try {
                openRawResource = lottieAnimationView.getResources().openRawResource(this.a);
            } catch (IOException e) {
                Log.w("IllustrationPreference", "Unable to open Lottie raw resource", e);
            }
            if (openRawResource.read() == -1) {
                lottieAnimationView.setVisibility(8);
                frameLayout.setVisibility(8);
                if (openRawResource != null) {
                    openRawResource.close();
                }
            } else {
                if (openRawResource != null) {
                    openRawResource.close();
                }
                lottieAnimationView.setVisibility(0);
                frameLayout.setVisibility(0);
                Drawable drawable = lottieAnimationView.getDrawable();
                if (drawable instanceof Animatable) {
                    if (drawable instanceof Animatable2) {
                        ((Animatable2) drawable).clearAnimationCallbacks();
                    } else if (drawable instanceof aks) {
                        ((aks) drawable).a();
                    }
                    ((Animatable) drawable).stop();
                }
                lottieAnimationView.f.add(azi.PLAY_OPTION);
                azw azwVar = lottieAnimationView.d;
                azwVar.e.clear();
                azwVar.b.cancel();
                if (!azwVar.isVisible()) {
                    azwVar.n = 1;
                }
                lottieAnimationView.setImageResource(this.a);
                Drawable drawable2 = lottieAnimationView.getDrawable();
                if (drawable2 != null) {
                    if (drawable2 instanceof Animatable) {
                        if (drawable2 instanceof Animatable2) {
                            ((Animatable2) drawable2).registerAnimationCallback(this.f);
                        } else if (drawable2 instanceof aks) {
                            ((aks) drawable2).b(this.g);
                        } else if (drawable2 instanceof AnimationDrawable) {
                            ((AnimationDrawable) drawable2).setOneShot(false);
                        }
                        ((Animatable) drawable2).start();
                    }
                } else {
                    final int i3 = this.a;
                    lottieAnimationView.b = new azx() { // from class: bit
                        @Override // defpackage.azx
                        public final void a(Object obj) {
                            Log.w("IllustrationPreference", "Invalid illustration resource id: " + i3, (Throwable) obj);
                        }
                    };
                    lottieAnimationView.b(i3);
                    lottieAnimationView.f(-1);
                    lottieAnimationView.a();
                }
            }
        }
        if (this.b != -1) {
            Resources resources = imageView.getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.settingslib_illustration_width);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.settingslib_illustration_height);
            int min = Math.min(this.b, dimensionPixelSize2);
            imageView.setMaxHeight(min);
            lottieAnimationView.setMaxHeight(min);
            lottieAnimationView.setMaxWidth((int) (min * (dimensionPixelSize / dimensionPixelSize2)));
        }
        frameLayout2.removeAllViews();
        frameLayout2.setVisibility(8);
        if (this.d) {
            bix.a(this.i, lottieAnimationView);
        }
    }

    public final void j(int i) {
        CharSequence text = this.i.getText(i);
        if (!TextUtils.equals(this.e, text)) {
            this.e = text;
            e();
        }
    }

    public IllustrationPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = -1;
        this.c = true;
        this.f = new biu();
        this.g = new biv();
        l(context, attributeSet);
    }

    public IllustrationPreference(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b = -1;
        this.c = true;
        this.f = new biu();
        this.g = new biv();
        l(context, attributeSet);
    }

    public IllustrationPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.b = -1;
        this.c = true;
        this.f = new biu();
        this.g = new biv();
        l(context, attributeSet);
    }
}
