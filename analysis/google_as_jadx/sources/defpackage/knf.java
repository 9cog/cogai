package defpackage;

import android.graphics.RectF;
import java.util.Arrays;
/* compiled from: PG */
/* renamed from: knf  reason: default package */
/* loaded from: classes.dex */
public final class knf implements knh {
    private final knh a;
    private final float b;

    public knf(float f, knh knhVar) {
        while (knhVar instanceof knf) {
            knhVar = ((knf) knhVar).a;
            f += ((knf) knhVar).b;
        }
        this.a = knhVar;
        this.b = f;
    }

    @Override // defpackage.knh
    public final float a(RectF rectF) {
        return Math.max(0.0f, this.a.a(rectF) + this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof knf)) {
            return false;
        }
        knf knfVar = (knf) obj;
        if (this.a.equals(knfVar.a) && this.b == knfVar.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.b)});
    }
}
