package defpackage;

import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: dnq  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class dnq implements Consumer {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ dnq(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        ((Button) obj).setTextSize(0, ((dod) this.a).j);
                        return;
                    } else {
                        ((Button) obj).setTypeface(((dod) this.a).k);
                        return;
                    }
                }
                ((Button) obj).setTextColor(((dod) this.a).h);
                return;
            }
            lph lphVar = dod.a;
            ((InputMethodManager) obj).hideSoftInputFromWindow(((EditText) this.a).getWindowToken(), 0);
            return;
        }
        InputMethodManager inputMethodManager = (InputMethodManager) obj;
        ViewGroup viewGroup = ((dod) this.a).c;
        if (viewGroup != null) {
            inputMethodManager.showSoftInput(dod.n(viewGroup), 1);
            ((lpe) ((lpe) dod.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/typingimpl/TypingSectionAttacherImpl", "openKeyboard", 105, "TypingSectionAttacherImpl.java")).s("openKeyboard(): keyboard open requested");
        }
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                    return Consumer$CC.$default$andThen(this, consumer);
                }
                return Consumer$CC.$default$andThen(this, consumer);
            }
            return Consumer$CC.$default$andThen(this, consumer);
        }
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
