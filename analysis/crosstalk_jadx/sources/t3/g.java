package t3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.location.LocationRequest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* loaded from: classes.dex */
public final class g extends c3.a {
    public static final Parcelable.Creator<g> CREATOR = new n();

    /* renamed from: e  reason: collision with root package name */
    private final List f15494e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f15495f;

    /* renamed from: g  reason: collision with root package name */
    private final boolean f15496g;

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final ArrayList f15497a = new ArrayList();

        /* renamed from: b  reason: collision with root package name */
        private boolean f15498b = false;

        /* renamed from: c  reason: collision with root package name */
        private boolean f15499c = false;

        public a a(LocationRequest locationRequest) {
            if (locationRequest != null) {
                this.f15497a.add(locationRequest);
            }
            return this;
        }

        public g b() {
            return new g(this.f15497a, this.f15498b, this.f15499c);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(List list, boolean z9, boolean z10) {
        this.f15494e = list;
        this.f15495f = z9;
        this.f15496g = z10;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        List list = this.f15494e;
        int a10 = c3.c.a(parcel);
        c3.c.r(parcel, 1, Collections.unmodifiableList(list), false);
        c3.c.c(parcel, 2, this.f15495f);
        c3.c.c(parcel, 3, this.f15496g);
        c3.c.b(parcel, a10);
    }
}
