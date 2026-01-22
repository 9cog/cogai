package android.support.v4.media.session;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public class ParcelableVolumeInfo implements Parcelable {
    public static final Parcelable.Creator<ParcelableVolumeInfo> CREATOR = new a();

    /* renamed from: e  reason: collision with root package name */
    public int f190e;

    /* renamed from: f  reason: collision with root package name */
    public int f191f;

    /* renamed from: g  reason: collision with root package name */
    public int f192g;

    /* renamed from: h  reason: collision with root package name */
    public int f193h;

    /* renamed from: i  reason: collision with root package name */
    public int f194i;

    /* loaded from: classes.dex */
    class a implements Parcelable.Creator<ParcelableVolumeInfo> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public ParcelableVolumeInfo createFromParcel(Parcel parcel) {
            return new ParcelableVolumeInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public ParcelableVolumeInfo[] newArray(int i10) {
            return new ParcelableVolumeInfo[i10];
        }
    }

    public ParcelableVolumeInfo(Parcel parcel) {
        this.f190e = parcel.readInt();
        this.f192g = parcel.readInt();
        this.f193h = parcel.readInt();
        this.f194i = parcel.readInt();
        this.f191f = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f190e);
        parcel.writeInt(this.f192g);
        parcel.writeInt(this.f193h);
        parcel.writeInt(this.f194i);
        parcel.writeInt(this.f191f);
    }
}
