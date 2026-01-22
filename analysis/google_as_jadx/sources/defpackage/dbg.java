package defpackage;

import android.view.View;
import android.widget.AdapterView;
import com.google.android.apps.miphone.aiai.captions.settingsui.settingsfragments.typingimpl.TtsVoicesSelectionActivity;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: dbg  reason: default package */
/* loaded from: classes.dex */
public final class dbg implements AdapterView.OnItemSelectedListener {
    final /* synthetic */ TtsVoicesSelectionActivity a;

    public dbg(TtsVoicesSelectionActivity ttsVoicesSelectionActivity) {
        this.a = ttsVoicesSelectionActivity;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        TtsVoicesSelectionActivity ttsVoicesSelectionActivity = this.a;
        ttsVoicesSelectionActivity.s.m = (Locale) ttsVoicesSelectionActivity.t.a.get(i);
        this.a.u.v();
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
    }
}
