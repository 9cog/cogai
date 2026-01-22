package defpackage;

import android.content.Context;
import android.net.Uri;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: hym  reason: default package */
/* loaded from: classes.dex */
public final class hym {
    public final Context a;
    public final hzw b;
    public final icb c;
    public final icd d;
    public final iet e;
    public final kzi f;
    public final Executor g;
    public final huz h;
    public final hfc i;
    public final nzn j;

    public hym(Context context, hzw hzwVar, icb icbVar, icd icdVar, iet ietVar, hfc hfcVar, nzn nznVar, kzi kziVar, Executor executor, huz huzVar) {
        this.a = context;
        this.b = hzwVar;
        this.c = icbVar;
        this.d = icdVar;
        this.e = ietVar;
        this.i = hfcVar;
        this.j = nznVar;
        this.f = kziVar;
        this.g = executor;
        this.h = huzVar;
    }

    public final int a(Uri uri, List list) {
        int i = 0;
        try {
        } catch (IOException e) {
            this.e.k(1059);
            iey.g(e, "%s: Failed to delete unaccounted file!", "ExpirationHandler");
        }
        if (!this.j.o(uri)) {
            return 0;
        }
        for (Uri uri2 : this.j.i(uri)) {
            try {
                Iterator it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (uri2.toString().startsWith(((Uri) it.next()).toString())) {
                            break;
                        }
                    } else if (this.j.p(uri2)) {
                        i += a(uri2, list);
                    } else {
                        uri2.getPath();
                        int i2 = iey.a;
                        this.j.m(uri2);
                        i++;
                    }
                }
            } catch (IOException e2) {
                this.e.k(1059);
                iey.g(e2, "%s: Failed to delete unaccounted file!", "ExpirationHandler");
            }
        }
        return i;
    }
}
