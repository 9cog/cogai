package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Collection;
import java.util.Set;
/* compiled from: PG */
/* renamed from: ijj  reason: default package */
/* loaded from: classes.dex */
public abstract class ijj implements Parcelable {
    public static final Parcelable.Creator CREATOR = new ijh();

    public static iji f() {
        iji ijiVar = new iji();
        ijiVar.e(0);
        int i = lgq.d;
        ijiVar.c(lmc.a);
        return ijiVar;
    }

    public abstract int a();

    public abstract lgy b();

    public abstract String c();

    public ilx d() {
        throw null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public inc e() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ijj)) {
            return false;
        }
        ijj ijjVar = (ijj) obj;
        inc e = e();
        if (e != null) {
            return e.equals(ijjVar.e());
        }
        if (ijjVar.e() == null) {
            return true;
        }
        return false;
    }

    public final ino g(ily ilyVar) {
        lgy b = b();
        String str = ((ikq) ilyVar).b;
        ino inoVar = (ino) b.get(str);
        if (inoVar == null) {
            ino inoVar2 = (ino) b().get(ino.q(str));
            if (inoVar2 != null) {
                inn f = inoVar2.f();
                f.k(str);
                return f.a();
            }
            String obj = toString();
            throw new IllegalArgumentException("Pack " + str + " is not part of manifest " + obj);
        }
        return inoVar;
    }

    public final lgq h(kzk kzkVar) {
        lnq it = b().values().iterator();
        lgl lglVar = null;
        while (it.hasNext()) {
            ino inoVar = (ino) it.next();
            if (kzkVar.a(inoVar)) {
                if (lglVar == null) {
                    int i = lgq.d;
                    lglVar = new lgl();
                }
                lglVar.h(inoVar);
            }
        }
        if (lglVar == null) {
            int i2 = lgq.d;
            return lmc.a;
        }
        return lglVar.f();
    }

    public final int hashCode() {
        inc e = e();
        if (e != null) {
            return e.hashCode();
        }
        return 0;
    }

    public final Collection i() {
        return b().values();
    }

    public final Set j() {
        return b().keySet();
    }

    public String toString() {
        return e().toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(c());
        parcel.writeInt(a());
        parcel.writeParcelableArray((ino[]) i().toArray(new ino[0]), i);
    }
}
