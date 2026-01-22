package androidx.camera.core.impl.utils;

import android.util.Size;
import java.util.Comparator;
/* loaded from: classes.dex */
public final class d implements Comparator<Size> {

    /* renamed from: a  reason: collision with root package name */
    private boolean f2424a;

    public d() {
        this(false);
    }

    public d(boolean z9) {
        this.f2424a = z9;
    }

    @Override // java.util.Comparator
    /* renamed from: a */
    public int compare(Size size, Size size2) {
        int signum = Long.signum((size.getWidth() * size.getHeight()) - (size2.getWidth() * size2.getHeight()));
        return this.f2424a ? signum * (-1) : signum;
    }
}
