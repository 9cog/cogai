package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.concurrent.ExecutionException;
/* compiled from: PG */
/* renamed from: kye  reason: default package */
/* loaded from: classes.dex */
public final class kye implements Parcelable {
    public static final Parcelable.Creator CREATOR = new kyd();
    public final int a;
    public final Object b;
    public man c;
    private kyb d;

    public kye(int i, Object obj, man manVar) {
        this.a = i;
        this.b = obj;
        this.c = manVar;
    }

    public final void a() {
        kyb kybVar = this.d;
        if (kybVar != null && b()) {
            try {
                kybVar.d(this, new kxx(kybVar, this, mgb.P(this.c), 3));
            } catch (Error | RuntimeException e) {
                kybVar.b(this, e);
            } catch (ExecutionException e2) {
                kybVar.b(this, e2.getCause());
            }
        }
    }

    public final boolean b() {
        return this.c.isDone();
    }

    public final void c(kyb kybVar) {
        this.d = kybVar;
        a();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        String str;
        Object obj = this.b;
        if (obj != null) {
            str = "input=" + obj.getClass().getName() + ";";
        } else {
            str = "";
        }
        return "ParcelableFuture(" + str + "future=" + String.valueOf(this.c) + ")";
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    @Override // android.os.Parcelable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void writeToParcel(Parcel parcel, int i) {
        Throwable e;
        Throwable th;
        int i2;
        Object obj;
        parcel.writeInt(this.a);
        Object obj2 = null;
        if (b()) {
            try {
                obj = mgb.P(this.c);
                i2 = 1;
                th = null;
            } catch (Error | RuntimeException e2) {
                e = e2;
                th = e;
                i2 = 2;
                obj = null;
                int dataPosition = parcel.dataPosition();
                parcel.writeValue(this.b);
                obj2 = obj;
                int dataPosition2 = parcel.dataPosition();
                parcel.writeInt(i2);
                if (i2 != 0) {
                }
            } catch (ExecutionException e3) {
                e = e3.getCause();
                th = e;
                i2 = 2;
                obj = null;
                int dataPosition3 = parcel.dataPosition();
                parcel.writeValue(this.b);
                obj2 = obj;
                int dataPosition22 = parcel.dataPosition();
                parcel.writeInt(i2);
                if (i2 != 0) {
                }
            }
        } else {
            i2 = 0;
            obj = null;
            th = null;
        }
        int dataPosition32 = parcel.dataPosition();
        try {
            parcel.writeValue(this.b);
            obj2 = obj;
        } catch (RuntimeException e4) {
            parcel.setDataPosition(dataPosition32);
            parcel.writeValue(null);
            th = new kyh("Parceling failed for type and will be dropped: " + String.valueOf(this.b.getClass()) + "; " + e4.getMessage());
            i2 = 2;
        }
        int dataPosition222 = parcel.dataPosition();
        try {
            parcel.writeInt(i2);
            if (i2 != 0) {
                if (i2 != 1) {
                    parcel.writeValue(th);
                } else {
                    parcel.writeValue(obj2);
                }
            }
        } catch (RuntimeException e5) {
            parcel.setDataPosition(dataPosition222);
            kyh kyhVar = new kyh("Parceling failed for result and will be dropped: ".concat(String.valueOf(e5.getMessage())));
            parcel.writeInt(2);
            parcel.writeValue(kyhVar);
        }
    }

    public kye(Parcel parcel) {
        ClassLoader classLoader = getClass().getClassLoader();
        this.a = parcel.readInt();
        this.b = parcel.readValue(classLoader);
        int readInt = parcel.readInt();
        if (readInt == 0) {
            this.c = mgb.H(new kyh("ParcelableFuture was Parceled before the Future completed."));
        } else if (readInt == 1) {
            this.c = mgb.I(parcel.readValue(classLoader));
        } else if (readInt == 2) {
            this.c = mgb.H((Throwable) parcel.readValue(classLoader));
        } else {
            throw new IllegalArgumentException(a.ak(readInt, "Unknown result type: "));
        }
        a();
    }
}
