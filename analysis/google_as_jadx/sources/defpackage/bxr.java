package defpackage;

import android.app.Person;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.util.ArrayList;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: bxr  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class bxr implements Function {
    private final /* synthetic */ int a;

    public /* synthetic */ bxr(int i) {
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
        CharSequence name;
        Person build;
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return lgq.j((ArrayList) obj);
                    }
                    fxj fxjVar = (fxj) obj;
                    String str = fxjVar.c;
                    if (fxjVar.d) {
                        build = bpl.a;
                    } else {
                        build = new Person.Builder().setName(fxjVar.b).build();
                    }
                    oto a = bpl.a();
                    a.c = str;
                    a.b = build;
                    return a.w();
                }
                return ((Person) obj).getName();
            }
            bpl bplVar = (bpl) obj;
            return String.format("[%s]: %s", Optional.ofNullable(bplVar.c).map(new bxr(2)), bplVar.b);
        }
        bpl bplVar2 = (bpl) obj;
        Person person = bplVar2.c;
        if (person == null) {
            name = "";
        } else {
            name = person.getName();
        }
        return String.format("%s: %s", name, bplVar2.b);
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
