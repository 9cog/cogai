package r4;

import android.graphics.RectF;
import java.util.Arrays;
/* loaded from: classes.dex */
public final class b implements c {

    /* renamed from: a  reason: collision with root package name */
    private final c f15021a;

    /* renamed from: b  reason: collision with root package name */
    private final float f15022b;

    public b(float f10, c cVar) {
        while (cVar instanceof b) {
            cVar = ((b) cVar).f15021a;
            f10 += ((b) cVar).f15022b;
        }
        this.f15021a = cVar;
        this.f15022b = f10;
    }

    @Override // r4.c
    public float a(RectF rectF) {
        return Math.max(0.0f, this.f15021a.a(rectF) + this.f15022b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            return this.f15021a.equals(bVar.f15021a) && this.f15022b == bVar.f15022b;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f15021a, Float.valueOf(this.f15022b)});
    }
}
