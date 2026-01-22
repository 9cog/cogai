package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
/* compiled from: PG */
/* renamed from: bja  reason: default package */
/* loaded from: classes.dex */
public final class bja extends View.BaseSavedState {
    public static final Parcelable.Creator CREATOR = new biz();
    public boolean a;
    public boolean b;

    public bja(Parcel parcel) {
        super(parcel);
        this.a = ((Boolean) parcel.readValue(null)).booleanValue();
        this.b = ((Boolean) parcel.readValue(null)).booleanValue();
    }

    public final String toString() {
        String hexString = Integer.toHexString(System.identityHashCode(this));
        boolean z = this.a;
        boolean z2 = this.b;
        return "MainSwitchBar.SavedState{" + hexString + " checked=" + z + " visible=" + z2 + "}";
    }

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeValue(Boolean.valueOf(this.a));
        parcel.writeValue(Boolean.valueOf(this.b));
    }

    public bja(Parcelable parcelable) {
        super(parcelable);
    }
}
