package defpackage;

import java.lang.reflect.Constructor;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: oqz  reason: default package */
/* loaded from: classes.dex */
public final class oqz extends ogp implements oft {
    final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oqz(Object obj, int i) {
        super(1);
        this.b = i;
        this.a = obj;
    }

    /* JADX WARN: Type inference failed for: r5v17, types: [java.lang.Object, oft] */
    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        Object obj2;
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    Object obj3 = null;
                    if (i != 3) {
                        Throwable th = (Throwable) obj;
                        try {
                            Throwable th2 = (Throwable) this.a.a(th);
                            boolean i2 = ogo.i(th.getMessage(), th2.getMessage());
                            obj2 = th2;
                            if (!i2) {
                                boolean i3 = ogo.i(th2.getMessage(), th.toString());
                                obj2 = th2;
                                if (!i3) {
                                    obj2 = null;
                                }
                            }
                        } catch (Throwable th3) {
                            obj2 = obr.j(th3);
                        }
                        if (true != (obj2 instanceof occ)) {
                            obj3 = obj2;
                        }
                        return (Throwable) obj3;
                    }
                    Object newInstance = ((Constructor) this.a).newInstance(null);
                    ogo.c(newInstance, "null cannot be cast to non-null type kotlin.Throwable");
                    Throwable th4 = (Throwable) newInstance;
                    th4.initCause((Throwable) obj);
                    return th4;
                }
                Object newInstance2 = ((Constructor) this.a).newInstance((Throwable) obj);
                ogo.c(newInstance2, "null cannot be cast to non-null type kotlin.Throwable");
                return (Throwable) newInstance2;
            }
            Throwable th5 = (Throwable) obj;
            Object newInstance3 = ((Constructor) this.a).newInstance(th5.getMessage(), th5);
            ogo.c(newInstance3, "null cannot be cast to non-null type kotlin.Throwable");
            return (Throwable) newInstance3;
        }
        Throwable th6 = (Throwable) obj;
        Object newInstance4 = ((Constructor) this.a).newInstance(th6.getMessage());
        ogo.c(newInstance4, "null cannot be cast to non-null type kotlin.Throwable");
        Throwable th7 = (Throwable) newInstance4;
        th7.initCause(th6);
        return th7;
    }
}
