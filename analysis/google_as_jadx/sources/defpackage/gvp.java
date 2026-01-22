package defpackage;

import android.content.ComponentName;
import android.os.IBinder;
import j$.time.Instant;
/* compiled from: PG */
/* renamed from: gvp  reason: default package */
/* loaded from: classes.dex */
public final class gvp {
    public final ComponentName a;
    public final String b;
    public final String c;
    public final Instant d;
    public final bqh e;
    public final boolean f;
    public final boolean g;
    public final IBinder h;
    private final String i;
    private final String j;

    public gvp() {
        throw null;
    }

    public static gvp a(brc brcVar, Instant instant, boolean z, boolean z2, String str) {
        ComponentName componentName = brcVar.d().b;
        String str2 = brcVar.c().a;
        String num = Integer.toString(brcVar.d().c);
        String k = brcVar.k();
        bqh bqhVar = brcVar.c().b;
        IBinder b = brcVar.b();
        if (componentName != null) {
            if (num != null) {
                if (k != null) {
                    if (instant != null) {
                        if (bqhVar == null) {
                            bqhVar = bqh.b;
                        }
                        bqh bqhVar2 = bqhVar;
                        if (bqhVar2 != null) {
                            return new gvp(componentName, num, k, str2, str, instant, bqhVar2, z2, z, b);
                        }
                        throw new NullPointerException("Null activityId");
                    }
                    throw new NullPointerException("Null timestamp");
                }
                throw new NullPointerException("Null vcSessionId");
            }
            throw new NullPointerException("Null taskId");
        }
        throw new NullPointerException("Null componentName");
    }

    public final String b() {
        return this.a.getPackageName();
    }

    public final boolean equals(Object obj) {
        String str;
        String str2;
        IBinder iBinder;
        if (obj == this) {
            return true;
        }
        if (obj instanceof gvp) {
            gvp gvpVar = (gvp) obj;
            if (this.a.equals(gvpVar.a) && this.i.equals(gvpVar.i) && this.b.equals(gvpVar.b) && ((str = this.c) != null ? str.equals(gvpVar.c) : gvpVar.c == null) && ((str2 = this.j) != null ? str2.equals(gvpVar.j) : gvpVar.j == null) && this.d.equals(gvpVar.d) && this.e.equals(gvpVar.e) && this.f == gvpVar.f && this.g == gvpVar.g && ((iBinder = this.h) != null ? iBinder.equals(gvpVar.h) : gvpVar.h == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int i;
        int hashCode3 = ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.i.hashCode()) * 1000003) ^ this.b.hashCode();
        String str = this.c;
        int i2 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i3 = ((hashCode3 * 1000003) ^ hashCode) * 1000003;
        String str2 = this.j;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int hashCode4 = (((((i3 ^ hashCode2) * (-721379959)) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode()) * 1000003;
        int i4 = 1237;
        if (true != this.f) {
            i = 1237;
        } else {
            i = 1231;
        }
        int i5 = (hashCode4 ^ i) * 1000003;
        if (true == this.g) {
            i4 = 1231;
        }
        int i6 = (i5 ^ i4) * 1000003;
        IBinder iBinder = this.h;
        if (iBinder != null) {
            i2 = iBinder.hashCode();
        }
        return i6 ^ i2;
    }

    public final String toString() {
        IBinder iBinder = this.h;
        bqh bqhVar = this.e;
        Instant instant = this.d;
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(instant);
        String valueOf3 = String.valueOf(bqhVar);
        String valueOf4 = String.valueOf(iBinder);
        return "CaptureState{componentName=" + valueOf + ", taskId=" + this.i + ", vcSessionId=" + this.b + ", locusId=" + this.c + ", exitLocusId=" + this.j + ", shortcutId=null, timestamp=" + valueOf2 + ", activityId=" + valueOf3 + ", isGroupChat=" + this.f + ", needsRevision=" + this.g + ", windowToken=" + valueOf4 + "}";
    }

    public gvp(ComponentName componentName, String str, String str2, String str3, String str4, Instant instant, bqh bqhVar, boolean z, boolean z2, IBinder iBinder) {
        this.a = componentName;
        this.i = str;
        this.b = str2;
        this.c = str3;
        this.j = str4;
        this.d = instant;
        this.e = bqhVar;
        this.f = z;
        this.g = z2;
        this.h = iBinder;
    }
}
