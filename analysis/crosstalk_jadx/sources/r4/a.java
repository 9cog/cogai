package r4;

import android.graphics.RectF;
import java.util.Arrays;
/* loaded from: classes.dex */
public final class a implements c {

    /* renamed from: a  reason: collision with root package name */
    private final float f15020a;

    public a(float f10) {
        this.f15020a = f10;
    }

    @Override // r4.c
    public float a(RectF rectF) {
        return this.f15020a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f15020a == ((a) obj).f15020a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f15020a)});
    }
}
