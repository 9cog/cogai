package f;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.k;
@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public final class a implements Parcelable {

    /* renamed from: e  reason: collision with root package name */
    private final int f8562e;

    /* renamed from: f  reason: collision with root package name */
    private final Intent f8563f;

    /* renamed from: g  reason: collision with root package name */
    public static final b f8561g = new b(null);
    public static final Parcelable.Creator<a> CREATOR = new C0116a();

    /* renamed from: f.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0116a implements Parcelable.Creator<a> {
        C0116a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public a createFromParcel(Parcel parcel) {
            k.e(parcel, "parcel");
            return new a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public a[] newArray(int i10) {
            return new a[i10];
        }
    }

    /* loaded from: classes.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final String a(int i10) {
            return i10 != -1 ? i10 != 0 ? String.valueOf(i10) : "RESULT_CANCELED" : "RESULT_OK";
        }
    }

    public a(int i10, Intent intent) {
        this.f8562e = i10;
        this.f8563f = intent;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt() == 0 ? null : (Intent) Intent.CREATOR.createFromParcel(parcel));
        k.e(parcel, "parcel");
    }

    public final Intent a() {
        return this.f8563f;
    }

    public final int b() {
        return this.f8562e;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "ActivityResult{resultCode=" + f8561g.a(this.f8562e) + ", data=" + this.f8563f + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        k.e(dest, "dest");
        dest.writeInt(this.f8562e);
        dest.writeInt(this.f8563f == null ? 0 : 1);
        Intent intent = this.f8563f;
        if (intent != null) {
            intent.writeToParcel(dest, i10);
        }
    }
}
