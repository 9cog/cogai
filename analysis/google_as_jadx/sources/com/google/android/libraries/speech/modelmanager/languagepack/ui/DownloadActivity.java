package com.google.android.libraries.speech.modelmanager.languagepack.ui;

import android.content.Intent;
import android.os.Bundle;
import com.google.android.as.R;
import com.google.protobuf.contrib.android.ProtoParsers$InternalDontUse;
import j$.util.Objects;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class DownloadActivity extends jrk {
    public static final lob p = lob.m("com/google/android/libraries/speech/modelmanager/languagepack/ui/DownloadActivity");
    public mar q;
    public long r;
    public oan s;
    public nzn t;
    public pac u;

    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object, lab] */
    @Override // defpackage.jrk, defpackage.ah, defpackage.ni, defpackage.ch, android.app.Activity
    public final void onCreate(Bundle bundle) {
        lob lobVar = p;
        ((lnz) ((lnz) lobVar.f()).j("com/google/android/libraries/speech/modelmanager/languagepack/ui/DownloadActivity", "onCreate", 45, "DownloadActivity.java")).s("#onCreate");
        super.onCreate(bundle);
        h();
        Intent intent = getIntent();
        if (intent.hasExtra("com.google.recognition.extra.DISPLAY_NAME") && intent.hasExtra("com.google.recognition.extra.DOWNLOAD_SIZE") && intent.hasExtra("com.google.recognition.extra.REQUEST_ID")) {
            if (bundle == null) {
                aaz aazVar = this.f;
                Objects.requireNonNull(this);
                boolean z = true;
                this.t = new nzn(aazVar, new lab() { // from class: kxu
                    @Override // defpackage.lab
                    public final Object a() {
                        if (r2 != 0) {
                            return this.bj();
                        }
                        return new acj(this);
                    }
                }, hgz.W(new lab() { // from class: kxu
                    @Override // defpackage.lab
                    public final Object a() {
                        if (r2 != 0) {
                            return this.bj();
                        }
                        return new acj(this);
                    }
                }), kxs.a);
                pac pacVar = new pac(this, null);
                this.u = pacVar;
                nzn nznVar = this.t;
                hgz.ab(true, "Use an R.id value as the callbackId");
                kyb kybVar = (kyb) nznVar.c.a();
                kyb.g();
                hgz.an(!kybVar.f, "Callbacks must be registered in onCreate().");
                if (qc.a(kybVar.a, R.id.grpc_callback) != null) {
                    z = false;
                }
                hgz.an(z, "Callback already registered.");
                qb qbVar = kybVar.a;
                hgz.at(pacVar);
                qbVar.d(R.id.grpc_callback, pacVar);
                this.r = intent.getLongExtra("com.google.recognition.extra.REQUEST_ID", 0L);
                jri jriVar = new jri();
                Bundle extras = intent.getExtras();
                if (extras != null && !extras.isEmpty()) {
                    jriVar.aa(extras);
                }
                jriVar.p(bj(), "DownloadDialogFragment");
                return;
            }
            ((lnz) ((lnz) lobVar.f()).j("com/google/android/libraries/speech/modelmanager/languagepack/ui/DownloadActivity", "onCreate", 60, "DownloadActivity.java")).s("Download dialog should have been created");
            return;
        }
        ((lnz) ((lnz) lobVar.g()).j("com/google/android/libraries/speech/modelmanager/languagepack/ui/DownloadActivity", "onCreate", 54, "DownloadActivity.java")).s("Display name, download size and request id must be specified");
        finish();
    }

    public final void r() {
        ((lnz) ((lnz) p.f()).j("com/google/android/libraries/speech/modelmanager/languagepack/ui/DownloadActivity", "onCancelClicked", 97, "DownloadActivity.java")).s("#onCancelClicked");
        mns createBuilder = jru.a.createBuilder();
        long j = this.r;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        jru jruVar = (jru) mnzVar;
        jruVar.b |= 1;
        jruVar.c = j;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        jru jruVar2 = (jru) createBuilder.b;
        jruVar2.d = 2;
        jruVar2.b = 2 | jruVar2.b;
        jru jruVar3 = (jru) createBuilder.m();
        this.t.ad(new bdy(knj.C(this.s.b(jruVar3), new jrg(), this.q), (byte[]) null), this.u, new ProtoParsers$InternalDontUse(null, jruVar3));
    }
}
