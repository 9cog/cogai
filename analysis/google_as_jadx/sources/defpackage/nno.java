package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: nno  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class nno implements Runnable {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;
    private final /* synthetic */ int c;

    public /* synthetic */ nno(Object obj, Object obj2, int i) {
        this.c = i;
        this.b = obj;
        this.a = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, nxt] */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.lang.Object, nxt] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.Object, nxt] */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.Object, nxt] */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.c) {
            case 0:
                ((nnq) this.a).c.d(this.b);
                return;
            case 1:
                synchronized (this.b) {
                    ((nnv) this.b).g((nkf) this.a);
                    ((nnv) this.b).h();
                }
                return;
            case 2:
                ((nnq) this.b).c.a((nkf) this.a);
                return;
            case 3:
                ((nnq) this.a).c.d(this.b);
                return;
            case 4:
                ((nns) this.a).b.d(this.b);
                return;
            case Barcode.PRODUCT /* 5 */:
                ((nns) this.b).b.a((nkf) this.a, npc.PROCESSED, new niy());
                return;
            case Barcode.SMS /* 6 */:
                ((nns) this.b).b.c((niy) this.a);
                return;
            default:
                ((nns) this.a).b.d(this.b);
                return;
        }
    }

    public /* synthetic */ nno(Object obj, nxt nxtVar, int i) {
        this.c = i;
        this.a = obj;
        this.b = nxtVar;
    }

    public nno(nnv nnvVar, nkf nkfVar, int i) {
        this.c = i;
        this.a = nkfVar;
        this.b = nnvVar;
    }
}
