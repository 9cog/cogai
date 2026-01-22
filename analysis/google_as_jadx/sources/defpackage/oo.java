package defpackage;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PG */
/* renamed from: oo  reason: default package */
/* loaded from: classes.dex */
public final class oo implements Parcelable {
    public static final Parcelable.Creator CREATOR = new on();
    public final IntentSender a;
    public final Intent b;
    public final int c;
    public final int d;

    public oo(IntentSender intentSender, Intent intent, int i, int i2) {
        ogo.e(intentSender, "intentSender");
        this.a = intentSender;
        this.b = intent;
        this.c = i;
        this.d = i2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        ogo.e(parcel, "dest");
        parcel.writeParcelable(this.a, i);
        parcel.writeParcelable(this.b, i);
        parcel.writeInt(this.c);
        parcel.writeInt(this.d);
    }
}
