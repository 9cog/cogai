package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.as.R;
/* compiled from: PG */
/* renamed from: kdt  reason: default package */
/* loaded from: classes.dex */
public final class kdt extends LinearLayout {
    public kds a;

    public kdt(Context context) {
        super(context);
        setOrientation(1);
        LayoutInflater.from(context).inflate(R.layout.survey_question_open_text_item, (ViewGroup) this, true);
    }

    public final void a(mwm mwmVar) {
        EditText editText = (EditText) findViewById(R.id.survey_open_text);
        kgj.j(editText, (TextView) findViewById(R.id.survey_open_text_personal_info));
        editText.setSingleLine(false);
        if (!mwmVar.b.isEmpty()) {
            editText.setHint(mwmVar.b);
        }
        if (!kcu.k(getContext())) {
            editText.requestFocus();
        }
        editText.addTextChangedListener(new kdr(this));
    }
}
