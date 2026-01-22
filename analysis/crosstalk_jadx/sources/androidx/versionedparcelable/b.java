package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import java.lang.reflect.Method;
/* loaded from: classes.dex */
class b extends a {

    /* renamed from: d  reason: collision with root package name */
    private final SparseIntArray f5331d;

    /* renamed from: e  reason: collision with root package name */
    private final Parcel f5332e;

    /* renamed from: f  reason: collision with root package name */
    private final int f5333f;

    /* renamed from: g  reason: collision with root package name */
    private final int f5334g;

    /* renamed from: h  reason: collision with root package name */
    private final String f5335h;

    /* renamed from: i  reason: collision with root package name */
    private int f5336i;

    /* renamed from: j  reason: collision with root package name */
    private int f5337j;

    /* renamed from: k  reason: collision with root package name */
    private int f5338k;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new l0.a(), new l0.a(), new l0.a());
    }

    private b(Parcel parcel, int i10, int i11, String str, l0.a<String, Method> aVar, l0.a<String, Method> aVar2, l0.a<String, Class> aVar3) {
        super(aVar, aVar2, aVar3);
        this.f5331d = new SparseIntArray();
        this.f5336i = -1;
        this.f5338k = -1;
        this.f5332e = parcel;
        this.f5333f = i10;
        this.f5334g = i11;
        this.f5337j = i10;
        this.f5335h = str;
    }

    @Override // androidx.versionedparcelable.a
    public void A(byte[] bArr) {
        if (bArr == null) {
            this.f5332e.writeInt(-1);
            return;
        }
        this.f5332e.writeInt(bArr.length);
        this.f5332e.writeByteArray(bArr);
    }

    @Override // androidx.versionedparcelable.a
    protected void C(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.f5332e, 0);
    }

    @Override // androidx.versionedparcelable.a
    public void E(int i10) {
        this.f5332e.writeInt(i10);
    }

    @Override // androidx.versionedparcelable.a
    public void G(Parcelable parcelable) {
        this.f5332e.writeParcelable(parcelable, 0);
    }

    @Override // androidx.versionedparcelable.a
    public void I(String str) {
        this.f5332e.writeString(str);
    }

    @Override // androidx.versionedparcelable.a
    public void a() {
        int i10 = this.f5336i;
        if (i10 >= 0) {
            int i11 = this.f5331d.get(i10);
            int dataPosition = this.f5332e.dataPosition();
            this.f5332e.setDataPosition(i11);
            this.f5332e.writeInt(dataPosition - i11);
            this.f5332e.setDataPosition(dataPosition);
        }
    }

    @Override // androidx.versionedparcelable.a
    protected a b() {
        Parcel parcel = this.f5332e;
        int dataPosition = parcel.dataPosition();
        int i10 = this.f5337j;
        if (i10 == this.f5333f) {
            i10 = this.f5334g;
        }
        int i11 = i10;
        return new b(parcel, dataPosition, i11, this.f5335h + "  ", this.f5328a, this.f5329b, this.f5330c);
    }

    @Override // androidx.versionedparcelable.a
    public boolean g() {
        return this.f5332e.readInt() != 0;
    }

    @Override // androidx.versionedparcelable.a
    public byte[] i() {
        int readInt = this.f5332e.readInt();
        if (readInt < 0) {
            return null;
        }
        byte[] bArr = new byte[readInt];
        this.f5332e.readByteArray(bArr);
        return bArr;
    }

    @Override // androidx.versionedparcelable.a
    protected CharSequence k() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.f5332e);
    }

    @Override // androidx.versionedparcelable.a
    public boolean m(int i10) {
        while (this.f5337j < this.f5334g) {
            int i11 = this.f5338k;
            if (i11 == i10) {
                return true;
            }
            if (String.valueOf(i11).compareTo(String.valueOf(i10)) > 0) {
                return false;
            }
            this.f5332e.setDataPosition(this.f5337j);
            int readInt = this.f5332e.readInt();
            this.f5338k = this.f5332e.readInt();
            this.f5337j += readInt;
        }
        return this.f5338k == i10;
    }

    @Override // androidx.versionedparcelable.a
    public int o() {
        return this.f5332e.readInt();
    }

    @Override // androidx.versionedparcelable.a
    public <T extends Parcelable> T q() {
        return (T) this.f5332e.readParcelable(getClass().getClassLoader());
    }

    @Override // androidx.versionedparcelable.a
    public String s() {
        return this.f5332e.readString();
    }

    @Override // androidx.versionedparcelable.a
    public void w(int i10) {
        a();
        this.f5336i = i10;
        this.f5331d.put(i10, this.f5332e.dataPosition());
        E(0);
        E(i10);
    }

    @Override // androidx.versionedparcelable.a
    public void y(boolean z9) {
        this.f5332e.writeInt(z9 ? 1 : 0);
    }
}
