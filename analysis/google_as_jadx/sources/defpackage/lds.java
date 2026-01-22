package defpackage;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
/* compiled from: PG */
/* renamed from: lds  reason: default package */
/* loaded from: classes.dex */
public class lds extends ldj implements lmp {
    private static final long serialVersionUID = 7431625294878419160L;

    /* JADX INFO: Access modifiers changed from: protected */
    public lds(Map map) {
        super(map);
    }

    @Override // defpackage.ldj, defpackage.llh
    /* renamed from: A */
    public final Set b(Object obj) {
        return (Set) super.b(obj);
    }

    @Override // defpackage.ldj
    public /* bridge */ /* synthetic */ Collection a() {
        throw null;
    }

    @Override // defpackage.ldj
    public final Collection c(Object obj, Collection collection) {
        return new ldi(this, obj, (Set) collection);
    }

    @Override // defpackage.ldo, defpackage.llh
    /* renamed from: d */
    public final Set s() {
        return (Set) super.s();
    }
}
