package e3;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public class e extends c3.a {
    public static final Parcelable.Creator<e> CREATOR = new j();

    /* renamed from: e  reason: collision with root package name */
    private final PendingIntent f8361e;

    public e(PendingIntent pendingIntent) {
        this.f8361e = pendingIntent;
    }

    public PendingIntent b() {
        return this.f8361e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.m(parcel, 1, b(), i10, false);
        c3.c.b(parcel, a10);
    }
}
