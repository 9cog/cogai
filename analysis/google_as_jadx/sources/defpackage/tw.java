package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
/* compiled from: PG */
/* renamed from: tw  reason: default package */
/* loaded from: classes.dex */
public final class tw implements Iterable {
    public final ArrayList a = new ArrayList();
    public final Context b;

    public tw(Context context) {
        this.b = context;
    }

    @Override // java.lang.Iterable
    @Deprecated
    public final Iterator iterator() {
        return this.a.iterator();
    }
}
