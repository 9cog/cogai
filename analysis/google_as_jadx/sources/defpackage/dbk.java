package defpackage;

import android.content.Context;
import android.widget.ArrayAdapter;
import android.widget.Filter;
import com.google.android.as.R;
/* compiled from: PG */
/* renamed from: dbk  reason: default package */
/* loaded from: classes.dex */
public final class dbk extends ArrayAdapter {
    public static final /* synthetic */ int b = 0;
    public lgq a;

    public dbk(Context context) {
        super(context, (int) R.layout.typing_voice_language_spinner_selected, (int) R.id.typing_voice_language_option_text);
    }

    @Override // android.widget.ArrayAdapter, android.widget.Filterable
    public final Filter getFilter() {
        return new dbj(this);
    }
}
