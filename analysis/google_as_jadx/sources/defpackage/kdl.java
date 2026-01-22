package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.as.R;
/* compiled from: PG */
/* renamed from: kdl  reason: default package */
/* loaded from: classes.dex */
public final class kdl extends LinearLayout {
    public boolean[] a;
    public String b;
    public kdk c;

    public kdl(Context context) {
        super(context);
        setOrientation(1);
    }

    public final void a(mwl mwlVar, boolean[] zArr) {
        String str;
        if (zArr == null) {
            mvl mvlVar = mwlVar.c;
            if (mvlVar == null) {
                mvlVar = mvl.a;
            }
            this.a = new boolean[mvlVar.b.size()];
        } else {
            this.a = zArr;
        }
        mvl mvlVar2 = mwlVar.c;
        if (mvlVar2 == null) {
            mvlVar2 = mvl.a;
        }
        moo mooVar = mvlVar2.b;
        for (final int i = 0; i < mooVar.size(); i++) {
            int C = dor.C(((mvk) mooVar.get(i)).c);
            if (C != 0 && C == 4) {
                LayoutInflater.from(getContext()).inflate(R.layout.survey_question_multiple_select_other_option, (ViewGroup) this, true);
                LinearLayout linearLayout = (LinearLayout) getChildAt(i);
                final CheckBox checkBox = (CheckBox) linearLayout.findViewById(R.id.survey_multiple_select_checkbox);
                checkBox.setContentDescription(getResources().getString(R.string.survey_other_option_hint));
                checkBox.setChecked(this.a[i]);
                checkBox.setOnCheckedChangeListener(new kdj(this, i));
                checkBox.setTag("OtherPleaseSpecify");
                final EditText editText = (EditText) linearLayout.findViewById(R.id.survey_other_option);
                kgj.j(editText, (TextView) linearLayout.findViewById(R.id.tv_survey_other_option_pii_info));
                final View findViewById = linearLayout.findViewById(R.id.survey_other_option_background);
                findViewById.setOnTouchListener(new View.OnTouchListener() { // from class: kdg
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view, MotionEvent motionEvent) {
                        if (motionEvent.getAction() == 1) {
                            if (motionEvent.getX() >= 0.0f) {
                                CheckBox checkBox2 = checkBox;
                                if (motionEvent.getX() < checkBox2.getWidth() && motionEvent.getY() >= 0.0f) {
                                    if (motionEvent.getY() < findViewById.getHeight()) {
                                        checkBox2.performClick();
                                        return false;
                                    }
                                }
                            }
                            EditText editText2 = editText;
                            editText2.requestFocus();
                            kcu.i(editText2);
                            return false;
                        }
                        return false;
                    }
                });
                editText.addTextChangedListener(new kdi(this, i, checkBox));
                editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: kdh
                    @Override // android.view.View.OnFocusChangeListener
                    public final void onFocusChange(View view, boolean z) {
                        kdl kdlVar = kdl.this;
                        EditText editText2 = editText;
                        if (z) {
                            CheckBox checkBox2 = checkBox;
                            kdlVar.a[i] = true;
                            checkBox2.setChecked(true);
                            editText2.setHintTextColor(kdlVar.getContext().getColor(R.color.survey_hint_text_color));
                            kdlVar.c.a(new icq(kdlVar.b, kdlVar.a));
                            return;
                        }
                        editText2.setHintTextColor(kdlVar.getContext().getColor(R.color.survey_hint_text_unfocused_color));
                    }
                });
                kgj kgjVar = kcr.c;
                getContext();
                editText.setFocusable(false);
                editText.postDelayed(new Runnable() { // from class: kdf
                    @Override // java.lang.Runnable
                    public final void run() {
                        EditText editText2 = editText;
                        editText2.setFocusable(true);
                        editText2.setFocusableInTouchMode(true);
                    }
                }, 500L);
            } else {
                boolean z = this.a[i];
                int C2 = dor.C(((mvk) mooVar.get(i)).c);
                if (C2 == 0) {
                    C2 = 1;
                }
                if (C2 == 5) {
                    str = "NoneOfTheAbove";
                } else {
                    str = null;
                }
                String str2 = ((mvk) mooVar.get(i)).e;
                LayoutInflater.from(getContext()).inflate(R.layout.survey_question_multiple_select_item, (ViewGroup) this, true);
                FrameLayout frameLayout = (FrameLayout) getChildAt(i);
                final CheckBox checkBox2 = (CheckBox) frameLayout.findViewById(R.id.survey_multiple_select_checkbox);
                checkBox2.setText(str2);
                checkBox2.setContentDescription(str2);
                checkBox2.setChecked(z);
                checkBox2.setOnCheckedChangeListener(new kdj(this, i));
                frameLayout.setOnClickListener(new View.OnClickListener() { // from class: kde
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        checkBox2.performClick();
                    }
                });
                if (str != null) {
                    checkBox2.setTag(str);
                }
            }
        }
    }
}
