package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Date;
import java.util.List;
/* compiled from: PG */
/* renamed from: ino  reason: default package */
/* loaded from: classes.dex */
public abstract class ino implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    public static final lgq o;
    public static final Date p;
    public static final hfc q;

    static {
        hfc hfcVar = new hfc();
        q = hfcVar;
        o = lgq.m(hfcVar);
        p = new Date(Long.MAX_VALUE);
        CREATOR = new inm();
    }

    public static inn p() {
        inn innVar = new inn();
        innVar.m(0L);
        innVar.g(0L);
        innVar.j(0);
        innVar.h(0);
        innVar.n(true);
        innVar.i(p);
        return innVar;
    }

    public static String q(String str) {
        String str2;
        List c = mjx.f("_").c(str);
        String str3 = (String) c.get(0);
        if (c.size() > 1) {
            str2 = (String) c.get(1);
        } else {
            str2 = null;
        }
        String str4 = (String) mjx.f("-").c(str3).get(0);
        if (str2 != null) {
            return a.ap(str2, str4, "_");
        }
        return str4;
    }

    public abstract int a();

    public abstract int b();

    public abstract long c();

    public abstract long d();

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public abstract inc e();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ino)) {
            return false;
        }
        ino inoVar = (ino) obj;
        if (o() != null) {
            return o().equals(inoVar.o());
        }
        if (inoVar.o() == null) {
            return true;
        }
        return false;
    }

    public abstract inn f();

    public abstract lgq g();

    public abstract lgq h();

    public final int hashCode() {
        if (o() != null) {
            return o().hashCode();
        }
        return 0;
    }

    public abstract String i();

    public abstract String j();

    public abstract String k();

    public abstract Date l();

    public abstract boolean m();

    public ilx n() {
        throw null;
    }

    public ily o() {
        throw null;
    }

    public final String toString() {
        return i();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(e(), i);
        parcel.writeString(j());
        parcel.writeString(i());
        parcel.writeLong(d());
        parcel.writeLong(c());
        parcel.writeInt(b());
        parcel.writeInt(a());
        parcel.writeStringList(g());
        parcel.writeStringList(h());
        parcel.writeString(k());
        parcel.writeLong(l().getTime());
        parcel.writeString(n().b("label", null));
    }
}
