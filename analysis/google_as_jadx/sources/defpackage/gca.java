package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.UserHandle;
/* compiled from: PG */
/* renamed from: gca  reason: default package */
/* loaded from: classes.dex */
public final class gca {
    public final Bitmap a;
    public final eka b;
    public final Cfor c;
    public final String d;
    public final Long e;
    public final Uri f;
    public final Integer g;
    public final String h;
    public final String i;
    public final String j;
    public final int k;
    public final fte l;
    public final Boolean m;
    public final UserHandle n;
    public final frc o;

    public gca() {
        throw null;
    }

    public final boolean equals(Object obj) {
        Boolean bool;
        UserHandle userHandle;
        frc frcVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof gca) {
            gca gcaVar = (gca) obj;
            Bitmap bitmap = this.a;
            if (bitmap != null ? bitmap.equals(gcaVar.a) : gcaVar.a == null) {
                eka ekaVar = this.b;
                if (ekaVar != null ? ekaVar.equals(gcaVar.b) : gcaVar.b == null) {
                    Cfor cfor = this.c;
                    if (cfor != null ? cfor.equals(gcaVar.c) : gcaVar.c == null) {
                        String str = this.d;
                        if (str != null ? str.equals(gcaVar.d) : gcaVar.d == null) {
                            Long l = this.e;
                            if (l != null ? l.equals(gcaVar.e) : gcaVar.e == null) {
                                Uri uri = this.f;
                                if (uri != null ? uri.equals(gcaVar.f) : gcaVar.f == null) {
                                    Integer num = this.g;
                                    if (num != null ? num.equals(gcaVar.g) : gcaVar.g == null) {
                                        String str2 = this.h;
                                        if (str2 != null ? str2.equals(gcaVar.h) : gcaVar.h == null) {
                                            if (this.i.equals(gcaVar.i) && this.j.equals(gcaVar.j) && this.k == gcaVar.k && this.l.equals(gcaVar.l) && ((bool = this.m) != null ? bool.equals(gcaVar.m) : gcaVar.m == null) && ((userHandle = this.n) != null ? userHandle.equals(gcaVar.n) : gcaVar.n == null) && ((frcVar = this.o) != null ? frcVar.equals(gcaVar.o) : gcaVar.o == null)) {
                                                return true;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6;
        int hashCode7;
        int hashCode8;
        int hashCode9;
        int hashCode10;
        Bitmap bitmap = this.a;
        int i = 0;
        if (bitmap == null) {
            hashCode = 0;
        } else {
            hashCode = bitmap.hashCode();
        }
        eka ekaVar = this.b;
        if (ekaVar == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = ekaVar.hashCode();
        }
        int i2 = hashCode ^ 1000003;
        Cfor cfor = this.c;
        if (cfor == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = cfor.hashCode();
        }
        int i3 = ((((i2 * 1000003) ^ hashCode2) * 1000003) ^ hashCode3) * 1000003;
        String str = this.d;
        if (str == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str.hashCode();
        }
        int i4 = (i3 ^ hashCode4) * 1000003;
        Long l = this.e;
        if (l == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = l.hashCode();
        }
        int i5 = (i4 ^ hashCode5) * 1000003;
        Uri uri = this.f;
        if (uri == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = uri.hashCode();
        }
        int i6 = (i5 ^ hashCode6) * 1000003;
        Integer num = this.g;
        if (num == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = num.hashCode();
        }
        int i7 = (i6 ^ hashCode7) * 1000003;
        String str2 = this.h;
        if (str2 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = str2.hashCode();
        }
        int hashCode11 = (((((((((i7 ^ hashCode8) * 1000003) ^ this.i.hashCode()) * 1000003) ^ this.j.hashCode()) * 1000003) ^ this.k) * 1000003) ^ this.l.hashCode()) * 1000003;
        Boolean bool = this.m;
        if (bool == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = bool.hashCode();
        }
        int i8 = (hashCode11 ^ hashCode9) * 1000003;
        UserHandle userHandle = this.n;
        if (userHandle == null) {
            hashCode10 = 0;
        } else {
            hashCode10 = userHandle.hashCode();
        }
        int i9 = (i8 ^ hashCode10) * 1000003;
        frc frcVar = this.o;
        if (frcVar != null) {
            i = frcVar.hashCode();
        }
        return i9 ^ i;
    }

    public final String toString() {
        frc frcVar = this.o;
        UserHandle userHandle = this.n;
        fte fteVar = this.l;
        Uri uri = this.f;
        Cfor cfor = this.c;
        eka ekaVar = this.b;
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(ekaVar);
        String valueOf3 = String.valueOf(cfor);
        String valueOf4 = String.valueOf(uri);
        String valueOf5 = String.valueOf(fteVar);
        String valueOf6 = String.valueOf(userHandle);
        String valueOf7 = String.valueOf(frcVar);
        return "ScreenInput{bitmap=" + valueOf + ", screenContent=" + valueOf2 + ", viewHierarchy=" + valueOf3 + ", sessionId=" + this.d + ", captureTimestampMs=" + this.e + ", bitmapUri=" + valueOf4 + ", bundleVersion=" + this.g + ", debugScreenInfoText=" + this.h + ", packageName=" + this.i + ", activityName=" + this.j + ", taskId=" + this.k + ", overviewConfig=" + valueOf5 + ", isManagedProfile=" + this.m + ", userHandle=" + valueOf6 + ", contentCallback=" + valueOf7 + "}";
    }

    public gca(Bitmap bitmap, eka ekaVar, Cfor cfor, String str, Long l, Uri uri, Integer num, String str2, String str3, String str4, int i, fte fteVar, Boolean bool, UserHandle userHandle, frc frcVar) {
        this.a = bitmap;
        this.b = ekaVar;
        this.c = cfor;
        this.d = str;
        this.e = l;
        this.f = uri;
        this.g = num;
        this.h = str2;
        this.i = str3;
        this.j = str4;
        this.k = i;
        this.l = fteVar;
        this.m = bool;
        this.n = userHandle;
        this.o = frcVar;
    }
}
