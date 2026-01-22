package defpackage;

import android.os.Bundle;
import android.os.LocaleList;
/* compiled from: PG */
/* renamed from: bpx  reason: default package */
/* loaded from: classes.dex */
public final class bpx {
    public final CharSequence a;
    public final bpj b;
    public final LocaleList c;
    public final Object d;
    public final Bundle e;
    private final String f;

    public bpx() {
        throw null;
    }

    public static bpw a() {
        bpw bpwVar = new bpw();
        bpwVar.e = (byte) 1;
        bpwVar.b(Bundle.EMPTY);
        return bpwVar;
    }

    public static bpx b(CharSequence charSequence, bpj bpjVar) {
        return c(charSequence, bpjVar, Bundle.EMPTY);
    }

    public static bpx c(CharSequence charSequence, bpj bpjVar, Bundle bundle) {
        bpw a = a();
        a.b = LocaleList.getAdjustedDefault();
        a.c(charSequence);
        a.a = bpjVar;
        a.b(bundle);
        return a.a();
    }

    public final boolean equals(Object obj) {
        bpj bpjVar;
        LocaleList localeList;
        String str;
        Object obj2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof bpx) {
            bpx bpxVar = (bpx) obj;
            if (this.a.equals(bpxVar.a) && ((bpjVar = this.b) != null ? bpjVar.equals(bpxVar.b) : bpxVar.b == null) && ((localeList = this.c) != null ? localeList.equals(bpxVar.c) : bpxVar.c == null) && ((str = this.f) != null ? str.equals(bpxVar.f) : bpxVar.f == null) && ((obj2 = this.d) != null ? obj2.equals(bpxVar.d) : bpxVar.d == null) && this.e.equals(bpxVar.e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4 = this.a.hashCode() ^ 1000003;
        bpj bpjVar = this.b;
        int i = 0;
        if (bpjVar == null) {
            hashCode = 0;
        } else {
            hashCode = bpjVar.hashCode();
        }
        int i2 = ((hashCode4 * 1000003) ^ hashCode) * 1000003;
        LocaleList localeList = this.c;
        if (localeList == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = localeList.hashCode();
        }
        int i3 = (i2 ^ hashCode2) * 1000003;
        String str = this.f;
        if (str == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str.hashCode();
        }
        int i4 = (i3 ^ hashCode3) * 1000003;
        Object obj = this.d;
        if (obj != null) {
            i = obj.hashCode();
        }
        return ((this.e.hashCode() ^ ((i4 ^ i) * 1000003)) * 1000003) ^ 1237;
    }

    public final String toString() {
        Bundle bundle = this.e;
        Object obj = this.d;
        LocaleList localeList = this.c;
        bpj bpjVar = this.b;
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(bpjVar);
        String valueOf3 = String.valueOf(localeList);
        String valueOf4 = String.valueOf(obj);
        String valueOf5 = String.valueOf(bundle);
        return "AiaiTextLinksRequest{text=" + valueOf + ", entityConfig=" + valueOf2 + ", defaultLocales=" + valueOf3 + ", callingPackageName=" + this.f + ", systemRepresentation=" + valueOf4 + ", extras=" + valueOf5 + ", returnHiddenEntities=false}";
    }

    public bpx(CharSequence charSequence, bpj bpjVar, LocaleList localeList, String str, Object obj, Bundle bundle) {
        this.a = charSequence;
        this.b = bpjVar;
        this.c = localeList;
        this.f = str;
        this.d = obj;
        this.e = bundle;
    }
}
