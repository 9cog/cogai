package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.apps.miphone.aiai.people.common.shortcut.Shortcut;
/* compiled from: PG */
/* renamed from: gan  reason: default package */
/* loaded from: classes.dex */
public final class gan implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        boolean z;
        boolean z2;
        ogo.e(parcel, "parcel");
        gaq gaqVar = (gaq) parcel.readParcelable(Shortcut.class.getClassLoader());
        String readString = parcel.readString();
        CharSequence charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        int readInt = parcel.readInt();
        int readInt2 = parcel.readInt();
        int readInt3 = parcel.readInt();
        int readInt4 = parcel.readInt();
        long readLong = parcel.readLong();
        int readInt5 = parcel.readInt();
        boolean z3 = false;
        if (readInt != 0) {
            z = true;
        } else {
            z = false;
        }
        if (readInt2 != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (readInt5 != 0) {
            z3 = true;
        }
        return new Shortcut(gaqVar, readString, charSequence, z, z2, readInt3, readInt4, readLong, z3, parcel.readString(), parcel.readLong());
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new Shortcut[i];
    }
}
