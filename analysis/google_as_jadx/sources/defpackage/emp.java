package defpackage;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.RemoteException;
import android.support.v7.widget.AppCompatCheckBox;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.text.style.URLSpan;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.TextView;
import com.google.android.apps.miphone.aiai.common.settings.service.ClearDataService;
import com.google.android.as.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: emp  reason: default package */
/* loaded from: classes.dex */
public final class emp implements abb {
    public final aaz a;
    public final emh b;
    public final abb c = new emo(this);
    public final Map d = new HashMap();
    public cu e;
    public RadioGroup f;
    private final CharSequence g;
    private final CharSequence h;

    public emp(aaz aazVar, CharSequence charSequence, CharSequence charSequence2, emh emhVar) {
        this.a = aazVar;
        this.g = charSequence;
        this.h = charSequence2;
        this.b = emhVar;
    }

    public final void a() {
        cu cuVar = this.e;
        if (cuVar == null) {
            return;
        }
        cuVar.dismiss();
    }

    public final void b(boolean z) {
        cu cuVar = this.e;
        if (cuVar == null) {
            return;
        }
        cuVar.a.j.setEnabled(z);
    }

    /* JADX WARN: Type inference failed for: r2v9, types: [android.text.Spanned, java.lang.CharSequence] */
    public final void c(Context context) {
        LinearLayout linearLayout;
        int i;
        if (this.e == null) {
            this.a.a(this.c);
            ct ctVar = new ct(context, 2132018533);
            ctVar.i(this.g);
            ctVar.j(R.layout.clear_data_dialog);
            ctVar.e(R.string.clear_data_ui_negative_button, new DialogInterface.OnClickListener() { // from class: emk
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    dialogInterface.cancel();
                }
            });
            ctVar.g(R.string.clear_data_ui_positive_button, new DialogInterface.OnClickListener() { // from class: eml
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    emh emhVar = emp.this.b;
                    emj emjVar = (emj) emhVar;
                    elk elkVar = emjVar.g;
                    if (elkVar != null) {
                        try {
                            hnd hndVar = ((emj) emhVar).j;
                            long epochMilli = hnd.K().toEpochMilli();
                            ArrayList arrayList = new ArrayList();
                            emp empVar = ((emj) emhVar).i;
                            if (empVar != null) {
                                for (ekc ekcVar : ((emj) emhVar).b) {
                                    CheckBox checkBox = (CheckBox) empVar.d.get(Integer.valueOf(ekcVar.a()));
                                    hgz.at(checkBox);
                                    if (!checkBox.isChecked()) {
                                        arrayList.add(Integer.valueOf(ekcVar.a()));
                                    }
                                }
                            }
                            int i3 = ((emj) emhVar).h;
                            if (i3 != 1) {
                                if (i3 != 2) {
                                    elkVar.e(0, mgb.ab(arrayList), ((emj) emhVar).e);
                                    return;
                                } else {
                                    elkVar.f(0, mgb.ab(arrayList), epochMilli - TimeUnit.HOURS.toMillis(1L), epochMilli, ((emj) emhVar).e);
                                    return;
                                }
                            }
                            elkVar.f(0, mgb.ab(arrayList), epochMilli - TimeUnit.DAYS.toMillis(1L), epochMilli, ((emj) emhVar).e);
                        } catch (RemoteException e) {
                            ((lpe) ((lpe) ((lpe) fkx.a.h()).i(e)).j("com/google/android/apps/miphone/aiai/common/settings/ui/ClearDataPresenterImpl", "onConfirm", (char) 166, "ClearDataPresenterImpl.java")).s("Could not clear data");
                            emp empVar2 = emjVar.i;
                            if (empVar2 != null) {
                                empVar2.a();
                            }
                        }
                    }
                }
            });
            cu b = ctVar.b();
            b.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: emm
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    emp empVar = emp.this;
                    empVar.e = null;
                    ((emj) empVar.b).d.run();
                }
            });
            b.show();
            TextView textView = (TextView) b.findViewById(R.id.message);
            if (textView != null) {
                textView.setText(this.h);
                ?? r2 = this.h;
                if ((r2 instanceof Spanned) && ((URLSpan[]) r2.getSpans(0, r2.length() - 1, URLSpan.class)).length > 0) {
                    textView.setMovementMethod(LinkMovementMethod.getInstance());
                }
            }
            RadioGroup radioGroup = (RadioGroup) b.findViewById(R.id.group);
            if (radioGroup != null) {
                radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: emn
                    @Override // android.widget.RadioGroup.OnCheckedChangeListener
                    public final void onCheckedChanged(RadioGroup radioGroup2, int i2) {
                        int i3;
                        if (i2 == R.id.last_day) {
                            i3 = 1;
                        } else if (i2 == R.id.last_hour) {
                            i3 = 2;
                        } else {
                            i3 = 0;
                        }
                        ((emj) emp.this.b).h = i3;
                    }
                });
                this.f = radioGroup;
            }
            this.e = b;
            emj emjVar = (emj) this.b;
            emjVar.i = this;
            int i2 = emjVar.h;
            RadioGroup radioGroup2 = this.f;
            if (radioGroup2 != null) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        i = R.id.all_time;
                    } else {
                        i = R.id.last_hour;
                    }
                } else {
                    i = R.id.last_day;
                }
                if (radioGroup2.getCheckedRadioButtonId() != i) {
                    radioGroup2.check(i);
                }
            }
            for (ekc ekcVar : emjVar.b) {
                int a = ekcVar.a();
                int b2 = ekcVar.b();
                cu cuVar = this.e;
                if (cuVar != null && (linearLayout = (LinearLayout) cuVar.findViewById(R.id.checkbox_container)) != null) {
                    AppCompatCheckBox appCompatCheckBox = (AppCompatCheckBox) this.e.getLayoutInflater().inflate(R.layout.opt_out_checkbox, (ViewGroup) linearLayout, false);
                    appCompatCheckBox.setText(b2);
                    linearLayout.addView(appCompatCheckBox);
                    this.d.put(Integer.valueOf(a), appCompatCheckBox);
                }
            }
            if (emjVar.g == null) {
                emp empVar = emjVar.i;
                if (empVar != null) {
                    empVar.b(false);
                }
                if (!emjVar.c.bindService(new Intent(emjVar.c, ClearDataService.class), emjVar.f, 1)) {
                    ((lpe) ((lpe) emj.a.g()).j("com/google/android/apps/miphone/aiai/common/settings/ui/ClearDataPresenterImpl", "bindClearDataService", 192, "ClearDataPresenterImpl.java")).s("Could not bind to clear data service");
                }
            }
        }
    }
}
