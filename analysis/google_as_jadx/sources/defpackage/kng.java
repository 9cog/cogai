package defpackage;

import android.graphics.RectF;
import java.util.Arrays;
/* compiled from: PG */
/* renamed from: kng  reason: default package */
/* loaded from: classes.dex */
public final class kng implements knh {
    private final float a;

    public kng(float f) {
        this.a = f;
    }

    @Override // defpackage.knh
    public final float a(RectF rectF) {
        return ta.C(this.a, 0.0f, Math.min(rectF.width() / 2.0f, rectF.height() / 2.0f));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof kng) && this.a == ((kng) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.a)});
    }
}
