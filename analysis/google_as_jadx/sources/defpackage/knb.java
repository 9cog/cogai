package defpackage;

import android.graphics.Typeface;
import java.util.ArrayList;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: knb  reason: default package */
/* loaded from: classes.dex */
public final class knb {
    public boolean a;
    public final Object b;
    public final Object c;

    public knb() {
        throw null;
    }

    public final void a() {
        this.a = true;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [kmx, java.lang.Object] */
    public final void b(Typeface typeface) {
        if (!this.a) {
            this.c.a(typeface);
        }
    }

    public final void c() {
        b((Typeface) this.b);
    }

    public knb(kmx kmxVar, Typeface typeface) {
        this.b = typeface;
        this.c = kmxVar;
    }

    public knb(Executor executor) {
        ogo.e(executor, "executor");
        this.b = new Object();
        this.c = new ArrayList();
    }
}
