package defpackage;

import android.os.Bundle;
import android.os.LocaleList;
import j$.time.ZonedDateTime;
/* compiled from: PG */
/* renamed from: bpn  reason: default package */
/* loaded from: classes.dex */
public final class bpn {
    public final CharSequence a;
    public final int b;
    public final int c;
    public final LocaleList d;
    public final ZonedDateTime e;
    public final Object f;
    public final Bundle g;
    private final String h;
    private final String i;

    public bpn() {
        throw null;
    }

    public static bpm a() {
        bpm bpmVar = new bpm();
        bpmVar.c(Bundle.EMPTY);
        return bpmVar;
    }

    public final boolean equals(Object obj) {
        LocaleList localeList;
        ZonedDateTime zonedDateTime;
        String str;
        Object obj2;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof bpn) {
            bpn bpnVar = (bpn) obj;
            if (this.a.equals(bpnVar.a) && this.b == bpnVar.b && this.c == bpnVar.c && ((localeList = this.d) != null ? localeList.equals(bpnVar.d) : bpnVar.d == null) && ((zonedDateTime = this.e) != null ? zonedDateTime.equals(bpnVar.e) : bpnVar.e == null) && ((str = this.h) != null ? str.equals(bpnVar.h) : bpnVar.h == null) && ((obj2 = this.f) != null ? obj2.equals(bpnVar.f) : bpnVar.f == null) && this.g.equals(bpnVar.g) && ((str2 = this.i) != null ? str2.equals(bpnVar.i) : bpnVar.i == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5 = this.a.hashCode() ^ 1000003;
        LocaleList localeList = this.d;
        int i = 0;
        if (localeList == null) {
            hashCode = 0;
        } else {
            hashCode = localeList.hashCode();
        }
        int i2 = ((((((hashCode5 * 1000003) ^ this.b) * 1000003) ^ this.c) * 1000003) ^ hashCode) * 1000003;
        ZonedDateTime zonedDateTime = this.e;
        if (zonedDateTime == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = zonedDateTime.hashCode();
        }
        int i3 = (i2 ^ hashCode2) * 1000003;
        String str = this.h;
        if (str == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str.hashCode();
        }
        int i4 = (i3 ^ hashCode3) * 1000003;
        Object obj = this.f;
        if (obj == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = obj.hashCode();
        }
        int hashCode6 = (((i4 ^ hashCode4) * 1000003) ^ this.g.hashCode()) * 1000003;
        String str2 = this.i;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode6 ^ i;
    }

    public final String toString() {
        Bundle bundle = this.g;
        Object obj = this.f;
        ZonedDateTime zonedDateTime = this.e;
        LocaleList localeList = this.d;
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(localeList);
        String valueOf3 = String.valueOf(zonedDateTime);
        String valueOf4 = String.valueOf(obj);
        String valueOf5 = String.valueOf(bundle);
        return "AiaiTextClassificationRequest{text=" + valueOf + ", startIndex=" + this.b + ", endIndex=" + this.c + ", defaultLocales=" + valueOf2 + ", referenceTime=" + valueOf3 + ", callingPackageName=" + this.h + ", systemRepresentation=" + valueOf4 + ", extras=" + valueOf5 + ", sessionId=" + this.i + "}";
    }

    public bpn(CharSequence charSequence, int i, int i2, LocaleList localeList, ZonedDateTime zonedDateTime, String str, Object obj, Bundle bundle, String str2) {
        this.a = charSequence;
        this.b = i;
        this.c = i2;
        this.d = localeList;
        this.e = zonedDateTime;
        this.h = str;
        this.f = obj;
        this.g = bundle;
        this.i = str2;
    }
}
