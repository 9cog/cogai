package defpackage;

import com.google.android.apps.miphone.aiai.captions.CaptionsForegroundService;
import j$.util.function.Function$CC;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: ccb  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class ccb implements Function {
    public final /* synthetic */ String a;
    public final /* synthetic */ boolean b;
    private final /* synthetic */ int c;

    public /* synthetic */ ccb(String str, boolean z, int i) {
        this.c = i;
        this.a = str;
        this.b = z;
    }

    @Override // java.util.function.Function
    /* renamed from: andThen */
    public final /* synthetic */ Function mo39andThen(Function function) {
        if (this.c != 0) {
            return Function$CC.$default$andThen(this, function);
        }
        return Function$CC.$default$andThen(this, function);
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        if (this.c != 0) {
            lph lphVar = CaptionsForegroundService.a;
            return ((cpq) obj).a(this.a, this.b);
        }
        lph lphVar2 = CaptionsForegroundService.a;
        return ((cpq) obj).b(this.a, this.b);
    }

    public final /* synthetic */ Function compose(Function function) {
        if (this.c != 0) {
            return Function$CC.$default$compose(this, function);
        }
        return Function$CC.$default$compose(this, function);
    }
}
