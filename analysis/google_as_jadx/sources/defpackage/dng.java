package defpackage;

import android.content.Intent;
import android.text.style.ClickableSpan;
import android.view.View;
import j$.util.Optional;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: dng  reason: default package */
/* loaded from: classes.dex */
public final class dng extends ClickableSpan {
    final /* synthetic */ dnl a;
    final /* synthetic */ dnn b;

    public dng(dnn dnnVar, dnl dnlVar) {
        this.a = dnlVar;
        this.b = dnnVar;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        this.b.k = Optional.of(this.a);
        Intent intent = new Intent();
        intent.setFlags(268435456);
        intent.setClassName(this.b.H(), "com.google.android.apps.miphone.aiai.captions.settingsui.settingsfragments.typingimpl.TtsVoicesSelectionActivity");
        this.b.H().startActivity(intent);
    }
}
