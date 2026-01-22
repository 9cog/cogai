package com.google.android.apps.miphone.aiai.captions.settingsui.settingsfragments.typingimpl;

import android.os.Bundle;
import android.support.v7.widget.RecyclerView;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import com.google.android.apps.miphone.aiai.captions.settingsui.settingsfragments.typingimpl.TtsVoicesSelectionActivity;
import com.google.android.as.R;
import j$.util.Collection;
import j$.util.Comparator;
import j$.util.function.Function$CC;
import java.util.Locale;
import java.util.function.Function;
import java.util.function.IntFunction;
/* compiled from: PG */
/* loaded from: classes.dex */
public class TtsVoicesSelectionActivity extends daw {
    private static final lph v = flc.a;
    public acg q;
    public cnt r;
    public dbv s;
    public dbk t;
    public dax u;
    private Spinner w;

    public final void g() {
        lgy lgyVar = (lgy) this.s.d.a();
        Locale locale = (Locale) this.s.b.a();
        lhz lhzVar = (lhz) this.s.c.a();
        if (lgyVar != null && locale != null && lhzVar != null) {
            dbk dbkVar = this.t;
            dbkVar.a = lgq.C(Comparator.CC.comparing(new Function() { // from class: dbh
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo39andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return clu.b((Locale) obj);
                }

                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            }), lhzVar);
            dbkVar.clear();
            dbkVar.addAll((String[]) Collection.EL.stream(dbkVar.a).map(new Function() { // from class: dbh
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo39andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return clu.b((Locale) obj);
                }

                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            }).toArray(new IntFunction() { // from class: dbi
                @Override // java.util.function.IntFunction
                public final Object apply(int i) {
                    int i2 = dbk.b;
                    return new String[i];
                }
            }));
            dbkVar.notifyDataSetChanged();
            this.w.setSelection(this.t.a.indexOf(locale));
            dbv dbvVar = this.s;
            if (dbvVar.m == null) {
                dbvVar.m = locale;
            }
            this.u.v();
        }
    }

    @Override // defpackage.daw, defpackage.bin, defpackage.ah, defpackage.ni, defpackage.ch, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((lpe) ((lpe) v.e()).j("com/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesSelectionActivity", "onCreate", 84, "TtsVoicesSelectionActivity.java")).s("TtsVoicesSelectionActivity::onCreate");
        setTheme(2132018565);
        setContentView(R.layout.activity_typing_voices_selection);
        dbv dbvVar = (dbv) new acj(this, this.q).a(dbv.class);
        this.s = dbvVar;
        dbvVar.c.d(this, new abm(this) { // from class: dbf
            public final /* synthetic */ TtsVoicesSelectionActivity a;

            {
                this.a = this;
            }

            @Override // defpackage.abm
            public final void a(Object obj) {
                int i = r2;
                if (i != 0) {
                    if (i != 1) {
                        lgy lgyVar = (lgy) obj;
                        this.a.g();
                        return;
                    }
                    lhz lhzVar = (lhz) obj;
                    this.a.g();
                    return;
                }
                Locale locale = (Locale) obj;
                this.a.g();
            }
        });
        this.s.b.d(this, new abm(this) { // from class: dbf
            public final /* synthetic */ TtsVoicesSelectionActivity a;

            {
                this.a = this;
            }

            @Override // defpackage.abm
            public final void a(Object obj) {
                int i = r2;
                if (i != 0) {
                    if (i != 1) {
                        lgy lgyVar = (lgy) obj;
                        this.a.g();
                        return;
                    }
                    lhz lhzVar = (lhz) obj;
                    this.a.g();
                    return;
                }
                Locale locale = (Locale) obj;
                this.a.g();
            }
        });
        this.s.d.d(this, new abm(this) { // from class: dbf
            public final /* synthetic */ TtsVoicesSelectionActivity a;

            {
                this.a = this;
            }

            @Override // defpackage.abm
            public final void a(Object obj) {
                int i = r2;
                if (i != 0) {
                    if (i != 1) {
                        lgy lgyVar = (lgy) obj;
                        this.a.g();
                        return;
                    }
                    lhz lhzVar = (lhz) obj;
                    this.a.g();
                    return;
                }
                Locale locale = (Locale) obj;
                this.a.g();
            }
        });
        this.u = new dax(this, this.s, this.r);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.voices_recycler_view);
        recyclerView.U(this.u);
        recyclerView.as(new iz(this));
        this.t = new dbk(this);
        Spinner spinner = (Spinner) findViewById(R.id.typing_voice_language_selector_spinner);
        this.w = spinner;
        spinner.setAdapter((SpinnerAdapter) this.t);
        this.w.setOnItemSelectedListener(new dbg(this));
        this.w.setLongClickable(false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.ah, android.app.Activity
    public final void onStart() {
        ws.w(this, "com.google.android.apps.miphone.aiai.captions.SETTINGS_ACTIVITY_STARTED");
        super.onStart();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.ah, android.app.Activity
    public final void onStop() {
        ws.w(this, "com.google.android.apps.miphone.aiai.captions.SETTINGS_ACTIVITY_STOPPED");
        super.onStop();
    }
}
