package e3;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public class g extends c3.a {
    public static final Parcelable.Creator<g> CREATOR = new l();

    /* renamed from: e  reason: collision with root package name */
    private final int f8368e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f8369f;

    public g(int i10) {
        this(i10, false);
    }

    public g(int i10, boolean z9) {
        this.f8368e = i10;
        this.f8369f = z9;
    }

    public int b() {
        return this.f8368e;
    }

    public final boolean c() {
        return this.f8369f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.i(parcel, 1, b());
        c3.c.c(parcel, 2, this.f8369f);
        c3.c.b(parcel, a10);
    }
}
