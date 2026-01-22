package defpackage;

import android.os.Bundle;
import androidx.preference.MultiSelectListPreference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
/* compiled from: PG */
/* renamed from: ady  reason: default package */
/* loaded from: classes.dex */
public final class ady extends aeg {
    final Set ae = new HashSet();
    boolean af;
    CharSequence[] ag;
    CharSequence[] ah;

    private final MultiSelectListPreference aB() {
        return (MultiSelectListPreference) aA();
    }

    @Override // defpackage.aeg
    protected final void aP(ct ctVar) {
        int length = this.ah.length;
        boolean[] zArr = new boolean[length];
        for (int i = 0; i < length; i++) {
            zArr[i] = this.ae.contains(this.ah[i].toString());
        }
        CharSequence[] charSequenceArr = this.ag;
        adx adxVar = new adx(this);
        cp cpVar = ctVar.a;
        cpVar.n = charSequenceArr;
        cpVar.w = adxVar;
        cpVar.s = zArr;
        cpVar.t = true;
    }

    @Override // defpackage.aeg
    public final void ax(boolean z) {
        if (z && this.af) {
            MultiSelectListPreference aB = aB();
            if (aB.P(this.ae)) {
                aB.j(this.ae);
            }
        }
        this.af = false;
    }

    @Override // defpackage.aeg, defpackage.w, defpackage.ac
    public final void g(Bundle bundle) {
        super.g(bundle);
        if (bundle == null) {
            MultiSelectListPreference aB = aB();
            if (aB.f != null && aB.g != null) {
                this.ae.clear();
                this.ae.addAll(aB.h);
                this.af = false;
                this.ag = aB.f;
                this.ah = aB.g;
                return;
            }
            throw new IllegalStateException("MultiSelectListPreference requires an entries array and an entryValues array.");
        }
        this.ae.clear();
        this.ae.addAll(bundle.getStringArrayList("MultiSelectListPreferenceDialogFragmentCompat.values"));
        this.af = bundle.getBoolean("MultiSelectListPreferenceDialogFragmentCompat.changed", false);
        this.ag = bundle.getCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entries");
        this.ah = bundle.getCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entryValues");
    }

    @Override // defpackage.aeg, defpackage.w, defpackage.ac
    public final void j(Bundle bundle) {
        super.j(bundle);
        bundle.putStringArrayList("MultiSelectListPreferenceDialogFragmentCompat.values", new ArrayList<>(this.ae));
        bundle.putBoolean("MultiSelectListPreferenceDialogFragmentCompat.changed", this.af);
        bundle.putCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entries", this.ag);
        bundle.putCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entryValues", this.ah);
    }
}
