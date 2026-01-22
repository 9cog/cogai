package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.as.R;
import java.util.List;
/* compiled from: PG */
/* renamed from: kff  reason: default package */
/* loaded from: classes.dex */
public final class kff extends LinearLayout {
    public static final /* synthetic */ int b = 0;
    private static final lgy c;
    public kfe a;

    static {
        Integer valueOf = Integer.valueOf((int) R.drawable.quantum_ic_sentiment_very_satisfied_grey600_36);
        Integer valueOf2 = Integer.valueOf((int) R.drawable.quantum_ic_sentiment_satisfied_grey600_36);
        Integer valueOf3 = Integer.valueOf((int) R.drawable.quantum_ic_sentiment_neutral_grey600_36);
        Integer valueOf4 = Integer.valueOf((int) R.drawable.quantum_ic_sentiment_dissatisfied_grey600_36);
        Integer valueOf5 = Integer.valueOf((int) R.drawable.quantum_ic_sentiment_very_dissatisfied_grey600_36);
        hgz.Q(0, valueOf);
        hgz.Q(1, valueOf2);
        hgz.Q(2, valueOf3);
        hgz.Q(3, valueOf4);
        hgz.Q(4, valueOf5);
        c = lmh.a(5, new Object[]{0, valueOf, 1, valueOf2, 2, valueOf3, 3, valueOf4, 4, valueOf5});
    }

    public kff(Context context) {
        super(context);
        setOrientation(1);
    }

    public final void a(mxd mxdVar) {
        int C;
        boolean z;
        int i;
        mvl mvlVar = mxdVar.c;
        if (mvlVar == null) {
            mvlVar = mvl.a;
        }
        final View[] viewArr = new View[mvlVar.b.size()];
        mvl mvlVar2 = mxdVar.c;
        if (mvlVar2 == null) {
            mvlVar2 = mvl.a;
        }
        final moo mooVar = mvlVar2.b;
        int i2 = mxdVar.d;
        int C2 = dor.C(i2);
        final int i3 = 0;
        if (((C2 == 0 || C2 != 4) && ((C = dor.C(i2)) == 0 || C != 5)) || mooVar.size() != 5) {
            z = false;
        } else {
            z = true;
        }
        while (i3 < mooVar.size()) {
            int i4 = i3 + 1;
            int C3 = dor.C(((mvk) mooVar.get(i3)).c);
            if (C3 != 0 && C3 == 4) {
                LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(getContext()).inflate(R.layout.survey_question_single_select_other_entry, (ViewGroup) this, true);
                final EditText editText = (EditText) linearLayout.findViewById(R.id.survey_other_option);
                kgj.j(editText, (TextView) linearLayout.findViewById(R.id.survey_other_option_personal_info));
                linearLayout.findViewById(R.id.survey_other_option_background).setOnClickListener(new View.OnClickListener() { // from class: kfa
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i5 = kff.b;
                        EditText editText2 = editText;
                        editText2.requestFocus();
                        kcu.i(editText2);
                        view.scrollTo(0, view.getBottom());
                    }
                });
                editText.addTextChangedListener(new kfd(this, mooVar, i3));
                editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: kfb
                    @Override // android.view.View.OnFocusChangeListener
                    public final void onFocusChange(View view, boolean z2) {
                        kff kffVar = kff.this;
                        EditText editText2 = editText;
                        if (z2) {
                            int i5 = i3;
                            List list = mooVar;
                            editText2.setHintTextColor(kffVar.getContext().getColor(R.color.survey_hint_text_color));
                            kffVar.a.a(new oa(4, "", ((mvk) list.get(i5)).d));
                            return;
                        }
                        editText2.setHintTextColor(kffVar.getContext().getColor(R.color.survey_hint_text_unfocused_color));
                    }
                });
                viewArr[i3] = editText;
            } else {
                LayoutInflater.from(getContext()).inflate(R.layout.survey_question_single_select_item, (ViewGroup) this, true);
                View childAt = getChildAt(getChildCount() - 1);
                viewArr[i3] = childAt;
                TextView textView = (TextView) childAt.findViewById(R.id.survey_multiple_choice_text);
                textView.setText(((mvk) mooVar.get(i3)).e);
                textView.setContentDescription(((mvk) mooVar.get(i3)).e);
                ImageView imageView = (ImageView) viewArr[i3].findViewById(R.id.survey_multiple_choice_icon);
                if (z) {
                    int C4 = dor.C(mxdVar.d);
                    if (C4 != 0 && C4 == 5) {
                        i = ((lmh) c).c - i4;
                    } else {
                        i = i3;
                    }
                    imageView.setImageDrawable(kgj.k(a.T(getContext(), ((Integer) c.get(Integer.valueOf(i))).intValue()), getContext(), getContext().getColor(R.color.survey_grey_icon_color)));
                } else {
                    imageView.setVisibility(8);
                }
                viewArr[i3].setOnClickListener(new View.OnClickListener() { // from class: kez
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i5 = 0;
                        while (true) {
                            View[] viewArr2 = viewArr;
                            if (i5 < viewArr2.length) {
                                View view2 = viewArr2[i5];
                                view2.setOnClickListener(null);
                                view2.setClickable(false);
                                i5++;
                            } else {
                                final int i6 = i3;
                                final List list = mooVar;
                                final kff kffVar = kff.this;
                                view.postOnAnimationDelayed(new Runnable() { // from class: kfc
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        List list2 = list;
                                        int i7 = i6;
                                        kff.this.a.a(new oa(3, ((mvk) list2.get(i7)).e, ((mvk) list2.get(i7)).d));
                                        long j = kcu.a;
                                    }
                                }, 200L);
                                return;
                            }
                        }
                    }
                });
            }
            i3 = i4;
        }
    }
}
