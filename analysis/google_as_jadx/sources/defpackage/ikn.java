package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Comparator;
import java.util.List;
/* compiled from: PG */
/* renamed from: ikn  reason: default package */
/* loaded from: classes.dex */
public abstract class ikn implements Parcelable {
    public static final Parcelable.Creator CREATOR = new ikm();
    public static final Comparator a = new Comparator() { // from class: ikj
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ((ino) obj).o().compareTo(((ino) obj2).o());
        }
    };

    public static lgq h(Parcelable[] parcelableArr) {
        if (parcelableArr == null) {
            int i = lgq.d;
            return lmc.a;
        }
        int i2 = lgq.d;
        lgl lglVar = new lgl();
        for (Parcelable parcelable : parcelableArr) {
            lglVar.h((ino) parcelable);
        }
        return lglVar.f();
    }

    public static final String i(List list) {
        return ina.h(list, new kza() { // from class: ikl
            @Override // defpackage.kza
            public final Object a(Object obj) {
                ino inoVar = (ino) obj;
                if (inoVar != null) {
                    return inoVar.o().f(false);
                }
                return "null";
            }
        });
    }

    public abstract lgq a();

    public abstract lgq b();

    public abstract lgq c();

    public abstract lgq d();

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public abstract boolean e();

    public abstract boolean f();

    public abstract byte[] g();

    public String toString() {
        boolean z;
        kzh kzhVar = new kzh("");
        kzhVar.b("old", c());
        kzhVar.b("new", b());
        if (g() != null) {
            z = true;
        } else {
            z = false;
        }
        kzhVar.g("metadata", z);
        kzhVar.g("last batch", f());
        return kzhVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelableArray((ino[]) c().toArray(new ino[0]), i);
        parcel.writeParcelableArray((ino[]) b().toArray(new ino[0]), i);
        parcel.writeParcelableArray((ino[]) a().toArray(new ino[0]), i);
        parcel.writeParcelableArray((ino[]) d().toArray(new ino[0]), i);
        parcel.writeInt(e() ? 1 : 0);
        parcel.writeInt(f() ? 1 : 0);
        parcel.writeByteArray(g());
    }
}
