package com.google.android.apps.miphone.aiai.people.common.shortcut;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.apps.common.proguard.UsedByReflection;
/* compiled from: PG */
@UsedByReflection
/* loaded from: classes.dex */
public final class Shortcut implements Parcelable {
    public static final Parcelable.Creator CREATOR = new gan();
    public final boolean a;
    public final long b;
    private final gaq c;
    private final String d;
    private final CharSequence e;
    private final boolean f;
    private final int g;
    private final int h;
    private final long i;
    private final boolean j;
    private final String k;

    public Shortcut(gaq gaqVar, String str, CharSequence charSequence, boolean z, boolean z2, int i, int i2, long j, boolean z3, String str2, long j2) {
        ogo.e(gaqVar, "appId");
        ogo.e(str, "shortcutId");
        ogo.e(charSequence, "label");
        ogo.e(str2, "phoneNumberE164");
        this.c = gaqVar;
        this.d = str;
        this.e = charSequence;
        this.a = z;
        this.f = z2;
        this.g = i;
        this.h = i2;
        this.i = j;
        this.j = z3;
        this.k = str2;
        this.b = j2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Shortcut)) {
            return false;
        }
        Shortcut shortcut = (Shortcut) obj;
        if (ogo.i(this.c, shortcut.c) && ogo.i(this.d, shortcut.d) && ogo.i(this.e, shortcut.e) && this.a == shortcut.a && this.f == shortcut.f && this.g == shortcut.g && this.h == shortcut.h && this.i == shortcut.i && this.j == shortcut.j && ogo.i(this.k, shortcut.k) && this.b == shortcut.b) {
            return true;
        }
        return false;
    }

    @UsedByReflection
    public final gaq getAppId() {
        return this.c;
    }

    @UsedByReflection
    public final CharSequence getLabel() {
        return this.e;
    }

    @UsedByReflection
    public final String getShortcutId() {
        return this.d;
    }

    public final int hashCode() {
        int hashCode = (((this.c.hashCode() * 31) + this.d.hashCode()) * 31) + this.e.hashCode();
        String str = this.k;
        boolean z = this.j;
        long j = this.i;
        return (((((((((((((((hashCode * 31) + a.g(this.a)) * 31) + a.g(this.f)) * 31) + this.g) * 31) + this.h) * 31) + a.l(j)) * 31) + a.g(z)) * 31) + str.hashCode()) * 31) + a.l(this.b);
    }

    public final String toString() {
        return "Shortcut(appId=" + this.c + ", shortcutId=" + this.d + ", label=" + ((Object) this.e) + ", isImportantConversation=" + this.a + ", isNotificationSilenced=" + this.f + ", rank=" + this.g + ", timestampRank=" + this.h + ", lastUpdatedTimestampMs=" + this.i + ", isDynamic=" + this.j + ", phoneNumberE164=" + this.k + ", lastOutgoingMsgTimestampMs=" + this.b + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        ogo.e(parcel, "dest");
        parcel.writeParcelable(this.c, i);
        parcel.writeString(this.d);
        TextUtils.writeToParcel(this.e, parcel, i);
        parcel.writeInt(this.a ? 1 : 0);
        parcel.writeInt(this.f ? 1 : 0);
        parcel.writeInt(this.g);
        parcel.writeInt(this.h);
        parcel.writeLong(this.i);
        parcel.writeInt(this.j ? 1 : 0);
        parcel.writeString(this.k);
        parcel.writeLong(this.b);
    }
}
