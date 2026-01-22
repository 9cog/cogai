package defpackage;

import j$.util.Optional;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: dio  reason: default package */
/* loaded from: classes.dex */
public final class dio {
    final int b;
    final int c;
    final int d;
    Optional a = Optional.empty();
    int e = 0;

    public dio(int i, int i2, int i3) {
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean a(int i) {
        if (i >= this.c) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean b() {
        return a(this.e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean c() {
        return d(this.e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean d(int i) {
        if (i <= this.b) {
            return true;
        }
        return false;
    }

    public final String toString() {
        return String.format(Locale.getDefault(), "DragToResizeContext(), originalBoxHeightPixels:%d, lowerBound:%d, upperBound:%d, actualTotalYDelta:%d, lastSpanY:%d", Integer.valueOf(this.d), Integer.valueOf(this.b), Integer.valueOf(this.c), Integer.valueOf(this.e), this.a.orElse(0));
    }
}
