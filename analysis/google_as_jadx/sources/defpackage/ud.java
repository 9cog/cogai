package defpackage;

import android.content.res.ColorStateList;
import android.graphics.Shader;
import android.util.SparseArray;
import java.util.Collections;
import java.util.IdentityHashMap;
/* compiled from: PG */
/* renamed from: ud  reason: default package */
/* loaded from: classes.dex */
public final class ud {
    public int a;
    public final Object b;
    public final Object c;

    public ud(Shader shader, ColorStateList colorStateList, int i) {
        this.b = shader;
        this.c = colorStateList;
        this.a = i;
    }

    public static final long f(long j, long j2) {
        if (j == 0) {
            return j2;
        }
        return ((j / 4) * 3) + (j2 / 4);
    }

    public final boolean a() {
        if (this.b != null) {
            return true;
        }
        return false;
    }

    public final boolean b() {
        Object obj;
        if (this.b == null && (obj = this.c) != null && ((ColorStateList) obj).isStateful()) {
            return true;
        }
        return false;
    }

    public final boolean c(int[] iArr) {
        if (b()) {
            ColorStateList colorStateList = (ColorStateList) this.c;
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (colorForState != this.a) {
                this.a = colorForState;
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean d() {
        if (!a() && this.a == 0) {
            return false;
        }
        return true;
    }

    public final kz e(int i) {
        kz kzVar = (kz) ((SparseArray) this.c).get(i);
        if (kzVar == null) {
            kz kzVar2 = new kz();
            ((SparseArray) this.c).put(i, kzVar2);
            return kzVar2;
        }
        return kzVar;
    }

    public ud() {
        this.c = new SparseArray();
        this.a = 0;
        this.b = Collections.newSetFromMap(new IdentityHashMap());
    }
}
