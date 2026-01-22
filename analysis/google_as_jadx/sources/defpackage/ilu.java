package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
/* compiled from: PG */
/* renamed from: ilu  reason: default package */
/* loaded from: classes.dex */
public final class ilu implements Iterable {
    private final ArrayList a;

    public ilu() {
        this.a = new ArrayList();
    }

    public final void a(Object obj) {
        int i = 0;
        while (true) {
            if (i < this.a.size()) {
                if (((kzj) this.a.get(i)).a.equals(obj)) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i != -1) {
            if (((Integer) ((kzj) this.a.get(i)).b).intValue() == 0) {
                return;
            }
            this.a.remove(i);
        }
        int i2 = 0;
        while (i2 < this.a.size() && ((Integer) ((kzj) this.a.get(i2)).b).intValue() <= 0) {
            i2++;
        }
        this.a.add(i2, new kzj(obj, 0));
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new lin(this.a.iterator(), new kza() { // from class: ilt
            @Override // defpackage.kza
            public final Object a(Object obj) {
                kzj kzjVar = (kzj) obj;
                hgz.at(kzjVar);
                return kzjVar.a;
            }
        });
    }

    public ilu(ilu iluVar) {
        this.a = new ArrayList(iluVar.a);
    }
}
