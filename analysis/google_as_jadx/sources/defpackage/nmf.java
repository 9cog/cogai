package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.InputStream;
/* compiled from: PG */
/* renamed from: nmf  reason: default package */
/* loaded from: classes.dex */
public final class nmf implements nit {
    private final Parcelable.Creator a;
    private final boolean b;

    public nmf(Parcelable.Creator creator, boolean z) {
        this.a = creator;
        this.b = z;
    }

    @Override // defpackage.nit
    public final /* bridge */ /* synthetic */ InputStream a(Object obj) {
        boolean z = this.b;
        return new nmr(this.a, (Parcelable) obj, z);
    }

    @Override // defpackage.nit
    public final /* bridge */ /* synthetic */ Object b(InputStream inputStream) {
        if (inputStream instanceof nmr) {
            nmr nmrVar = (nmr) inputStream;
            if (nmrVar.b) {
                return nmrVar.c;
            }
            if (nmrVar.e == null) {
                Parcelable parcelable = nmrVar.c;
                Parcelable.Creator creator = nmrVar.a;
                hgz.at(creator);
                Parcel obtain = Parcel.obtain();
                parcelable.writeToParcel(obtain, 0);
                obtain.setDataPosition(0);
                obtain.recycle();
                nmrVar.e = (Parcelable) creator.createFromParcel(obtain);
            }
            return nmrVar.e;
        }
        throw new UnsupportedOperationException("Can't unmarshall a parcelable from a regular byte stream");
    }
}
