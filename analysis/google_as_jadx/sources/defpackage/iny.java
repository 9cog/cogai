package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PG */
/* renamed from: iny  reason: default package */
/* loaded from: classes.dex */
public abstract class iny implements Parcelable {
    public static final Parcelable.Creator CREATOR = new inw();

    public static inx g() {
        inx inxVar = new inx();
        inxVar.g(0);
        inxVar.d(0);
        inxVar.c(0);
        inxVar.e(0);
        inxVar.b(0);
        return inxVar;
    }

    public static iny h(ino inoVar) {
        inx g = g();
        g.f(inoVar);
        return g.a();
    }

    public abstract int a();

    public abstract int b();

    public abstract int c();

    public abstract int d();

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public abstract int e();

    public abstract ino f();

    /* JADX WARN: Removed duplicated region for block: B:20:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String i(boolean z, boolean z2) {
        String str;
        String b;
        int e;
        ily o = f().o();
        if (z) {
            str = o.f(z2);
        } else if (z2) {
            str = o.toString();
        } else {
            str = ((ikq) o).b;
        }
        int c = c();
        int b2 = b();
        int d = d();
        int a = a();
        String str2 = null;
        if (c == 0) {
            c = 0;
            if (b2 == 0) {
                if (d == 0) {
                    if (a != 0) {
                        b2 = 0;
                        d = 0;
                    } else {
                        b = null;
                        e = e();
                        if (e != 0) {
                            str2 = ina.m(e);
                        }
                        if (b != null && str2 == null) {
                            return str;
                        }
                        String concat = "{".concat(String.valueOf(str));
                        if (b != null) {
                            concat = a.ap(b, concat, ", ");
                        }
                        if (str2 != null) {
                            concat = a.ap(str2, concat, ", ");
                        }
                        return concat.concat("}");
                    }
                } else {
                    b2 = 0;
                }
            }
        }
        b = ina.b(c, b2, d, a);
        e = e();
        if (e != 0) {
        }
        if (b != null) {
        }
        String concat2 = "{".concat(String.valueOf(str));
        if (b != null) {
        }
        if (str2 != null) {
        }
        return concat2.concat("}");
    }

    public String toString() {
        return i(false, true);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(f(), i);
        parcel.writeInt(c());
        parcel.writeInt(b());
        parcel.writeInt(d());
        parcel.writeInt(a());
        parcel.writeInt(e());
    }
}
