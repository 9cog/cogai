package defpackage;

import androidx.preference.DialogPreference;
import androidx.preference.Preference;
import androidx.preference.PreferenceGroup;
import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: glz  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class glz implements Consumer {
    public final /* synthetic */ Preference a;
    private final /* synthetic */ int b;

    public /* synthetic */ glz(Preference preference, int i) {
        this.b = i;
        this.a = preference;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        if (this.b != 0) {
            ((PreferenceGroup) this.a).af((DialogPreference) obj);
            return;
        }
        this.a.n((String) obj);
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        if (this.b != 0) {
            return Consumer$CC.$default$andThen(this, consumer);
        }
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
