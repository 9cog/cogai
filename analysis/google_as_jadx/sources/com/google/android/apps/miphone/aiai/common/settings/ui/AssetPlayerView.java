package com.google.android.apps.miphone.aiai.common.settings.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.media.MediaPlayer;
import android.util.AttributeSet;
import android.view.InflateException;
import android.view.TextureView;
import android.view.View;
import com.google.android.apps.miphone.aiai.common.settings.ui.AssetPlayerView;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class AssetPlayerView extends TextureView implements aaq {
    public static final lph a = fkx.a;
    public final String b;
    public MediaPlayer c;
    private final float d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AssetPlayerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        abc abcVar;
        aaz J;
        ogo.e(context, "context");
        ogo.e(attributeSet, "attrs");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, emz.a);
        ogo.d(obtainStyledAttributes, "obtainStyledAttributes(...)");
        String string = obtainStyledAttributes.getString(0);
        if (string != null) {
            this.b = string;
            this.d = obtainStyledAttributes.getFloat(1, -1.0f);
            obtainStyledAttributes.recycle();
            if (context instanceof abc) {
                abcVar = (abc) context;
            } else {
                abcVar = null;
            }
            if (abcVar != null && (J = abcVar.J()) != null) {
                J.a(this);
            }
            setOnClickListener(new View.OnClickListener() { // from class: emf
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MediaPlayer mediaPlayer = AssetPlayerView.this.c;
                    if (mediaPlayer != null) {
                        if (mediaPlayer.isPlaying()) {
                            mediaPlayer.pause();
                        } else {
                            mediaPlayer.start();
                        }
                    }
                }
            });
            return;
        }
        throw new InflateException("No assetFile specified");
    }

    @Override // defpackage.aaq
    public final void c() {
        setSurfaceTextureListener(null);
        MediaPlayer mediaPlayer = this.c;
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
    }

    @Override // android.view.View
    protected final void onFinishInflate() {
        super.onFinishInflate();
        setSurfaceTextureListener(new emg(this));
    }

    @Override // android.view.View
    protected final void onMeasure(int i, int i2) {
        int size;
        int size2;
        if (this.d != -1.0f) {
            if (View.MeasureSpec.getMode(i2) == 1073741824) {
                size = ogl.q(View.MeasureSpec.getSize(i2) * this.d);
            } else {
                size = View.MeasureSpec.getSize(i);
            }
            if (View.MeasureSpec.getMode(i) == 1073741824) {
                size2 = ogl.q(View.MeasureSpec.getSize(i) * this.d);
            } else {
                size2 = View.MeasureSpec.getSize(i2);
            }
            setMeasuredDimension(Math.max(getSuggestedMinimumWidth(), size), Math.max(getSuggestedMinimumHeight(), size2));
            return;
        }
        super.onMeasure(i, i2);
    }

    @Override // defpackage.aaq
    public final /* synthetic */ void b() {
    }

    @Override // defpackage.aaq
    public final /* synthetic */ void d() {
    }

    @Override // defpackage.aaq
    public final /* synthetic */ void e() {
    }

    @Override // defpackage.aaq
    public final /* synthetic */ void f() {
    }

    @Override // defpackage.aaq
    public final /* synthetic */ void a(abc abcVar) {
    }
}
