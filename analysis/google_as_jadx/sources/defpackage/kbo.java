package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: kbo  reason: default package */
/* loaded from: classes.dex */
public final class kbo implements Parcelable {
    public static final Parcelable.Creator CREATOR = new kbn();
    public mwe a;
    public String b;
    public mwr c;
    public long d;
    public boolean e;
    public String f;
    public int g;

    public kbo() {
        this.a = mwe.a;
        this.g = 1;
        this.b = "";
        this.c = mwr.a;
        this.d = 0L;
        this.e = false;
        this.f = "";
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str;
        parcel.writeByteArray(this.a.toByteArray());
        int i2 = this.g;
        switch (i2) {
            case 1:
                str = "NOT_SET";
                break;
            case 2:
                str = "SURVEY_SHOWN";
                break;
            case 3:
                str = "SURVEY_ACCEPTED";
                break;
            case 4:
                str = "INVITATION_ANSWERED";
                break;
            case Barcode.PRODUCT /* 5 */:
                str = "QUESTION_ANSWERED";
                break;
            case Barcode.SMS /* 6 */:
                str = "SURVEY_CLOSED";
                break;
            default:
                str = "null";
                break;
        }
        if (i2 != 0) {
            parcel.writeString(str);
            parcel.writeString(this.b);
            parcel.writeByteArray(this.c.toByteArray());
            parcel.writeLong(this.d);
            parcel.writeInt(this.e ? 1 : 0);
            parcel.writeString(this.f);
            return;
        }
        throw null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public kbo(Parcel parcel) {
        char c;
        mwe mweVar;
        byte[] createByteArray = parcel.createByteArray();
        if (kcr.b != null) {
            kgj kgjVar = kcr.c;
            Context context = kcr.b;
            kcr.b();
            if (createByteArray != null) {
                mweVar = (mwe) kcu.c(mwe.a, createByteArray);
            } else {
                mweVar = mwe.a;
            }
            this.a = mweVar;
        } else {
            this.a = (mwe) kcu.c(mwe.a, createByteArray);
        }
        String readString = parcel.readString();
        int i = 5;
        switch (readString.hashCode()) {
            case -1446966090:
                if (readString.equals("NOT_SET")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -1226895677:
                if (readString.equals("INVITATION_ANSWERED")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case -904377066:
                if (readString.equals("QUESTION_ANSWERED")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case -801661455:
                if (readString.equals("SURVEY_CLOSED")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case -541898004:
                if (readString.equals("SURVEY_ACCEPTED")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 127344588:
                if (readString.equals("SURVEY_SHOWN")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c == 0) {
            i = 1;
        } else if (c == 1) {
            i = 2;
        } else if (c == 2) {
            i = 3;
        } else if (c == 3) {
            i = 4;
        } else if (c != 4) {
            if (c != 5) {
                throw new IllegalArgumentException();
            }
            i = 6;
        }
        this.g = i;
        this.b = parcel.readString();
        byte[] createByteArray2 = parcel.createByteArray();
        if (createByteArray2 != null) {
            this.c = (mwr) kcu.c(mwr.a, createByteArray2);
        } else {
            this.c = mwr.a;
        }
        this.d = parcel.readLong();
        this.e = parcel.readInt() > 0;
        this.f = parcel.readString();
    }
}
