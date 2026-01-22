package defpackage;

import android.os.Bundle;
import androidx.preference.ListPreference;
/* compiled from: PG */
/* renamed from: adu  reason: default package */
/* loaded from: classes.dex */
public class adu extends aeg {
    int ae;
    private CharSequence[] af;
    private CharSequence[] ag;

    private final ListPreference aB() {
        return (ListPreference) aA();
    }

    @Override // defpackage.aeg
    protected final void aP(ct ctVar) {
        CharSequence[] charSequenceArr = this.af;
        int i = this.ae;
        adt adtVar = new adt(this);
        cp cpVar = ctVar.a;
        cpVar.n = charSequenceArr;
        cpVar.p = adtVar;
        cpVar.v = i;
        cpVar.u = true;
        ctVar.h(null, null);
    }

    @Override // defpackage.aeg
    public final void ax(boolean z) {
        int i;
        if (z && (i = this.ae) >= 0) {
            String charSequence = this.ag[i].toString();
            ListPreference aB = aB();
            if (aB.P(charSequence)) {
                aB.o(charSequence);
            }
        }
    }

    @Override // defpackage.aeg, defpackage.w, defpackage.ac
    public final void g(Bundle bundle) {
        super.g(bundle);
        if (bundle == null) {
            ListPreference aB = aB();
            if (aB.f != null && aB.g != null) {
                this.ae = aB.j(aB.h);
                this.af = aB.f;
                this.ag = aB.g;
                return;
            }
            throw new IllegalStateException("ListPreference requires an entries array and an entryValues array.");
        }
        this.ae = bundle.getInt("ListPreferenceDialogFragment.index", 0);
        this.af = bundle.getCharSequenceArray("ListPreferenceDialogFragment.entries");
        this.ag = bundle.getCharSequenceArray("ListPreferenceDialogFragment.entryValues");
    }

    @Override // defpackage.aeg, defpackage.w, defpackage.ac
    public final void j(Bundle bundle) {
        super.j(bundle);
        bundle.putInt("ListPreferenceDialogFragment.index", this.ae);
        bundle.putCharSequenceArray("ListPreferenceDialogFragment.entries", this.af);
        bundle.putCharSequenceArray("ListPreferenceDialogFragment.entryValues", this.ag);
    }
}
