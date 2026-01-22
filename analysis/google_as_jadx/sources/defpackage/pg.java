package defpackage;

import android.app.PendingIntent;
import android.app.slice.Slice;
import android.app.slice.SliceSpec;
import android.graphics.drawable.Icon;
import java.util.List;
/* compiled from: PG */
/* renamed from: pg  reason: default package */
/* loaded from: classes.dex */
public final class pg {
    public final Slice.Builder a = new Slice.Builder(ph.a, new SliceSpec("androidx.autofill.inline.ui.version:v1", 1));
    public final PendingIntent b;
    public Icon c;
    public CharSequence d;
    public List e;

    protected pg() {
    }

    public pg(PendingIntent pendingIntent) {
        this.b = pendingIntent;
    }
}
