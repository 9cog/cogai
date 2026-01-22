package defpackage;

import android.util.Log;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import com.google.android.as.R;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: kdj  reason: default package */
/* loaded from: classes.dex */
public final class kdj implements CompoundButton.OnCheckedChangeListener {
    final /* synthetic */ kdl a;
    private final int b;

    public kdj(kdl kdlVar, int i) {
        this.a = kdlVar;
        this.b = i;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        CheckBox checkBox;
        int i = 0;
        if ("NoneOfTheAbove".equals(compoundButton.getTag())) {
            kdl kdlVar = this.a;
            kdlVar.a[this.b] = z;
            if (z) {
                if (kdlVar.getChildCount() != this.a.a.length + 1) {
                    Log.e("SurveyMultipleSelectView", "Number of children (checkboxes) contained in the answers container was not equal to the number of possible responses including \"None of the Above\". Note this is not expected to happen in prod.");
                }
                for (int i2 = 0; i2 < this.a.getChildCount(); i2++) {
                    CheckBox checkBox2 = (CheckBox) this.a.getChildAt(i2).findViewById(R.id.survey_multiple_select_checkbox);
                    if (!"NoneOfTheAbove".equals(checkBox2.getTag())) {
                        checkBox2.setChecked(false);
                    }
                }
            }
        } else if ("OtherPleaseSpecify".equals(compoundButton.getTag())) {
            this.a.a[this.b] = z;
            if (z) {
                while (true) {
                    if (i >= this.a.getChildCount()) {
                        break;
                    }
                    EditText editText = (EditText) this.a.getChildAt(i).findViewById(R.id.survey_other_option);
                    if (editText != null) {
                        editText.requestFocus();
                        break;
                    }
                    i++;
                }
            }
        } else {
            kdl kdlVar2 = this.a;
            kdlVar2.a[this.b] = z;
            if (z && (checkBox = (CheckBox) kdlVar2.findViewWithTag("NoneOfTheAbove")) != null) {
                checkBox.setChecked(false);
            }
        }
        kdl kdlVar3 = this.a;
        kdlVar3.c.a(new icq(kdlVar3.b, kdlVar3.a));
    }
}
