package defpackage;
/* compiled from: PG */
/* renamed from: enh  reason: default package */
/* loaded from: classes.dex */
public final class enh extends ofb implements ofx {
    Object a;
    int b;
    final /* synthetic */ String c;
    final /* synthetic */ boolean d;
    final /* synthetic */ enk e;
    private final /* synthetic */ int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public enh(String str, enk enkVar, boolean z, oei oeiVar, int i) {
        super(2, oeiVar);
        this.f = i;
        this.c = str;
        this.e = enkVar;
        this.d = z;
    }

    @Override // defpackage.ofx
    public final /* synthetic */ Object a(Object obj, Object obj2) {
        if (this.f != 0) {
            return ((enh) c((okh) obj, (oei) obj2)).b(ocn.a);
        }
        return ((enh) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x00be, code lost:
        if (((defpackage.elm) r3).b(new java.lang.String[]{r14.c}, r14) == r0) goto L25;
     */
    @Override // defpackage.oev
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) {
        Object obj2;
        Object obj3;
        if (this.f != 0) {
            oeq oeqVar = oeq.a;
            int i = this.b;
            if (i != 0) {
                if (i != 1) {
                    obr.k(obj);
                    return obj;
                }
                obj3 = this.a;
                obr.k(obj);
            } else {
                obr.k(obj);
                elm elmVar = new elm(obr.y(this.c), null, null, null, null, 30);
                enk enkVar = this.e;
                eng engVar = new eng(enkVar, this.c, this.d, elmVar, null, 1, null);
                this.a = elmVar;
                this.b = 1;
                if (dph.f(enkVar.b, engVar, this) != oeqVar) {
                    obj3 = elmVar;
                }
                return oeqVar;
            }
            String str = this.c;
            this.a = null;
            this.b = 2;
            obj = ((elm) obj3).c(str, this);
            if (obj != oeqVar) {
                return obj;
            }
            return oeqVar;
        }
        oeq oeqVar2 = oeq.a;
        int i2 = this.b;
        if (i2 != 0) {
            if (i2 != 1) {
                obr.k(obj);
                return ocn.a;
            }
            obj2 = this.a;
            obr.k(obj);
        } else {
            obr.k(obj);
            enk.a.l().H("Setting %s to %s", this.c, this.d);
            elm elmVar2 = new elm(obr.y(this.c), null, null, null, null, 30);
            enk enkVar2 = this.e;
            eng engVar2 = new eng(enkVar2, this.c, this.d, elmVar2, null, 0);
            this.a = elmVar2;
            this.b = 1;
            if (dph.f(enkVar2.b, engVar2, this) != oeqVar2) {
                obj2 = elmVar2;
            }
            return oeqVar2;
        }
        this.a = null;
        this.b = 2;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        if (this.f != 0) {
            return new enh(this.c, this.e, this.d, oeiVar, 1);
        }
        return new enh(this.c, this.d, this.e, oeiVar, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public enh(String str, boolean z, enk enkVar, oei oeiVar, int i) {
        super(2, oeiVar);
        this.f = i;
        this.c = str;
        this.d = z;
        this.e = enkVar;
    }
}
