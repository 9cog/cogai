package d;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;
import d.a;
@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* renamed from: e  reason: collision with root package name */
    final boolean f8284e = false;

    /* renamed from: f  reason: collision with root package name */
    final Handler f8285f = null;

    /* renamed from: g  reason: collision with root package name */
    d.a f8286g;

    /* loaded from: classes.dex */
    class a implements Parcelable.Creator<b> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public b createFromParcel(Parcel parcel) {
            return new b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public b[] newArray(int i10) {
            return new b[i10];
        }
    }

    /* renamed from: d.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class BinderC0105b extends a.AbstractBinderC0103a {
        BinderC0105b() {
        }

        @Override // d.a
        public void E1(int i10, Bundle bundle) {
            b bVar = b.this;
            Handler handler = bVar.f8285f;
            if (handler != null) {
                handler.post(new c(i10, bundle));
            } else {
                bVar.a(i10, bundle);
            }
        }
    }

    /* loaded from: classes.dex */
    class c implements Runnable {

        /* renamed from: e  reason: collision with root package name */
        final int f8288e;

        /* renamed from: f  reason: collision with root package name */
        final Bundle f8289f;

        c(int i10, Bundle bundle) {
            this.f8288e = i10;
            this.f8289f = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.a(this.f8288e, this.f8289f);
        }
    }

    b(Parcel parcel) {
        this.f8286g = a.AbstractBinderC0103a.g(parcel.readStrongBinder());
    }

    protected void a(int i10, Bundle bundle) {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        synchronized (this) {
            if (this.f8286g == null) {
                this.f8286g = new BinderC0105b();
            }
            parcel.writeStrongBinder(this.f8286g.asBinder());
        }
    }
}
