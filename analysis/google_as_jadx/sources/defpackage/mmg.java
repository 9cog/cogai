package defpackage;

import java.util.List;
/* compiled from: PG */
/* renamed from: mmg  reason: default package */
/* loaded from: classes.dex */
public abstract class mmg implements mpj {
    public static void f(List list, int i) {
        String str = "Element at index " + (list.size() - i) + " is null.";
        int size = list.size();
        while (true) {
            size--;
            if (size >= i) {
                list.remove(size);
            } else {
                throw new NullPointerException(str);
            }
        }
    }

    @Override // 
    /* renamed from: a */
    public abstract mmg clone();

    protected abstract mmg b(mmh mmhVar);

    @Override // defpackage.mpj
    /* renamed from: c */
    public final mmg e(byte[] bArr, mnl mnlVar) {
        return h(bArr, bArr.length, mnlVar);
    }

    @Override // defpackage.mpj
    public final /* bridge */ /* synthetic */ mpj d(mpk mpkVar) {
        if (getDefaultInstanceForType().getClass().isInstance(mpkVar)) {
            return b((mmh) mpkVar);
        }
        throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
    }

    @Override // defpackage.mpj
    public /* bridge */ /* synthetic */ void g(mnc mncVar, mnl mnlVar) {
        throw null;
    }

    public mmg h(byte[] bArr, int i, mnl mnlVar) {
        throw null;
    }
}
