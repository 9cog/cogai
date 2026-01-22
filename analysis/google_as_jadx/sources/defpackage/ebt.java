package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import j$.util.DesugarArrays;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Stream;
import java.util.List;
import java.util.Locale;
import java.util.function.Function;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: ebt  reason: default package */
/* loaded from: classes.dex */
public final class ebt implements ned {
    public static ebm b(Context context) {
        ebu ebuVar;
        ebk ebkVar;
        ogo.e(context, "context");
        ogo.e(context, "context");
        try {
            int i = 0;
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.google.android.as", 0);
            long longVersionCode = packageInfo.getLongVersionCode();
            String str = packageInfo.versionName;
            if (str == null) {
                str = "";
            }
            if (longVersionCode > 67108863) {
                return new ebm(ebs.a, null);
            }
            ebs ebsVar = ebs.b;
            List c = mjx.e('.').c(str);
            ogo.d(c, "splitToList(...)");
            if (c.size() == 5) {
                Stream stream = DesugarArrays.stream(ebl.values());
                final ebr ebrVar = ebr.b;
                Stream map = stream.map(new Function() { // from class: ebn
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo39andThen(Function function) {
                        int i2 = r2;
                        if (i2 != 0) {
                            if (i2 != 1) {
                                return Function$CC.$default$andThen(this, function);
                            }
                            return Function$CC.$default$andThen(this, function);
                        }
                        return Function$CC.$default$andThen(this, function);
                    }

                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        int i2 = r2;
                        if (i2 != 0) {
                            oft oftVar = ebrVar;
                            if (i2 != 1) {
                                return oftVar.a(obj);
                            }
                            return oftVar.a(obj);
                        }
                        return ((ogs) ebrVar).b(obj);
                    }

                    public final /* synthetic */ Function compose(Function function) {
                        int i2 = r2;
                        if (i2 != 0) {
                            if (i2 != 1) {
                                return Function$CC.$default$compose(this, function);
                            }
                            return Function$CC.$default$compose(this, function);
                        }
                        return Function$CC.$default$compose(this, function);
                    }
                });
                final ebq ebqVar = new ebq(c, 1);
                if (map.anyMatch(new Predicate() { // from class: ebo
                    public final /* synthetic */ Predicate and(Predicate predicate) {
                        int i2 = r2;
                        if (i2 != 0) {
                            if (i2 != 1) {
                                return Predicate$CC.$default$and(this, predicate);
                            }
                            return Predicate$CC.$default$and(this, predicate);
                        }
                        return Predicate$CC.$default$and(this, predicate);
                    }

                    public final /* synthetic */ Predicate negate() {
                        int i2 = r2;
                        if (i2 != 0) {
                            if (i2 != 1) {
                                return Predicate$CC.$default$negate(this);
                            }
                            return Predicate$CC.$default$negate(this);
                        }
                        return Predicate$CC.$default$negate(this);
                    }

                    public final /* synthetic */ Predicate or(Predicate predicate) {
                        int i2 = r2;
                        if (i2 != 0) {
                            if (i2 != 1) {
                                return Predicate$CC.$default$or(this, predicate);
                            }
                            return Predicate$CC.$default$or(this, predicate);
                        }
                        return Predicate$CC.$default$or(this, predicate);
                    }

                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        boolean booleanValue;
                        boolean booleanValue2;
                        boolean booleanValue3;
                        int i2 = r2;
                        if (i2 != 0) {
                            oft oftVar = ebqVar;
                            if (i2 != 1) {
                                booleanValue3 = ((Boolean) oftVar.a(obj)).booleanValue();
                                return booleanValue3;
                            }
                            booleanValue2 = ((Boolean) oftVar.a(obj)).booleanValue();
                            return booleanValue2;
                        }
                        booleanValue = ((Boolean) ebqVar.a(obj)).booleanValue();
                        return booleanValue;
                    }
                }) && mgb.Z((String) c.get(1)) != null) {
                    Stream stream2 = DesugarArrays.stream(ebk.values());
                    final ebp ebpVar = new ogs() { // from class: ebp
                        @Override // defpackage.ogs
                        public final Object b(Object obj) {
                            ebk ebkVar2 = (ebk) obj;
                            if (ebkVar2 == ebk.h) {
                                return "sysimg";
                            }
                            if (ebkVar2 == ebk.g) {
                                return "playstore";
                            }
                            String name = ebkVar2.name();
                            Locale locale = Locale.ROOT;
                            ogo.d(locale, "ROOT");
                            String lowerCase = name.toLowerCase(locale);
                            ogo.d(lowerCase, "toLowerCase(...)");
                            return ogy.M(lowerCase, "_", "-");
                        }
                    };
                    Stream map2 = stream2.map(new Function() { // from class: ebn
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo39andThen(Function function) {
                            int i2 = r2;
                            if (i2 != 0) {
                                if (i2 != 1) {
                                    return Function$CC.$default$andThen(this, function);
                                }
                                return Function$CC.$default$andThen(this, function);
                            }
                            return Function$CC.$default$andThen(this, function);
                        }

                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            int i2 = r2;
                            if (i2 != 0) {
                                oft oftVar = ebpVar;
                                if (i2 != 1) {
                                    return oftVar.a(obj);
                                }
                                return oftVar.a(obj);
                            }
                            return ((ogs) ebpVar).b(obj);
                        }

                        public final /* synthetic */ Function compose(Function function) {
                            int i2 = r2;
                            if (i2 != 0) {
                                if (i2 != 1) {
                                    return Function$CC.$default$compose(this, function);
                                }
                                return Function$CC.$default$compose(this, function);
                            }
                            return Function$CC.$default$compose(this, function);
                        }
                    });
                    final ebq ebqVar2 = new ebq(c, 0);
                    if (map2.anyMatch(new Predicate() { // from class: ebo
                        public final /* synthetic */ Predicate and(Predicate predicate) {
                            int i2 = r2;
                            if (i2 != 0) {
                                if (i2 != 1) {
                                    return Predicate$CC.$default$and(this, predicate);
                                }
                                return Predicate$CC.$default$and(this, predicate);
                            }
                            return Predicate$CC.$default$and(this, predicate);
                        }

                        public final /* synthetic */ Predicate negate() {
                            int i2 = r2;
                            if (i2 != 0) {
                                if (i2 != 1) {
                                    return Predicate$CC.$default$negate(this);
                                }
                                return Predicate$CC.$default$negate(this);
                            }
                            return Predicate$CC.$default$negate(this);
                        }

                        public final /* synthetic */ Predicate or(Predicate predicate) {
                            int i2 = r2;
                            if (i2 != 0) {
                                if (i2 != 1) {
                                    return Predicate$CC.$default$or(this, predicate);
                                }
                                return Predicate$CC.$default$or(this, predicate);
                            }
                            return Predicate$CC.$default$or(this, predicate);
                        }

                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj) {
                            boolean booleanValue;
                            boolean booleanValue2;
                            boolean booleanValue3;
                            int i2 = r2;
                            if (i2 != 0) {
                                oft oftVar = ebqVar2;
                                if (i2 != 1) {
                                    booleanValue3 = ((Boolean) oftVar.a(obj)).booleanValue();
                                    return booleanValue3;
                                }
                                booleanValue2 = ((Boolean) oftVar.a(obj)).booleanValue();
                                return booleanValue2;
                            }
                            booleanValue = ((Boolean) ebqVar2.a(obj)).booleanValue();
                            return booleanValue;
                        }
                    })) {
                        Stream stream3 = DesugarArrays.stream(ebj.values());
                        final ebr ebrVar2 = ebr.a;
                        Stream map3 = stream3.map(new Function() { // from class: ebn
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo39andThen(Function function) {
                                int i2 = r2;
                                if (i2 != 0) {
                                    if (i2 != 1) {
                                        return Function$CC.$default$andThen(this, function);
                                    }
                                    return Function$CC.$default$andThen(this, function);
                                }
                                return Function$CC.$default$andThen(this, function);
                            }

                            @Override // java.util.function.Function
                            public final Object apply(Object obj) {
                                int i2 = r2;
                                if (i2 != 0) {
                                    oft oftVar = ebrVar2;
                                    if (i2 != 1) {
                                        return oftVar.a(obj);
                                    }
                                    return oftVar.a(obj);
                                }
                                return ((ogs) ebrVar2).b(obj);
                            }

                            public final /* synthetic */ Function compose(Function function) {
                                int i2 = r2;
                                if (i2 != 0) {
                                    if (i2 != 1) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                    return Function$CC.$default$compose(this, function);
                                }
                                return Function$CC.$default$compose(this, function);
                            }
                        });
                        final ebq ebqVar3 = new ebq(c, 2);
                        if (map3.anyMatch(new Predicate() { // from class: ebo
                            public final /* synthetic */ Predicate and(Predicate predicate) {
                                int i2 = r2;
                                if (i2 != 0) {
                                    if (i2 != 1) {
                                        return Predicate$CC.$default$and(this, predicate);
                                    }
                                    return Predicate$CC.$default$and(this, predicate);
                                }
                                return Predicate$CC.$default$and(this, predicate);
                            }

                            public final /* synthetic */ Predicate negate() {
                                int i2 = r2;
                                if (i2 != 0) {
                                    if (i2 != 1) {
                                        return Predicate$CC.$default$negate(this);
                                    }
                                    return Predicate$CC.$default$negate(this);
                                }
                                return Predicate$CC.$default$negate(this);
                            }

                            public final /* synthetic */ Predicate or(Predicate predicate) {
                                int i2 = r2;
                                if (i2 != 0) {
                                    if (i2 != 1) {
                                        return Predicate$CC.$default$or(this, predicate);
                                    }
                                    return Predicate$CC.$default$or(this, predicate);
                                }
                                return Predicate$CC.$default$or(this, predicate);
                            }

                            @Override // java.util.function.Predicate
                            public final boolean test(Object obj) {
                                boolean booleanValue;
                                boolean booleanValue2;
                                boolean booleanValue3;
                                int i2 = r2;
                                if (i2 != 0) {
                                    oft oftVar = ebqVar3;
                                    if (i2 != 1) {
                                        booleanValue3 = ((Boolean) oftVar.a(obj)).booleanValue();
                                        return booleanValue3;
                                    }
                                    booleanValue2 = ((Boolean) oftVar.a(obj)).booleanValue();
                                    return booleanValue2;
                                }
                                booleanValue = ((Boolean) ebqVar3.a(obj)).booleanValue();
                                return booleanValue;
                            }
                        }) && !hgz.ay((String) c.get(4))) {
                            Object obj = c.get(0);
                            ogo.d(obj, "get(...)");
                            Locale locale = Locale.US;
                            ogo.d(locale, "US");
                            String upperCase = ((String) obj).toUpperCase(locale);
                            ogo.d(upperCase, "toUpperCase(...)");
                            ebl eblVar = (ebl) Enum.valueOf(ebl.class, upperCase);
                            Integer Z = mgb.Z((String) c.get(1));
                            if (Z != null) {
                                i = Z.intValue();
                            }
                            int i2 = i;
                            Object obj2 = c.get(2);
                            ogo.d(obj2, "get(...)");
                            Locale locale2 = Locale.US;
                            ogo.d(locale2, "US");
                            String upperCase2 = ((String) obj2).toUpperCase(locale2);
                            ogo.d(upperCase2, "toUpperCase(...)");
                            ogo.e(upperCase2, "repr");
                            Locale locale3 = Locale.ROOT;
                            ogo.d(locale3, "ROOT");
                            String lowerCase = upperCase2.toLowerCase(locale3);
                            ogo.d(lowerCase, "toLowerCase(...)");
                            if (ogo.i(lowerCase, "sysimg")) {
                                ebkVar = ebk.h;
                            } else if (ogo.i(lowerCase, "playstore")) {
                                ebkVar = ebk.g;
                            } else {
                                ebkVar = (ebk) Enum.valueOf(ebk.class, upperCase2);
                            }
                            ebk ebkVar2 = ebkVar;
                            Object obj3 = c.get(3);
                            ogo.d(obj3, "get(...)");
                            Locale locale4 = Locale.US;
                            ogo.d(locale4, "US");
                            String upperCase3 = ((String) obj3).toUpperCase(locale4);
                            ogo.d(upperCase3, "toUpperCase(...)");
                            Object obj4 = c.get(4);
                            ogo.d(obj4, "get(...)");
                            ebuVar = new ebu(eblVar, i2, ebkVar2, (ebj) Enum.valueOf(ebj.class, upperCase3), (String) obj4);
                            return new ebm(ebsVar, ebuVar);
                        }
                    }
                }
            }
            ebuVar = null;
            return new ebm(ebsVar, ebuVar);
        } catch (PackageManager.NameNotFoundException unused) {
            return new ebm(ebs.a, null);
        }
    }

    @Override // defpackage.obt, defpackage.obs
    public final /* bridge */ /* synthetic */ Object a() {
        throw null;
    }
}
