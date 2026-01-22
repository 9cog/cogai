package defpackage;

import java.util.concurrent.atomic.AtomicReference;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: opg  reason: default package */
/* loaded from: classes.dex */
public final class opg extends opm {
    public final AtomicReference a = new AtomicReference(null);

    @Override // defpackage.opm
    public final /* bridge */ /* synthetic */ boolean a(Object obj) {
        ope opeVar = (ope) obj;
        if (this.a.get() != null) {
            return false;
        }
        this.a.set(opf.a);
        return true;
    }

    @Override // defpackage.opm
    public final /* bridge */ /* synthetic */ oei[] b(Object obj) {
        ope opeVar = (ope) obj;
        this.a.set(null);
        return opl.a;
    }
}
