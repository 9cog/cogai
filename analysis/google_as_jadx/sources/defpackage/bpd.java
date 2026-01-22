package defpackage;

import java.lang.reflect.Constructor;
import java.util.Arrays;
import java.util.List;
/* compiled from: PG */
/* renamed from: bpd  reason: default package */
/* loaded from: classes.dex */
public final class bpd {
    public Object a;
    public Object b;

    public bpd() {
    }

    public final bpe a() {
        Object obj;
        Object obj2 = this.a;
        if (obj2 != null && (obj = this.b) != null) {
            return new bpe((lgq) obj2, (String) obj);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" actions");
        }
        if (this.b == null) {
            sb.append(" id");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final void b(lgq lgqVar) {
        if (lgqVar != null) {
            this.a = lgqVar;
            return;
        }
        throw new NullPointerException("Null actions");
    }

    public final void c(String str) {
        if (str != null) {
            this.b = str;
            return;
        }
        throw new NullPointerException("Null id");
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [aba, java.lang.Object] */
    public final void d(abc abcVar, aax aaxVar) {
        aay a = aaxVar.a();
        this.b = wn.u((aay) this.b, a);
        this.a.a(abcVar, aaxVar);
        this.b = a;
    }

    public final void e() {
        Object obj = this.a;
        if (obj != null) {
            Arrays.fill((int[]) obj, -1);
        }
        this.b = null;
    }

    public final void f(int i) {
        Object obj = this.a;
        if (obj == null) {
            int[] iArr = new int[Math.max(i, 10) + 1];
            this.a = iArr;
            Arrays.fill(iArr, -1);
            return;
        }
        int[] iArr2 = (int[]) obj;
        int length = iArr2.length;
        if (i >= length) {
            while (length <= i) {
                length += length;
            }
            int[] iArr3 = new int[length];
            this.a = iArr3;
            int length2 = iArr2.length;
            System.arraycopy(obj, 0, iArr3, 0, length2);
            int[] iArr4 = (int[]) this.a;
            Arrays.fill(iArr4, length2, iArr4.length, -1);
        }
    }

    public bpd(abb abbVar, aay aayVar) {
        Object abnVar;
        ogo.e(aayVar, "initialState");
        ogo.b(abbVar);
        abf abfVar = abf.a;
        ogo.e(abbVar, "object");
        boolean z = abbVar instanceof aba;
        boolean z2 = abbVar instanceof aaq;
        if (z && z2) {
            abnVar = new aar((aaq) abbVar, (aba) abbVar);
        } else if (z2) {
            abnVar = new aar((aaq) abbVar, null);
        } else if (z) {
            abnVar = (aba) abbVar;
        } else {
            Class<?> cls = abbVar.getClass();
            if (abf.a.a(cls) == 2) {
                Object obj = abf.b.get(cls);
                ogo.b(obj);
                List list = (List) obj;
                if (list.size() == 1) {
                    abnVar = new acd(abf.b((Constructor) list.get(0), abbVar));
                } else {
                    int size = list.size();
                    aas[] aasVarArr = new aas[size];
                    for (int i = 0; i < size; i++) {
                        aasVarArr[i] = abf.b((Constructor) list.get(i), abbVar);
                    }
                    abnVar = new aap(aasVarArr);
                }
            } else {
                abnVar = new abn(abbVar);
            }
        }
        this.a = abnVar;
        this.b = aayVar;
    }
}
