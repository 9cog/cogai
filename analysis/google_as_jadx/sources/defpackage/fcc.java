package defpackage;

import java.util.ArrayList;
/* compiled from: PG */
/* renamed from: fcc  reason: default package */
/* loaded from: classes.dex */
public final class fcc {
    public int b;
    public final Object c = new ArrayList();
    public final Object d = new ArrayList();
    public float a = 0.0f;

    public static float a(float f) {
        float f2;
        float abs = Math.abs(f);
        float sqrt = (float) Math.sqrt(abs + abs);
        if (f < 0.0f) {
            f2 = -1.0f;
        } else {
            f2 = 1.0f;
        }
        return f2 * sqrt;
    }
}
