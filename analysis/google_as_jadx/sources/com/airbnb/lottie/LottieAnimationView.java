package com.airbnb.lottie;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.as.R;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.nio.channels.ClosedChannelException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Callable;
import javax.net.ssl.SSLException;
/* compiled from: PG */
/* loaded from: classes.dex */
public class LottieAnimationView extends hg {
    public static final azx a = new azx() { // from class: azc
        @Override // defpackage.azx
        public final void a(Object obj) {
            Throwable th = (Throwable) obj;
            azx azxVar = LottieAnimationView.a;
            ThreadLocal threadLocal = bfx.a;
            if (!(th instanceof SocketException) && !(th instanceof ClosedChannelException) && !(th instanceof InterruptedIOException) && !(th instanceof ProtocolException) && !(th instanceof SSLException) && !(th instanceof UnknownHostException) && !(th instanceof UnknownServiceException)) {
                throw new IllegalStateException("Unable to parse composition", th);
            }
            bfq.b("Unable to load composition.", th);
        }
    };
    public azx b;
    public int c;
    public final azw d;
    public boolean e;
    public final Set f;
    private final azx g;
    private final azx h;
    private String i;
    private int j;
    private boolean k;
    private boolean l;
    private final Set m;
    private bae n;

    public LottieAnimationView(Context context) {
        super(context);
        this.g = new azx() { // from class: aza
            @Override // defpackage.azx
            public final void a(Object obj) {
                LottieAnimationView.this.d((azj) obj);
            }
        };
        this.h = new aze(this);
        this.c = 0;
        this.d = new azw();
        this.k = false;
        this.l = false;
        this.e = true;
        this.f = new HashSet();
        this.m = new HashSet();
        i(null, R.attr.lottieAnimationViewStyle);
    }

    private final void h() {
        bae baeVar = this.n;
        if (baeVar != null) {
            baeVar.g(this.g);
            this.n.f(this.h);
        }
    }

