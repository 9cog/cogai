package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.fragment.app.o0;
import androidx.lifecycle.g;
import java.util.ArrayList;
/* JADX INFO: Access modifiers changed from: package-private */
@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public final class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* renamed from: e  reason: collision with root package name */
    final int[] f4267e;

    /* renamed from: f  reason: collision with root package name */
    final ArrayList<String> f4268f;

    /* renamed from: g  reason: collision with root package name */
    final int[] f4269g;

    /* renamed from: h  reason: collision with root package name */
    final int[] f4270h;

    /* renamed from: i  reason: collision with root package name */
    final int f4271i;

    /* renamed from: j  reason: collision with root package name */
    final String f4272j;

    /* renamed from: k  reason: collision with root package name */
    final int f4273k;

    /* renamed from: l  reason: collision with root package name */
    final int f4274l;

    /* renamed from: m  reason: collision with root package name */
    final CharSequence f4275m;

    /* renamed from: n  reason: collision with root package name */
    final int f4276n;

    /* renamed from: o  reason: collision with root package name */
    final CharSequence f4277o;

    /* renamed from: p  reason: collision with root package name */
    final ArrayList<String> f4278p;

    /* renamed from: q  reason: collision with root package name */
    final ArrayList<String> f4279q;

    /* renamed from: r  reason: collision with root package name */
    final boolean f4280r;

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

    b(Parcel parcel) {
        this.f4267e = parcel.createIntArray();
        this.f4268f = parcel.createStringArrayList();
        this.f4269g = parcel.createIntArray();
        this.f4270h = parcel.createIntArray();
        this.f4271i = parcel.readInt();
        this.f4272j = parcel.readString();
        this.f4273k = parcel.readInt();
        this.f4274l = parcel.readInt();
        this.f4275m = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f4276n = parcel.readInt();
        this.f4277o = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f4278p = parcel.createStringArrayList();
        this.f4279q = parcel.createStringArrayList();
        this.f4280r = parcel.readInt() != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(androidx.fragment.app.a aVar) {
        int size = aVar.f4437c.size();
        this.f4267e = new int[size * 6];
        if (!aVar.f4443i) {
            throw new IllegalStateException("Not on back stack");
        }
        this.f4268f = new ArrayList<>(size);
        this.f4269g = new int[size];
        this.f4270h = new int[size];
        int i10 = 0;
        int i11 = 0;
        while (i10 < size) {
            o0.a aVar2 = aVar.f4437c.get(i10);
            int i12 = i11 + 1;
            this.f4267e[i11] = aVar2.f4454a;
            ArrayList<String> arrayList = this.f4268f;
            Fragment fragment = aVar2.f4455b;
            arrayList.add(fragment != null ? fragment.f4207j : null);
            int[] iArr = this.f4267e;
            int i13 = i12 + 1;
            iArr[i12] = aVar2.f4456c ? 1 : 0;
            int i14 = i13 + 1;
            iArr[i13] = aVar2.f4457d;
            int i15 = i14 + 1;
            iArr[i14] = aVar2.f4458e;
            int i16 = i15 + 1;
            iArr[i15] = aVar2.f4459f;
            iArr[i16] = aVar2.f4460g;
            this.f4269g[i10] = aVar2.f4461h.ordinal();
            this.f4270h[i10] = aVar2.f4462i.ordinal();
            i10++;
            i11 = i16 + 1;
        }
        this.f4271i = aVar.f4442h;
        this.f4272j = aVar.f4445k;
        this.f4273k = aVar.f4264v;
        this.f4274l = aVar.f4446l;
        this.f4275m = aVar.f4447m;
        this.f4276n = aVar.f4448n;
        this.f4277o = aVar.f4449o;
        this.f4278p = aVar.f4450p;
        this.f4279q = aVar.f4451q;
        this.f4280r = aVar.f4452r;
    }

    private void a(androidx.fragment.app.a aVar) {
        int i10 = 0;
        int i11 = 0;
        while (true) {
            boolean z9 = true;
            if (i10 >= this.f4267e.length) {
                aVar.f4442h = this.f4271i;
                aVar.f4445k = this.f4272j;
                aVar.f4443i = true;
                aVar.f4446l = this.f4274l;
                aVar.f4447m = this.f4275m;
                aVar.f4448n = this.f4276n;
                aVar.f4449o = this.f4277o;
                aVar.f4450p = this.f4278p;
                aVar.f4451q = this.f4279q;
                aVar.f4452r = this.f4280r;
                return;
            }
            o0.a aVar2 = new o0.a();
            int i12 = i10 + 1;
            aVar2.f4454a = this.f4267e[i10];
            if (f0.J0(2)) {
                Log.v("FragmentManager", "Instantiate " + aVar + " op #" + i11 + " base fragment #" + this.f4267e[i12]);
            }
            aVar2.f4461h = g.b.values()[this.f4269g[i11]];
            aVar2.f4462i = g.b.values()[this.f4270h[i11]];
            int[] iArr = this.f4267e;
            int i13 = i12 + 1;
            if (iArr[i12] == 0) {
                z9 = false;
            }
            aVar2.f4456c = z9;
            int i14 = i13 + 1;
            int i15 = iArr[i13];
            aVar2.f4457d = i15;
            int i16 = i14 + 1;
            int i17 = iArr[i14];
            aVar2.f4458e = i17;
            int i18 = i16 + 1;
            int i19 = iArr[i16];
            aVar2.f4459f = i19;
            int i20 = iArr[i18];
            aVar2.f4460g = i20;
            aVar.f4438d = i15;
            aVar.f4439e = i17;
            aVar.f4440f = i19;
            aVar.f4441g = i20;
            aVar.e(aVar2);
            i11++;
            i10 = i18 + 1;
        }
    }

    public androidx.fragment.app.a b(f0 f0Var) {
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(f0Var);
        a(aVar);
        aVar.f4264v = this.f4273k;
        for (int i10 = 0; i10 < this.f4268f.size(); i10++) {
            String str = this.f4268f.get(i10);
            if (str != null) {
                aVar.f4437c.get(i10).f4455b = f0Var.g0(str);
            }
        }
        aVar.p(1);
        return aVar;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeIntArray(this.f4267e);
        parcel.writeStringList(this.f4268f);
        parcel.writeIntArray(this.f4269g);
        parcel.writeIntArray(this.f4270h);
        parcel.writeInt(this.f4271i);
        parcel.writeString(this.f4272j);
        parcel.writeInt(this.f4273k);
        parcel.writeInt(this.f4274l);
        TextUtils.writeToParcel(this.f4275m, parcel, 0);
        parcel.writeInt(this.f4276n);
        TextUtils.writeToParcel(this.f4277o, parcel, 0);
        parcel.writeStringList(this.f4278p);
        parcel.writeStringList(this.f4279q);
        parcel.writeInt(this.f4280r ? 1 : 0);
    }
}
