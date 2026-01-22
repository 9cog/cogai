package defpackage;

import j$.util.function.Consumer$CC;
import java.util.Locale;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: cvk  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class cvk implements Consumer {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ cvk(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object, clw] */
    /* JADX WARN: Type inference failed for: r2v5, types: [cuf, java.lang.Object] */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                this.a.i((Locale) obj);
                return;
            }
            lph lphVar = cvs.a;
            ((clx) obj).t(this.a);
            return;
        }
        clx clxVar = (clx) obj;
        clw clwVar = ((cvs) this.a).n;
        if (clwVar != null) {
            clxVar.m(clwVar);
        }
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
            return Consumer$CC.$default$andThen(this, consumer);
        }
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