    private final void i(AttributeSet attributeSet, int i) {
        String string;
        bae g;
        boolean z = false;
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, bag.a, i, 0);
        this.e = obtainStyledAttributes.getBoolean(1, true);
        boolean hasValue = obtainStyledAttributes.hasValue(12);
        boolean hasValue2 = obtainStyledAttributes.hasValue(7);
        boolean hasValue3 = obtainStyledAttributes.hasValue(17);
        if (hasValue && hasValue2) {
            throw new IllegalArgumentException("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once.");
        }
        if (hasValue) {
            int resourceId = obtainStyledAttributes.getResourceId(12, 0);
            if (resourceId != 0) {
                b(resourceId);
            }
        } else if (hasValue2) {
            String string2 = obtainStyledAttributes.getString(7);
            if (string2 != null) {
                c(string2);
            }
        } else if (hasValue3 && (string = obtainStyledAttributes.getString(17)) != null) {
            if (this.e) {
                g = azp.g(getContext(), string, "url_".concat(string));
            } else {
                g = azp.g(getContext(), string, null);
            }
            j(g);
        }
        this.c = obtainStyledAttributes.getResourceId(6, 0);
        if (obtainStyledAttributes.getBoolean(0, false)) {
            this.l = true;
        }
        if (obtainStyledAttributes.getBoolean(10, false)) {
            this.d.o(-1);
        }
        if (obtainStyledAttributes.hasValue(15)) {
            g(obtainStyledAttributes.getInt(15, 1));
        }
        if (obtainStyledAttributes.hasValue(14)) {
            f(obtainStyledAttributes.getInt(14, -1));
        }
        if (obtainStyledAttributes.hasValue(16)) {
            this.d.b.c = obtainStyledAttributes.getFloat(16, 1.0f);
        }
        if (obtainStyledAttributes.hasValue(2)) {
            boolean z2 = obtainStyledAttributes.getBoolean(2, true);
            azw azwVar = this.d;
            if (z2 != azwVar.j) {
                azwVar.j = z2;
                bdm bdmVar = azwVar.k;
                if (bdmVar != null) {
                    bdmVar.j = z2;
                }
                azwVar.invalidateSelf();
            }
        }
        if (obtainStyledAttributes.hasValue(4)) {
            String string3 = obtainStyledAttributes.getString(4);
            azw azwVar2 = this.d;
            azwVar2.h = string3;
            jbg q = azwVar2.q();
            if (q != null) {
                q.d = string3;
            }
        }
        e(obtainStyledAttributes.getString(9));
        k(obtainStyledAttributes.getFloat(11, 0.0f), obtainStyledAttributes.hasValue(11));
        boolean z3 = obtainStyledAttributes.getBoolean(5, false);
        azw azwVar3 = this.d;
        if (azwVar3.i != z3) {
            azwVar3.i = z3;
            if (azwVar3.a != null) {
                azwVar3.g();
            }
        }
        if (obtainStyledAttributes.hasValue(3)) {
            this.d.f(new bce("**"), baa.K, new bga(new bah(tx.c(getContext(), obtainStyledAttributes.getResourceId(3, -1)).getDefaultColor())));
        }
        if (obtainStyledAttributes.hasValue(13)) {
            int i2 = obtainStyledAttributes.getInt(13, 0);
            a.y();
            if (i2 >= 3) {
                i2 = 0;
            }
            int i3 = a.y()[i2];
            azw azwVar4 = this.d;
            azwVar4.o = i3;
            azwVar4.i();
        }
        this.d.d = obtainStyledAttributes.getBoolean(8, false);
        if (obtainStyledAttributes.hasValue(18)) {
            this.d.b.l = obtainStyledAttributes.getBoolean(18, false);
        }
        obtainStyledAttributes.recycle();
        azw azwVar5 = this.d;
        Context context = getContext();
        ThreadLocal threadLocal = bfx.a;
        if (Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f) != 0.0f) {
            z = true;
        }
        Boolean.valueOf(z).getClass();
        azwVar5.c = z;
    }

    private final void j(bae baeVar) {
        this.f.add(azi.SET_ANIMATION);
        this.d.h();
        h();
        baeVar.e(this.g);
        baeVar.d(this.h);
        this.n = baeVar;
    }

    private final void k(float f, boolean z) {
        if (z) {
            this.f.add(azi.SET_PROGRESS);
        }
        this.d.n(f);
    }

    public final void a() {
        this.f.add(azi.PLAY_OPTION);
        this.d.k();
    }

    public final void b(final int i) {
        bae f;
        this.j = i;
        this.i = null;
        if (isInEditMode()) {
            f = new bae(new Callable() { // from class: azd
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    int i2 = i;
                    LottieAnimationView lottieAnimationView = LottieAnimationView.this;
                    if (lottieAnimationView.e) {
                        Context context = lottieAnimationView.getContext();
                        return azp.c(context, i2, azp.h(context, i2));
                    }
                    return azp.c(lottieAnimationView.getContext(), i2, null);
                }
            }, true);
        } else if (this.e) {
            Context context = getContext();
            f = azp.f(context, i, azp.h(context, i));
        } else {
            f = azp.f(getContext(), i, null);
        }
        j(f);
    }

    public final void c(final String str) {
        bae e;
        this.i = str;
        this.j = 0;
        if (isInEditMode()) {
            e = new bae(new Callable() { // from class: azb
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    String str2 = str;
                    LottieAnimationView lottieAnimationView = LottieAnimationView.this;
                    if (lottieAnimationView.e) {
                        return azp.a(lottieAnimationView.getContext(), str2, "asset_".concat(String.valueOf(str2)));
                    }
                    return azp.a(lottieAnimationView.getContext(), str2, null);
                }
            }, true);
        } else if (this.e) {
            e = azp.e(getContext(), str, "asset_".concat(String.valueOf(str)));
        } else {
            e = azp.e(getContext(), str, null);
        }
        j(e);
    }

    public final void d(azj azjVar) {
        this.d.setCallback(this);
        boolean z = true;
        this.k = true;
        azw azwVar = this.d;
        if (azwVar.a == azjVar) {
            z = false;
        } else {
            azwVar.m = true;
            azwVar.h();
            azwVar.a = azjVar;
            azwVar.g();
            bfr bfrVar = azwVar.b;
            azj azjVar2 = bfrVar.j;
            bfrVar.j = azjVar;
            if (azjVar2 == null) {
                bfrVar.l(Math.max(bfrVar.h, azjVar.h), Math.min(bfrVar.i, azjVar.i));
            } else {
                bfrVar.l((int) azjVar.h, (int) azjVar.i);
            }
            float f = bfrVar.f;
            bfrVar.f = 0.0f;
            bfrVar.e = 0.0f;
            bfrVar.k((int) f);
            bfrVar.b();
            azwVar.n(azwVar.b.getAnimatedFraction());
            Iterator it = new ArrayList(azwVar.e).iterator();
            while (it.hasNext()) {
                azv azvVar = (azv) it.next();
                if (azvVar != null) {
                    azvVar.a();
                }
                it.remove();
            }
            azwVar.e.clear();
            wo woVar = azjVar.l;
            azwVar.i();
            Drawable.Callback callback = azwVar.getCallback();
            if (callback instanceof ImageView) {
                ImageView imageView = (ImageView) callback;
                imageView.setImageDrawable(null);
                imageView.setImageDrawable(azwVar);
            }
        }
        this.k = false;
        Drawable drawable = getDrawable();
        azw azwVar2 = this.d;
        if (drawable == azwVar2) {
            if (!z) {
                return;
            }
        } else if (!z) {
            boolean p = azwVar2.p();
            setImageDrawable(null);
            setImageDrawable(this.d);
            if (p) {
                this.d.l();
            }
        }
        onVisibilityChanged(this, getVisibility());
        requestLayout();
        for (azz azzVar : this.m) {
            azzVar.a();
        }
    }

    public final void e(String str) {
        this.d.g = str;
    }

    public final void f(int i) {
        this.f.add(azi.SET_REPEAT_COUNT);
        this.d.o(i);
    }

    public final void g(int i) {
        this.f.add(azi.SET_REPEAT_MODE);
        this.d.b.setRepeatMode(i);
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        Drawable drawable = getDrawable();
        if ((drawable instanceof azw) && ((azw) drawable).l) {
            this.d.invalidateSelf();
        }
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable drawable2 = getDrawable();
        azw azwVar = this.d;
        if (drawable2 == azwVar) {
            super.invalidateDrawable(azwVar);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!isInEditMode() && this.l) {
            this.d.k();
        }
    }

    @Override // android.view.View
    protected final void onRestoreInstanceState(Parcelable parcelable) {
        int i;
        if (!(parcelable instanceof azh)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        azh azhVar = (azh) parcelable;
        super.onRestoreInstanceState(azhVar.getSuperState());
        this.i = azhVar.a;
        if (!this.f.contains(azi.SET_ANIMATION) && !TextUtils.isEmpty(this.i)) {
            c(this.i);
        }
        this.j = azhVar.b;
        if (!this.f.contains(azi.SET_ANIMATION) && (i = this.j) != 0) {
            b(i);
        }
        if (!this.f.contains(azi.SET_PROGRESS)) {
            k(azhVar.c, false);
        }
        if (!this.f.contains(azi.PLAY_OPTION) && azhVar.d) {
            a();
        }
        if (!this.f.contains(azi.SET_IMAGE_ASSETS)) {
            e(azhVar.e);
        }
        if (!this.f.contains(azi.SET_REPEAT_MODE)) {
            g(azhVar.f);
        }
        if (!this.f.contains(azi.SET_REPEAT_COUNT)) {
            f(azhVar.g);
        }
    }

    @Override // android.view.View
    protected final Parcelable onSaveInstanceState() {
        boolean z;
        azh azhVar = new azh(super.onSaveInstanceState());
        azhVar.a = this.i;
        azhVar.b = this.j;
        azhVar.c = this.d.c();
        azw azwVar = this.d;
        if (azwVar.isVisible()) {
            z = azwVar.b.k;
        } else {
            int i = azwVar.n;
            if (i != 2 && i != 3) {
                z = false;
            } else {
                z = true;
            }
        }
        azhVar.d = z;
        azw azwVar2 = this.d;
        azhVar.e = azwVar2.g;
        azhVar.f = azwVar2.b.getRepeatMode();
        azhVar.g = this.d.e();
        return azhVar;
    }

    @Override // defpackage.hg, android.widget.ImageView
    public final void setImageBitmap(Bitmap bitmap) {
        h();
        super.setImageBitmap(bitmap);
    }

    @Override // defpackage.hg, android.widget.ImageView
    public final void setImageDrawable(Drawable drawable) {
        h();
        super.setImageDrawable(drawable);
    }

    @Override // defpackage.hg, android.widget.ImageView
    public final void setImageResource(int i) {
        h();
        super.setImageResource(i);
    }

    @Override // android.view.View
    public final void unscheduleDrawable(Drawable drawable) {
        azw azwVar;
        if (!this.k && drawable == (azwVar = this.d) && azwVar.p()) {
            this.l = false;
            this.d.j();
        } else if (!this.k && (drawable instanceof azw)) {
            azw azwVar2 = (azw) drawable;
            if (azwVar2.p()) {
                azwVar2.j();
            }
        }
        super.unscheduleDrawable(drawable);
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.g = new azx() { // from class: aza
            @Override // defpackage.azx
            public final void a(Object obj) {
                LottieAnimationView.this.d((azj) obj);
            }
        };
        this.h = new aze(this);
        this.c = 0;
        this.d = new azw();
        this.k = false;
        this.l = false;
        this.e = true;
        this.f = new HashSet();
        this.m = new HashSet();
        i(attributeSet, R.attr.lottieAnimationViewStyle);
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.g = new azx() { // from class: aza
            @Override // defpackage.azx
            public final void a(Object obj) {
                LottieAnimationView.this.d((azj) obj);
            }
        };
        this.h = new aze(this);
        this.c = 0;
        this.d = new azw();
        this.k = false;
        this.l = false;
        this.e = true;
        this.f = new HashSet();
        this.m = new HashSet();
        i(attributeSet, i);
    }
}
