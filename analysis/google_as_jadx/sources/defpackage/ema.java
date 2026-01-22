package defpackage;

import java.util.List;
import java.util.Set;
/* compiled from: PG */
/* renamed from: ema  reason: default package */
/* loaded from: classes.dex */
final class ema extends ofb implements ofx {
    final /* synthetic */ int a;
    final /* synthetic */ String b;
    final /* synthetic */ eln c;
    final /* synthetic */ elp d;
    final /* synthetic */ Object e;
    private final /* synthetic */ int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ema(elp elpVar, int i, String str, String str2, eln elnVar, oei oeiVar, int i2) {
        super(2, oeiVar);
        this.f = i2;
        this.d = elpVar;
        this.a = i;
        this.e = str;
        this.b = str2;
        this.c = elnVar;
    }

    @Override // defpackage.ofx
    public final /* synthetic */ Object a(Object obj, Object obj2) {
        int i = this.f;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return ((ema) c((okh) obj, (oei) obj2)).b(ocn.a);
                }
                return ((ema) c((okh) obj, (oei) obj2)).b(ocn.a);
            }
            return ((ema) c((okh) obj, (oei) obj2)).b(ocn.a);
        }
        return ((ema) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    /* JADX WARN: Type inference failed for: r5v13, types: [java.lang.Object, java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object, java.lang.Iterable] */
    @Override // defpackage.oev
    public final Object b(Object obj) {
        int i = this.f;
        Set set = null;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    obr.k(obj);
                    int i2 = eme.a;
                    ?? r5 = this.e;
                    if (r5 != 0) {
                        set = obr.ax(r5);
                    }
                    elp elpVar = this.d;
                    eme.b(elpVar.b, new elv(this.a, this.b, set), this.c);
                    return ocn.a;
                }
                obr.k(obj);
                int i3 = eme.a;
                Object obj2 = this.e;
                eme.b(this.d.b, new elu(this.a, this.b, (String) obj2), this.c);
                return ocn.a;
            }
            obr.k(obj);
            int i4 = eme.a;
            eme.a(this.d.b, new elu(this.a, (String) this.e, this.b), this.c);
            return ocn.a;
        }
        obr.k(obj);
        int i5 = eme.a;
        ?? r52 = this.e;
        if (r52 != 0) {
            set = obr.ax(r52);
        }
        elp elpVar2 = this.d;
        eme.a(elpVar2.b, new elv(this.a, this.b, set), this.c);
        return ocn.a;
    }

    /* JADX WARN: Type inference failed for: r14v0, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.List, java.lang.Object] */
    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        int i = this.f;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return new ema(this.d, this.a, this.b, (List) this.e, this.c, oeiVar, 3, (byte[]) null);
                }
                return new ema(this.d, this.a, this.b, (String) this.e, this.c, oeiVar, 2, (byte[]) null);
            }
            return new ema(this.d, this.a, (String) this.e, this.b, this.c, oeiVar, 1);
        }
        return new ema(this.d, this.a, this.b, (List) this.e, this.c, oeiVar, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ema(elp elpVar, int i, String str, String str2, eln elnVar, oei oeiVar, int i2, byte[] bArr) {
        super(2, oeiVar);
        this.f = i2;
        this.d = elpVar;
        this.a = i;
        this.b = str;
        this.e = str2;
        this.c = elnVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ema(elp elpVar, int i, String str, List list, eln elnVar, oei oeiVar, int i2) {
        super(2, oeiVar);
        this.f = i2;
        this.d = elpVar;
        this.a = i;
        this.b = str;
        this.e = list;
        this.c = elnVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ema(elp elpVar, int i, String str, List list, eln elnVar, oei oeiVar, int i2, byte[] bArr) {
        super(2, oeiVar);
        this.f = i2;
        this.d = elpVar;
        this.a = i;
        this.b = str;
        this.e = list;
        this.c = elnVar;
    }
}
