package defpackage;

import android.os.Bundle;
import android.os.LocaleList;
import android.view.textclassifier.TextClassificationContext;
/* compiled from: PG */
/* renamed from: bqa  reason: default package */
/* loaded from: classes.dex */
public final class bqa {
    public final CharSequence a;
    public final int b;
    public final int c;
    public final LocaleList d;
    public final String e;
    public final Boolean f;
    public final Object g;
    public final Bundle h;
    public final boolean i;
    public final TextClassificationContext j;

    public bqa() {
        throw null;
    }

    public static bpz a() {
        bpz bpzVar = new bpz();
        bpzVar.c(false);
        Bundle bundle = Bundle.EMPTY;
        if (bundle != null) {
            bpzVar.e = bundle;
            return bpzVar;
        }
        throw new NullPointerException("Null extras");
    }

    public final boolean equals(Object obj) {
        LocaleList localeList;
        String str;
        Boolean bool;
        Object obj2;
        TextClassificationContext textClassificationContext;
        if (obj == this) {
            return true;
        }
        if (obj instanceof bqa) {
            bqa bqaVar = (bqa) obj;
            if (this.a.equals(bqaVar.a) && this.b == bqaVar.b && this.c == bqaVar.c && ((localeList = this.d) != null ? localeList.equals(bqaVar.d) : bqaVar.d == null) && ((str = this.e) != null ? str.equals(bqaVar.e) : bqaVar.e == null) && ((bool = this.f) != null ? bool.equals(bqaVar.f) : bqaVar.f == null) && ((obj2 = this.g) != null ? obj2.equals(bqaVar.g) : bqaVar.g == null) && this.h.equals(bqaVar.h) && this.i == bqaVar.i && ((textClassificationContext = this.j) != null ? textClassificationContext.equals(bqaVar.j) : bqaVar.j == null)) {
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
        int i;
        int hashCode5 = this.a.hashCode() ^ 1000003;
        LocaleList localeList = this.d;
        int i2 = 0;
        if (localeList == null) {
            hashCode = 0;
        } else {
            hashCode = localeList.hashCode();
        }
        int i3 = ((((((hashCode5 * 1000003) ^ this.b) * 1000003) ^ this.c) * 1000003) ^ hashCode) * 1000003;
        String str = this.e;
        if (str == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str.hashCode();
        }
        int i4 = (i3 ^ hashCode2) * 1000003;
        Boolean bool = this.f;
        if (bool == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = bool.hashCode();
        }
        int i5 = (i4 ^ hashCode3) * 1000003;
        Object obj = this.g;
        if (obj == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = obj.hashCode();
        }
        int hashCode6 = (((i5 ^ hashCode4) * 1000003) ^ this.h.hashCode()) * 1000003;
        if (true != this.i) {
            i = 1237;
        } else {
            i = 1231;
        }
        int i6 = (hashCode6 ^ i) * 1000003;
        TextClassificationContext textClassificationContext = this.j;
        if (textClassificationContext != null) {
            i2 = textClassificationContext.hashCode();
        }
        return i6 ^ i2;
    }

    public final String toString() {
        TextClassificationContext textClassificationContext = this.j;
        Bundle bundle = this.h;
        Object obj = this.g;
        LocaleList localeList = this.d;
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(localeList);
        String valueOf3 = String.valueOf(obj);
        String valueOf4 = String.valueOf(bundle);
        String valueOf5 = String.valueOf(textClassificationContext);
        return "AiaiTextSelectionRequest{text=" + valueOf + ", startIndex=" + this.b + ", endIndex=" + this.c + ", defaultLocales=" + valueOf2 + ", callingPackageName=" + this.e + ", includeTextClassification=" + this.f + ", systemRepresentation=" + valueOf3 + ", extras=" + valueOf4 + ", returnHiddenEntities=" + this.i + ", textClassificationContext=" + valueOf5 + "}";
    }

    public bqa(CharSequence charSequence, int i, int i2, LocaleList localeList, String str, Boolean bool, Object obj, Bundle bundle, boolean z, TextClassificationContext textClassificationContext) {
        this.a = charSequence;
        this.b = i;
        this.c = i2;
        this.d = localeList;
        this.e = str;
        this.f = bool;
        this.g = obj;
        this.h = bundle;
        this.i = z;
        this.j = textClassificationContext;
    }
}
