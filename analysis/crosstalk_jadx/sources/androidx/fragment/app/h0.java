package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.f0;
import java.util.ArrayList;
/* JADX INFO: Access modifiers changed from: package-private */
@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public final class h0 implements Parcelable {
    public static final Parcelable.Creator<h0> CREATOR = new a();

    /* renamed from: e  reason: collision with root package name */
    ArrayList<String> f4342e;

    /* renamed from: f  reason: collision with root package name */
    ArrayList<String> f4343f;

    /* renamed from: g  reason: collision with root package name */
    b[] f4344g;

    /* renamed from: h  reason: collision with root package name */
    int f4345h;

    /* renamed from: i  reason: collision with root package name */
    String f4346i;

    /* renamed from: j  reason: collision with root package name */
    ArrayList<String> f4347j;

    /* renamed from: k  reason: collision with root package name */
    ArrayList<c> f4348k;

    /* renamed from: l  reason: collision with root package name */
    ArrayList<f0.k> f4349l;

    /* loaded from: classes.dex */
    class a implements Parcelable.Creator<h0> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public h0 createFromParcel(Parcel parcel) {
            return new h0(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public h0[] newArray(int i10) {
            return new h0[i10];
        }
    }

    public h0() {
        this.f4346i = null;
        this.f4347j = new ArrayList<>();
        this.f4348k = new ArrayList<>();
    }

    public h0(Parcel parcel) {
        this.f4346i = null;
        this.f4347j = new ArrayList<>();
        this.f4348k = new ArrayList<>();
        this.f4342e = parcel.createStringArrayList();
        this.f4343f = parcel.createStringArrayList();
        this.f4344g = (b[]) parcel.createTypedArray(b.CREATOR);
        this.f4345h = parcel.readInt();
        this.f4346i = parcel.readString();
        this.f4347j = parcel.createStringArrayList();
        this.f4348k = parcel.createTypedArrayList(c.CREATOR);
        this.f4349l = parcel.createTypedArrayList(f0.k.CREATOR);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeStringList(this.f4342e);
        parcel.writeStringList(this.f4343f);
        parcel.writeTypedArray(this.f4344g, i10);
        parcel.writeInt(this.f4345h);
        parcel.writeString(this.f4346i);
        parcel.writeStringList(this.f4347j);
        parcel.writeTypedList(this.f4348k);
        parcel.writeTypedList(this.f4349l);
    }
}
