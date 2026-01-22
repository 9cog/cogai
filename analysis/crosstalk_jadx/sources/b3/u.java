package b3;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class u extends c3.a {
    public static final Parcelable.Creator<u> CREATOR = new z();

    /* renamed from: e  reason: collision with root package name */
    private final int f5690e;

    /* renamed from: f  reason: collision with root package name */
    private List f5691f;

    public u(int i10, List list) {
        this.f5690e = i10;
        this.f5691f = list;
    }

    public final int b() {
        return this.f5690e;
    }

    public final List c() {
        return this.f5691f;
    }

    public final void d(p pVar) {
        if (this.f5691f == null) {
            this.f5691f = new ArrayList();
        }
        this.f5691f.add(pVar);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.i(parcel, 1, this.f5690e);
        c3.c.r(parcel, 2, this.f5691f, false);
        c3.c.b(parcel, a10);
    }
}
