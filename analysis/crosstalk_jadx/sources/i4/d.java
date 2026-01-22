package i4;

import android.graphics.drawable.Drawable;
/* loaded from: classes.dex */
public class d extends j.c {

    /* renamed from: f  reason: collision with root package name */
    private final int f9688f;

    /* renamed from: g  reason: collision with root package name */
    private final int f9689g;

    public d(Drawable drawable, int i10, int i11) {
        super(drawable);
        this.f9688f = i10;
        this.f9689g = i11;
    }

    @Override // j.c, android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f9689g;
    }

    @Override // j.c, android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f9688f;
    }
}
