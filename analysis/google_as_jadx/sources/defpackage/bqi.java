package defpackage;

import android.view.autofill.AutofillId;
/* compiled from: PG */
/* renamed from: bqi  reason: default package */
/* loaded from: classes.dex */
public class bqi {
    public final AutofillId a;

    public bqi() {
        throw null;
    }

    public static bqi a(AutofillId autofillId) {
        if (autofillId == null) {
            return null;
        }
        return new bqm(autofillId);
    }

    public String b() {
        throw null;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bqi) {
            return this.a.equals(((bqi) obj).a);
        }
        return false;
    }

    public int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return b();
    }

    public bqi(AutofillId autofillId) {
        if (autofillId == null) {
            throw new NullPointerException("Null asAutofillId");
        }
        this.a = autofillId;
    }
}
