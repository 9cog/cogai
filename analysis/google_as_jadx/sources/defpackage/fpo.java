package defpackage;

import android.graphics.Rect;
/* compiled from: PG */
/* renamed from: fpo  reason: default package */
/* loaded from: classes.dex */
public final class fpo extends fpv {
    private volatile transient String g;

    public fpo(String str, Rect rect, int i, int i2, int i3, int i4) {
        super(str, rect, i, i2, i3, i4);
    }

    @Override // defpackage.fpv
    public final String toString() {
        if (this.g == null) {
            synchronized (this) {
                if (this.g == null) {
                    String str = this.a;
                    String obj = this.b.toString();
                    int i = this.c;
                    int i2 = this.d;
                    int i3 = this.e;
                    int i4 = this.f;
                    this.g = "Block{text=" + str + ", rect=" + obj + ", beginChar=" + i + ", endChar=" + i2 + ", lineId=" + i3 + ", groupIndex=" + i4 + "}";
                    if (this.g == null) {
                        throw new NullPointerException("toString() cannot return null");
                    }
                }
            }
        }
        return this.g;
    }
}
