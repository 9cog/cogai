package defpackage;

import android.content.Context;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: kaa  reason: default package */
/* loaded from: classes.dex */
public final class kaa {
    public final Context a;
    public final Executor b;
    public String c;
    public pac e;
    private boolean f = false;
    public lab d = new lab() { // from class: jzz
        @Override // defpackage.lab
        public final Object a() {
            return false;
        }
    };

    public kaa(Context context, Executor executor) {
        this.a = context;
        this.b = executor;
    }

    public final kac a() {
        hgz.ab(this.f, "Must specify either forKeys(...) or forAllKeys() before calling build().");
        return new kac(this);
    }

    public final void b() {
        this.f = true;
    }

    public final void c(kab kabVar) {
        this.e = new pac(kabVar);
    }
}
