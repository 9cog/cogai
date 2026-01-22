package defpackage;

import android.content.pm.ShortcutInfo;
import j$.util.function.Function$CC;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: fbf  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class fbf implements Function {
    private final /* synthetic */ int a;

    public /* synthetic */ fbf(int i) {
        this.a = i;
    }

    @Override // java.util.function.Function
    /* renamed from: andThen */
    public final /* synthetic */ Function mo39andThen(Function function) {
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return Function$CC.$default$andThen(this, function);
                    }
                    return Function$CC.$default$andThen(this, function);
                }
                return Function$CC.$default$andThen(this, function);
            }
            return Function$CC.$default$andThen(this, function);
        }
        return Function$CC.$default$andThen(this, function);
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        ewi ewiVar = (ewi) obj;
                        int i2 = fbo.e;
                        return ewiVar;
                    }
                    ewi ewiVar2 = (ewi) obj;
                    ShortcutInfo shortcutInfo = ewiVar2.e;
                    int i3 = fbo.e;
                    hgz.at(shortcutInfo);
                    String str = ewiVar2.b;
                    int i4 = ewiVar2.d;
                    String id = shortcutInfo.getId();
                    gaq gaqVar = new gaq(str, i4);
                    ogo.e(id, "value");
                    return new gbm(gbl.b, id, gaqVar);
                }
                fcd fcdVar = (fcd) obj;
                ewi ewiVar3 = fcdVar.a;
                return new ewi(ewiVar3.a, ewiVar3.b, ewiVar3.c, ewiVar3.d, ewiVar3.e, fcdVar.b);
            }
            int i5 = fbo.e;
            return (ewq) ((ewl) obj);
        }
        ewi ewiVar4 = (ewi) obj;
        int i6 = fbo.e;
        return ewiVar4;
    }

    public final /* synthetic */ Function compose(Function function) {
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return Function$CC.$default$compose(this, function);
                    }
                    return Function$CC.$default$compose(this, function);
                }
                return Function$CC.$default$compose(this, function);
            }
            return Function$CC.$default$compose(this, function);
        }
        return Function$CC.$default$compose(this, function);
    }
}
