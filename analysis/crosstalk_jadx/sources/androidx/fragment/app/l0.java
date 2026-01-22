package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.lifecycle.g;
import com.google.android.libraries.barhopper.RecognitionOptions;
/* JADX INFO: Access modifiers changed from: package-private */
@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public final class l0 implements Parcelable {
    public static final Parcelable.Creator<l0> CREATOR = new a();

    /* renamed from: e  reason: collision with root package name */
    final String f4385e;

    /* renamed from: f  reason: collision with root package name */
    final String f4386f;

    /* renamed from: g  reason: collision with root package name */
    final boolean f4387g;

    /* renamed from: h  reason: collision with root package name */
    final int f4388h;

    /* renamed from: i  reason: collision with root package name */
    final int f4389i;

    /* renamed from: j  reason: collision with root package name */
    final String f4390j;

    /* renamed from: k  reason: collision with root package name */
    final boolean f4391k;

    /* renamed from: l  reason: collision with root package name */
    final boolean f4392l;

    /* renamed from: m  reason: collision with root package name */
    final boolean f4393m;

    /* renamed from: n  reason: collision with root package name */
    final boolean f4394n;

    /* renamed from: o  reason: collision with root package name */
    final int f4395o;

    /* renamed from: p  reason: collision with root package name */
    final String f4396p;

    /* renamed from: q  reason: collision with root package name */
    final int f4397q;

    /* renamed from: r  reason: collision with root package name */
    final boolean f4398r;

    /* loaded from: classes.dex */
    class a implements Parcelable.Creator<l0> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public l0 createFromParcel(Parcel parcel) {
            return new l0(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public l0[] newArray(int i10) {
            return new l0[i10];
        }
    }

    l0(Parcel parcel) {
        this.f4385e = parcel.readString();
        this.f4386f = parcel.readString();
        this.f4387g = parcel.readInt() != 0;
        this.f4388h = parcel.readInt();
        this.f4389i = parcel.readInt();
        this.f4390j = parcel.readString();
        this.f4391k = parcel.readInt() != 0;
        this.f4392l = parcel.readInt() != 0;
        this.f4393m = parcel.readInt() != 0;
        this.f4394n = parcel.readInt() != 0;
        this.f4395o = parcel.readInt();
        this.f4396p = parcel.readString();
        this.f4397q = parcel.readInt();
        this.f4398r = parcel.readInt() != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public l0(Fragment fragment) {
        this.f4385e = fragment.getClass().getName();
        this.f4386f = fragment.f4207j;
        this.f4387g = fragment.f4216s;
        this.f4388h = fragment.B;
        this.f4389i = fragment.C;
        this.f4390j = fragment.D;
        this.f4391k = fragment.G;
        this.f4392l = fragment.f4214q;
        this.f4393m = fragment.F;
        this.f4394n = fragment.E;
        this.f4395o = fragment.W.ordinal();
        this.f4396p = fragment.f4210m;
        this.f4397q = fragment.f4211n;
        this.f4398r = fragment.O;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Fragment a(w wVar, ClassLoader classLoader) {
        Fragment a10 = wVar.a(classLoader, this.f4385e);
        a10.f4207j = this.f4386f;
        a10.f4216s = this.f4387g;
        a10.f4218u = true;
        a10.B = this.f4388h;
        a10.C = this.f4389i;
        a10.D = this.f4390j;
        a10.G = this.f4391k;
        a10.f4214q = this.f4392l;
        a10.F = this.f4393m;
        a10.E = this.f4394n;
        a10.W = g.b.values()[this.f4395o];
        a10.f4210m = this.f4396p;
        a10.f4211n = this.f4397q;
        a10.O = this.f4398r;
        return a10;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder((int) RecognitionOptions.ITF);
        sb.append("FragmentState{");
        sb.append(this.f4385e);
        sb.append(" (");
        sb.append(this.f4386f);
        sb.append(")}:");
        if (this.f4387g) {
            sb.append(" fromLayout");
        }
        if (this.f4389i != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.f4389i));
        }
        String str = this.f4390j;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(this.f4390j);
        }
        if (this.f4391k) {
            sb.append(" retainInstance");
        }
        if (this.f4392l) {
            sb.append(" removing");
        }
        if (this.f4393m) {
            sb.append(" detached");
        }
        if (this.f4394n) {
            sb.append(" hidden");
        }
        if (this.f4396p != null) {
            sb.append(" targetWho=");
            sb.append(this.f4396p);
            sb.append(" targetRequestCode=");
            sb.append(this.f4397q);
        }
        if (this.f4398r) {
            sb.append(" userVisibleHint");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f4385e);
        parcel.writeString(this.f4386f);
        parcel.writeInt(this.f4387g ? 1 : 0);
        parcel.writeInt(this.f4388h);
        parcel.writeInt(this.f4389i);
        parcel.writeString(this.f4390j);
        parcel.writeInt(this.f4391k ? 1 : 0);
        parcel.writeInt(this.f4392l ? 1 : 0);
        parcel.writeInt(this.f4393m ? 1 : 0);
        parcel.writeInt(this.f4394n ? 1 : 0);
        parcel.writeInt(this.f4395o);
        parcel.writeString(this.f4396p);
        parcel.writeInt(this.f4397q);
        parcel.writeInt(this.f4398r ? 1 : 0);
    }
}
