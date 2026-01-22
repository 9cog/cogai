package androidx.preference;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import com.google.android.as.R;
/* compiled from: PG */
/* loaded from: classes.dex */
public class DropDownPreference extends ListPreference {
    private final Context C;
    private final ArrayAdapter D;
    private Spinner E;
    private final AdapterView.OnItemSelectedListener F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DropDownPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.dropdownPreferenceStyle, 0);
        this.F = new adj(this);
        this.C = context;
        ArrayAdapter arrayAdapter = new ArrayAdapter(context, 17367049);
        this.D = arrayAdapter;
        arrayAdapter.clear();
        CharSequence[] charSequenceArr = ((ListPreference) this).f;
        if (charSequenceArr != null) {
            for (CharSequence charSequence : charSequenceArr) {
                this.D.add(charSequence.toString());
            }
        }
    }

    @Override // androidx.preference.Preference
    public final void a(afc afcVar) {
        Spinner spinner = (Spinner) afcVar.a.findViewById(R.id.spinner);
        this.E = spinner;
        spinner.setAdapter((SpinnerAdapter) this.D);
        this.E.setOnItemSelectedListener(this.F);
        Spinner spinner2 = this.E;
        String str = ((ListPreference) this).h;
        CharSequence[] charSequenceArr = ((ListPreference) this).g;
        int i = -1;
        if (str != null && charSequenceArr != null) {
            int length = charSequenceArr.length - 1;
            while (true) {
                if (length < 0) {
                    break;
                } else if (TextUtils.equals(charSequenceArr[length].toString(), str)) {
                    i = length;
                    break;
                } else {
                    length--;
                }
            }
        }
        spinner2.setSelection(i);
        super.a(afcVar);
    }

    @Override // androidx.preference.DialogPreference, androidx.preference.Preference
    protected final void d() {
        this.E.performClick();
    }

    @Override // androidx.preference.Preference
    public final void e() {
        super.e();
        ArrayAdapter arrayAdapter = this.D;
        if (arrayAdapter != null) {
            arrayAdapter.notifyDataSetChanged();
        }
    }
}
