package defpackage;

import android.os.Parcel;
import java.io.Closeable;
/* compiled from: PG */
/* renamed from: nmq  reason: default package */
/* loaded from: classes.dex */
final class nmq implements Closeable {
    private Parcel a;

    public nmq(Parcel parcel) {
        this.a = parcel;
    }

    public static nmq c() {
        return new nmq(Parcel.obtain());
    }

    public final Parcel a() {
        boolean z;
        if (this.a != null) {
            z = true;
        } else {
            z = false;
        }
        hgz.an(z, "get() after close()/release()");
        return this.a;
    }

    public final Parcel b() {
        Parcel a = a();
        this.a = null;
        return a;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Parcel parcel = this.a;
        if (parcel != null) {
            parcel.recycle();
            this.a = null;
        }
    }
}
