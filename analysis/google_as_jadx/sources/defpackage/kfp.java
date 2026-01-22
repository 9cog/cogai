package defpackage;

import android.os.Bundle;
/* compiled from: PG */
/* renamed from: kfp  reason: default package */
/* loaded from: classes.dex */
public final class kfp {
    public final mwn a;
    public final kbo b;
    public final boolean c;
    public final Integer d;
    public final String e;
    public final mxc f;
    public final int g;
    public final Integer h;
    public final kbd i;
    public final boolean j;
    public final boolean k;
    public final kbt l;
    public final Bundle m;

    public kfp() {
        throw null;
    }

    public final boolean equals(Object obj) {
        Integer num;
        Integer num2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof kfp) {
            kfp kfpVar = (kfp) obj;
            if (this.a.equals(kfpVar.a) && this.b.equals(kfpVar.b) && this.c == kfpVar.c && ((num = this.d) != null ? num.equals(kfpVar.d) : kfpVar.d == null) && this.e.equals(kfpVar.e) && this.f.equals(kfpVar.f) && this.g == kfpVar.g && ((num2 = this.h) != null ? num2.equals(kfpVar.h) : kfpVar.h == null) && this.i.equals(kfpVar.i) && this.j == kfpVar.j && this.k == kfpVar.k && this.l.equals(kfpVar.l) && this.m.equals(kfpVar.m)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i;
        int i2;
        int hashCode2 = ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
        Integer num = this.d;
        int i3 = 0;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        int i4 = 1231;
        if (true != this.c) {
            i = 1237;
        } else {
            i = 1231;
        }
        int hashCode3 = ((((((((((((hashCode2 * 1000003) ^ i) * 1000003) ^ 1237) * 1000003) ^ hashCode) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f.hashCode()) * 1000003) ^ this.g) * 1000003;
        Integer num2 = this.h;
        if (num2 != null) {
            i3 = num2.hashCode();
        }
        int hashCode4 = (((hashCode3 ^ i3) * 1000003) ^ this.i.hashCode()) * 1000003;
        if (true != this.j) {
            i2 = 1237;
        } else {
            i2 = 1231;
        }
        int i5 = (hashCode4 ^ i2) * 1000003;
        if (true != this.k) {
            i4 = 1237;
        }
        return this.m.hashCode() ^ ((((i5 ^ i4) * 1000003) ^ this.l.hashCode()) * 1000003);
    }

    public final String toString() {
        Bundle bundle = this.m;
        kbt kbtVar = this.l;
        kbd kbdVar = this.i;
        mxc mxcVar = this.f;
        kbo kboVar = this.b;
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(kboVar);
        String valueOf3 = String.valueOf(mxcVar);
        String valueOf4 = String.valueOf(kbdVar);
        String valueOf5 = String.valueOf(kbtVar);
        String valueOf6 = String.valueOf(bundle);
        return "SurveyQuestionsContainerViewArgs{surveyPayload=" + valueOf + ", answer=" + valueOf2 + ", isSubmitting=" + this.c + ", ignoreFirstQuestion=false, logoResId=" + this.d + ", triggerId=" + this.e + ", surveySession=" + valueOf3 + ", startingQuestionIndex=" + this.g + ", currentItem=" + this.h + ", surveyCompletionStyle=" + valueOf4 + ", hideCloseButton=" + this.j + ", keepNextButtonForLastQuestion=" + this.k + ", surveyStyle=" + valueOf5 + ", singleSelectOrdinalAnswerMappings=" + valueOf6 + "}";
    }

    public kfp(mwn mwnVar, kbo kboVar, boolean z, Integer num, String str, mxc mxcVar, int i, Integer num2, kbd kbdVar, boolean z2, boolean z3, kbt kbtVar, Bundle bundle) {
        this.a = mwnVar;
        this.b = kboVar;
        this.c = z;
        this.d = num;
        this.e = str;
        this.f = mxcVar;
        this.g = i;
        this.h = num2;
        this.i = kbdVar;
        this.j = z2;
        this.k = z3;
        this.l = kbtVar;
        this.m = bundle;
    }
}
