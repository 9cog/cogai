package defpackage;

import android.os.SystemClock;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
/* compiled from: PG */
/* renamed from: adn  reason: default package */
/* loaded from: classes.dex */
final class adn implements Runnable {
    final /* synthetic */ ado a;

    public adn(ado adoVar) {
        this.a = adoVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ado adoVar = this.a;
        if (adoVar.ag != -1 && SystemClock.currentThreadTimeMillis() < 1000) {
            EditText editText = adoVar.ae;
            if (editText != null && editText.isFocused()) {
                if (((InputMethodManager) adoVar.ae.getContext().getSystemService("input_method")).showSoftInput(adoVar.ae, 0)) {
                    adoVar.az();
                    return;
                }
                adoVar.ae.removeCallbacks(adoVar.af);
                adoVar.ae.postDelayed(adoVar.af, 50L);
                return;
            }
            adoVar.az();
        }
    }
}
