package com.google.android.apps.miphone.aiai.common.survey.impl;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.as.R;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class SurveyActivity extends epq {
    public ept q;
    public epu r;

    @Override // defpackage.epq, defpackage.ah, defpackage.ni, defpackage.ch, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTranslucent(true);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        h();
        String stringExtra = getIntent().getStringExtra("trigger_id");
        String stringExtra2 = getIntent().getStringExtra("api_key");
        if (!TextUtils.isEmpty(stringExtra)) {
            if (!TextUtils.isEmpty(stringExtra2)) {
                setContentView(R.layout.activity_survey);
                ept eptVar = this.q;
                epu epuVar = this.r;
                hgz.at(epuVar);
                kbk kbkVar = kbk.a;
                kgj kgjVar = new kgj();
                if (kcr.b == null) {
                    synchronized (kcr.a) {
                        if (kcr.b == null) {
                            kcr.b = this;
                        }
                    }
                }
                kcr.c = kgjVar;
                long j = kcu.a;
                bdy bdyVar = new bdy(epuVar, (byte[]) null);
                kgj kgjVar2 = kcr.c;
                Context context = kcr.b;
                kcr.d();
                String packageName = getPackageName();
                kgj kgjVar3 = kcr.c;
                Context context2 = kcr.b;
                if (kcu.j(packageName, "com.google.android.surveys.testapp,com.android.chrome,com.google.android.apps.chrome,com.google.android.apps.chrome.tests,com.chrome.canary,com.chrome.dev,com.chrome.beta,com.google.android.calendar,com.google.android.as,com.google.android.apps.docs.editors.docs,com.google.android.apps.docs.editors.slides,com.google.android.apps.docs.editors.sheets")) {
                    kbi.a.c = bdyVar;
                    lzt.e().a = new hfc();
                    hfc hfcVar = new hfc();
                    epu epuVar2 = this.r;
                    if (epuVar2 != null) {
                        if (stringExtra != null) {
                            if (stringExtra2 != null) {
                                ol olVar = this.h;
                                if (olVar != null) {
                                    eps epsVar = new eps(hfcVar, epuVar2, this, this, stringExtra, stringExtra2, olVar);
                                    eqb eqbVar = (eqb) epsVar.a;
                                    eqbVar.b.clear();
                                    eqbVar.c.clear();
                                    eqbVar.d.clear();
                                    Context context3 = epsVar.c;
                                    String str = epsVar.d;
                                    if (context3 != null) {
                                        if (!TextUtils.isEmpty(str)) {
                                            mpe mpeVar = new mpe(context3, str, new eqc((eqe) eptVar, epsVar), epsVar.e);
                                            Object obj = mpeVar.c;
                                            kbk kbkVar2 = kbk.a;
                                            kbkVar2.h = hgz.ax((String) obj);
                                            TextUtils.isEmpty(kbkVar2.h);
                                            kcj e = kbkVar2.e(mpeVar, kbkVar2.h);
                                            mns createBuilder = nek.a.createBuilder();
                                            String str2 = kbkVar2.h;
                                            if (!createBuilder.b.isMutable()) {
                                                createBuilder.o();
                                            }
                                            mnz mnzVar = createBuilder.b;
                                            str2.getClass();
                                            ((nek) mnzVar).b = str2;
                                            if (!mnzVar.isMutable()) {
                                                createBuilder.o();
                                            }
                                            ((nek) createBuilder.b).c = a.H(4);
                                            nek nekVar = (nek) createBuilder.m();
                                            kcj e2 = kbkVar2.e(mpeVar, "AIzaSyBmGDOmYcGmylWMKTdQxmf5vXWAuybv7qA");
                                            kbj kbjVar = new kbj(kbkVar2, mpeVar, e);
                                            if (nekVar == null) {
                                                Log.e("NetworkCallerHttp", "Survey startup config request was null");
                                                return;
                                            } else {
                                                kbv.a().execute(new kbz(e2, nekVar, kbjVar, 0));
                                                return;
                                            }
                                        }
                                        throw new IllegalArgumentException("Trigger ID cannot be null or empty.");
                                    }
                                    throw new IllegalArgumentException("Client context is not set.");
                                }
                                throw new NullPointerException("Null activityResultRegistry");
                            }
                            throw new NullPointerException("Null apiKey");
                        }
                        throw new NullPointerException("Null triggerId");
                    }
                    throw new NullPointerException("Null surveyManagerClient");
                }
                throw new IllegalStateException("Error, need to be on the allowed list to use the HttpClient.");
            }
            throw new IllegalArgumentException("apiKey cannot be empty");
        }
        throw new IllegalArgumentException("triggerId cannot be empty");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.ah, android.app.Activity
    public final void onPause() {
        if (isFinishing()) {
            overridePendingTransition(0, 0);
        }
        super.onPause();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.cx, defpackage.ah, android.app.Activity
    public final void onStart() {
        overridePendingTransition(0, 0);
        super.onStart();
    }
}
