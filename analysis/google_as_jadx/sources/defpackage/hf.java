package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageButton;
import com.google.android.as.R;
/* compiled from: PG */
/* renamed from: hf  reason: default package */
/* loaded from: classes.dex */
public class hf extends ImageButton {
    private final gy a;
    private boolean b;
    private final out c;

    public hf(Context context) {
        this(context, null);
    }

    @Override // android.widget.ImageView, android.view.View
    protected final void drawableStateChanged() {
        super.drawableStateChanged();
        gy gyVar = this.a;
        if (gyVar != null) {
            gyVar.a();
        }
        out outVar = this.c;
        if (outVar != null) {
            outVar.j();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        if (this.c.n() && super.hasOverlappingRendering()) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public final void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        gy gyVar = this.a;
        if (gyVar != null) {
            gyVar.e();
        }
    }

    @Override // android.view.View
    public final void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        gy gyVar = this.a;
        if (gyVar != null) {
            gyVar.c(i);
        }
    }

    @Override // android.widget.ImageView
    public final void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        out outVar = this.c;
        if (outVar != null) {
            outVar.j();
        }
    }

    @Override // android.widget.ImageView
    public final void setImageDrawable(Drawable drawable) {
        out outVar = this.c;
        if (outVar != null && drawable != null && !this.b) {
            outVar.l(drawable);
        }
        super.setImageDrawable(drawable);
        out outVar2 = this.c;
        if (outVar2 != null) {
            outVar2.j();
            if (!this.b) {
                this.c.i();
            }
        }
    }

    @Override // android.widget.ImageView
    public final void setImageLevel(int i) {
        super.setImageLevel(i);
        this.b = true;
    }

    @Override // android.widget.ImageView
    public final void setImageResource(int i) {
        this.c.m(i);
    }

    @Override // android.widget.ImageView
    public final void setImageURI(Uri uri) {
        super.setImageURI(uri);
        out outVar = this.c;
        if (outVar != null) {
            outVar.j();
        }
    }

    public hf(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.imageButtonStyle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hf(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ma.a(context);
        this.b = false;
        ly.d(this, getContext());
        gy gyVar = new gy(this);
        this.a = gyVar;
        gyVar.b(attributeSet, i);
        out outVar = new out(this);
        this.c = outVar;
        outVar.k(attributeSet, i);
    }
}
