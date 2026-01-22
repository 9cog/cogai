package q3;

import java.util.Iterator;
import java.util.Map;
/* loaded from: classes.dex */
final class q1 extends h2 {
    /* JADX INFO: Access modifiers changed from: package-private */
    public q1(Iterator it) {
        super(it);
    }

    @Override // q3.h2
    final /* synthetic */ Object b(Object obj) {
        return ((Map.Entry) obj).getValue();
    }
}
