package j$.nio.file;

import j$.nio.file.attribute.BasicFileAttributes;
import j$.nio.file.attribute.C0003a;
import j$.nio.file.attribute.DosFileAttributeView;
import j$.nio.file.attribute.InterfaceC0007e;
import j$.nio.file.attribute.PosixFileAttributes;
import j$.util.C0053e;
import java.nio.file.StandardWatchEventKinds;
import java.nio.file.WatchEvent;
import java.nio.file.attribute.PosixFilePermission;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
/* renamed from: j$.nio.file.m  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC0022m {
    public static final O a = new L(Object.class, "OVERFLOW");
    public static final O b = new L(Path.class, "ENTRY_CREATE");
    public static final O c = new L(Path.class, "ENTRY_DELETE");
    public static final O d = new L(Path.class, "ENTRY_MODIFY");

    public static /* synthetic */ java.nio.file.StandardOpenOption a(StandardOpenOption standardOpenOption) {
        java.nio.file.StandardOpenOption standardOpenOption2;
        java.nio.file.StandardOpenOption standardOpenOption3;
        java.nio.file.StandardOpenOption standardOpenOption4;
        java.nio.file.StandardOpenOption standardOpenOption5;
        java.nio.file.StandardOpenOption standardOpenOption6;
        java.nio.file.StandardOpenOption standardOpenOption7;
        java.nio.file.StandardOpenOption standardOpenOption8;
        java.nio.file.StandardOpenOption standardOpenOption9;
        java.nio.file.StandardOpenOption standardOpenOption10;
        java.nio.file.StandardOpenOption standardOpenOption11;
        if (standardOpenOption == null) {
            return null;
        }
        if (standardOpenOption == StandardOpenOption.READ) {
            standardOpenOption11 = java.nio.file.StandardOpenOption.READ;
            return standardOpenOption11;
        } else if (standardOpenOption == StandardOpenOption.WRITE) {
            standardOpenOption10 = java.nio.file.StandardOpenOption.WRITE;
            return standardOpenOption10;
        } else if (standardOpenOption == StandardOpenOption.APPEND) {
            standardOpenOption9 = java.nio.file.StandardOpenOption.APPEND;
            return standardOpenOption9;
        } else if (standardOpenOption == StandardOpenOption.TRUNCATE_EXISTING) {
            standardOpenOption8 = java.nio.file.StandardOpenOption.TRUNCATE_EXISTING;
            return standardOpenOption8;
        } else if (standardOpenOption == StandardOpenOption.CREATE) {
            standardOpenOption7 = java.nio.file.StandardOpenOption.CREATE;
            return standardOpenOption7;
        } else if (standardOpenOption == StandardOpenOption.CREATE_NEW) {
            standardOpenOption6 = java.nio.file.StandardOpenOption.CREATE_NEW;
            return standardOpenOption6;
        } else if (standardOpenOption == StandardOpenOption.DELETE_ON_CLOSE) {
            standardOpenOption5 = java.nio.file.StandardOpenOption.DELETE_ON_CLOSE;
            return standardOpenOption5;
        } else if (standardOpenOption == StandardOpenOption.SPARSE) {
            standardOpenOption4 = java.nio.file.StandardOpenOption.SPARSE;
            return standardOpenOption4;
        } else if (standardOpenOption == StandardOpenOption.SYNC) {
            standardOpenOption3 = java.nio.file.StandardOpenOption.SYNC;
            return standardOpenOption3;
        } else {
            standardOpenOption2 = java.nio.file.StandardOpenOption.DSYNC;
            return standardOpenOption2;
        }
    }

    public static Object b(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Path) {
            return C.o((Path) obj);
        }
        if (A.m(obj)) {
            return B.o(A.d(obj));
        }
        return obj;
    }

    public static Class c(Class cls) {
        if (cls == null) {
            return null;
        }
        if (cls == j$.adapter.b.y()) {
            return InterfaceC0007e.class;
        }
        if (cls == InterfaceC0007e.class) {
            return j$.adapter.b.y();
        }
        if (cls == j$.adapter.b.A()) {
            return j$.nio.file.attribute.z.class;
        }
        if (cls == j$.nio.file.attribute.z.class) {
            return j$.adapter.b.A();
        }
        if (cls == j$.adapter.b.B()) {
            return j$.nio.file.attribute.v.class;
        }
        if (cls == j$.nio.file.attribute.v.class) {
            return j$.adapter.b.B();
        }
        if (cls == DosFileAttributeView.class) {
            return j$.adapter.b.C();
        }
        if (cls == j$.adapter.b.C()) {
            return DosFileAttributeView.class;
        }
        if (cls == j$.nio.file.attribute.C.class) {
            return j$.adapter.b.D();
        }
        if (cls == j$.adapter.b.D()) {
            return j$.nio.file.attribute.C.class;
        }
        if (cls == C0003a.class) {
            return j$.adapter.b.z();
        }
        if (cls == j$.adapter.b.z()) {
            return C0003a.class;
        }
        C0053e.a("java.nio.file.attribute.FileAttributeView", cls);
        throw null;
    }

    public static Class d(Class cls) {
        if (cls == null) {
            return null;
        }
        if (cls == j$.adapter.b.a()) {
            return BasicFileAttributes.class;
        }
        if (cls == BasicFileAttributes.class) {
            return j$.adapter.b.a();
        }
        if (cls == j$.adapter.b.r()) {
            return PosixFileAttributes.class;
        }
        if (cls == PosixFileAttributes.class) {
            return j$.adapter.b.r();
        }
        if (cls == j$.nio.file.attribute.j.class) {
            return j$.adapter.b.v();
        }
        if (cls == j$.adapter.b.v()) {
            return j$.nio.file.attribute.j.class;
        }
        C0053e.a("java.nio.file.attribute.BasicFileAttributes", cls);
        throw null;
    }

    public static Map e(Map map) {
        if (map != null && !map.isEmpty()) {
            HashMap hashMap = new HashMap();
            for (String str : map.keySet()) {
                hashMap.put(str, f(map.get(str)));
            }
            return hashMap;
        }
        return map;
    }

    public static Object f(Object obj) {
        if (j$.adapter.b.p(obj)) {
            try {
                return j$.nio.file.attribute.p.b(j$.adapter.b.i(obj));
            } catch (ClassCastException e) {
                C0053e.a("java.nio.file.attribute.FileTime", e);
                throw null;
            }
        } else if (obj instanceof j$.nio.file.attribute.x) {
            try {
                return j$.nio.file.attribute.p.d((j$.nio.file.attribute.x) obj);
            } catch (ClassCastException e2) {
                C0053e.a("java.nio.file.attribute.FileTime", e2);
                throw null;
            }
        } else {
            return obj;
        }
    }

    public static Set g(Set set) {
        if (set != null && !set.isEmpty()) {
            HashSet hashSet = new HashSet();
            Object next = set.iterator().next();
            if (next instanceof x) {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    try {
                        hashSet.add(w.a((x) it.next()));
                    } catch (ClassCastException e) {
                        C0053e.a("java.nio.file.OpenOption", e);
                        throw null;
                    }
                }
                return hashSet;
            } else if (j$.adapter.b.x(next)) {
                for (Object obj : set) {
                    try {
                        hashSet.add(v.a(j$.adapter.b.e(obj)));
                    } catch (ClassCastException e2) {
                        C0053e.a("java.nio.file.OpenOption", e2);
                        throw null;
                    }
                }
                return hashSet;
            } else {
                C0053e.a("java.nio.file.OpenOption", next.getClass());
                throw null;
            }
        }
        return set;
    }

    public static Set h(Set set) {
        PosixFilePermission posixFilePermission;
        PosixFilePermission posixFilePermission2;
        PosixFilePermission posixFilePermission3;
        PosixFilePermission posixFilePermission4;
        PosixFilePermission posixFilePermission5;
        PosixFilePermission posixFilePermission6;
        PosixFilePermission posixFilePermission7;
        PosixFilePermission posixFilePermission8;
        j$.nio.file.attribute.PosixFilePermission posixFilePermission9;
        PosixFilePermission posixFilePermission10;
        if (set != null && !set.isEmpty()) {
            HashSet hashSet = new HashSet();
            Object next = set.iterator().next();
            if (next instanceof j$.nio.file.attribute.PosixFilePermission) {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    try {
                        j$.nio.file.attribute.PosixFilePermission posixFilePermission11 = (j$.nio.file.attribute.PosixFilePermission) it.next();
                        if (posixFilePermission11 == null) {
                            posixFilePermission10 = null;
                        } else if (posixFilePermission11 == j$.nio.file.attribute.PosixFilePermission.OWNER_READ) {
                            posixFilePermission10 = PosixFilePermission.OWNER_READ;
                        } else {
                            posixFilePermission10 = posixFilePermission11 == j$.nio.file.attribute.PosixFilePermission.OWNER_WRITE ? PosixFilePermission.OWNER_WRITE : posixFilePermission11 == j$.nio.file.attribute.PosixFilePermission.OWNER_EXECUTE ? PosixFilePermission.OWNER_EXECUTE : posixFilePermission11 == j$.nio.file.attribute.PosixFilePermission.GROUP_READ ? PosixFilePermission.GROUP_READ : posixFilePermission11 == j$.nio.file.attribute.PosixFilePermission.GROUP_WRITE ? PosixFilePermission.GROUP_WRITE : posixFilePermission11 == j$.nio.file.attribute.PosixFilePermission.GROUP_EXECUTE ? PosixFilePermission.GROUP_EXECUTE : posixFilePermission11 == j$.nio.file.attribute.PosixFilePermission.OTHERS_READ ? PosixFilePermission.OTHERS_READ : posixFilePermission11 == j$.nio.file.attribute.PosixFilePermission.OTHERS_WRITE ? PosixFilePermission.OTHERS_WRITE : PosixFilePermission.OTHERS_EXECUTE;
                        }
                        hashSet.add(posixFilePermission10);
                    } catch (ClassCastException e) {
                        C0053e.a("java.nio.file.attribute.PosixFilePermission", e);
                        throw null;
                    }
                }
                return hashSet;
            } else if (j$.adapter.b.t(next)) {
                for (Object obj : set) {
                    try {
                        PosixFilePermission j = j$.adapter.b.j(obj);
                        if (j != null) {
                            posixFilePermission = PosixFilePermission.OWNER_READ;
                            if (j != posixFilePermission) {
                                posixFilePermission2 = PosixFilePermission.OWNER_WRITE;
                                if (j != posixFilePermission2) {
                                    posixFilePermission3 = PosixFilePermission.OWNER_EXECUTE;
                                    if (j != posixFilePermission3) {
                                        posixFilePermission4 = PosixFilePermission.GROUP_READ;
                                        if (j != posixFilePermission4) {
                                            posixFilePermission5 = PosixFilePermission.GROUP_WRITE;
                                            if (j != posixFilePermission5) {
                                                posixFilePermission6 = PosixFilePermission.GROUP_EXECUTE;
                                                if (j != posixFilePermission6) {
                                                    posixFilePermission7 = PosixFilePermission.OTHERS_READ;
                                                    if (j != posixFilePermission7) {
                                                        posixFilePermission8 = PosixFilePermission.OTHERS_WRITE;
                                                        if (j == posixFilePermission8) {
                                                            posixFilePermission9 = j$.nio.file.attribute.PosixFilePermission.OTHERS_WRITE;
                                                        } else {
                                                            posixFilePermission9 = j$.nio.file.attribute.PosixFilePermission.OTHERS_EXECUTE;
                                                        }
                                                    } else {
                                                        posixFilePermission9 = j$.nio.file.attribute.PosixFilePermission.OTHERS_READ;
                                                    }
                                                } else {
                                                    posixFilePermission9 = j$.nio.file.attribute.PosixFilePermission.GROUP_EXECUTE;
                                                }
                                            } else {
                                                posixFilePermission9 = j$.nio.file.attribute.PosixFilePermission.GROUP_WRITE;
                                            }
                                        } else {
                                            posixFilePermission9 = j$.nio.file.attribute.PosixFilePermission.GROUP_READ;
                                        }
                                    } else {
                                        posixFilePermission9 = j$.nio.file.attribute.PosixFilePermission.OWNER_EXECUTE;
                                    }
                                } else {
                                    posixFilePermission9 = j$.nio.file.attribute.PosixFilePermission.OWNER_WRITE;
                                }
                            } else {
                                posixFilePermission9 = j$.nio.file.attribute.PosixFilePermission.OWNER_READ;
                            }
                        } else {
                            posixFilePermission9 = null;
                        }
                        hashSet.add(posixFilePermission9);
                    } catch (ClassCastException e2) {
                        C0053e.a("java.nio.file.attribute.PosixFilePermission", e2);
                        throw null;
                    }
                }
                return hashSet;
            } else {
                C0053e.a("java.nio.file.attribute.PosixFilePermission", next.getClass());
                throw null;
            }
        }
        return set;
    }

    public static AbstractC0019j i() {
        return AbstractC0021l.a;
    }

    public static /* synthetic */ LinkOption[] j(java.nio.file.LinkOption[] linkOptionArr) {
        LinkOption linkOption;
        if (linkOptionArr == null) {
            return null;
        }
        int length = linkOptionArr.length;
        LinkOption[] linkOptionArr2 = new LinkOption[length];
        for (int i = 0; i < length; i++) {
            if (linkOptionArr[i] == null) {
                linkOption = null;
            } else {
                linkOption = LinkOption.NOFOLLOW_LINKS;
            }
            linkOptionArr2[i] = linkOption;
        }
        return linkOptionArr2;
    }

    public static O[] k(WatchEvent.Kind[] kindArr) {
        WatchEvent.Kind kind;
        WatchEvent.Kind kind2;
        WatchEvent.Kind kind3;
        WatchEvent.Kind kind4;
        O a2;
        if (kindArr == null) {
            return null;
        }
        int length = kindArr.length;
        O[] oArr = new O[length];
        for (int i = 0; i < length; i++) {
            WatchEvent.Kind kind5 = kindArr[i];
            if (kind5 != null) {
                kind = StandardWatchEventKinds.ENTRY_CREATE;
                if (kind5 != kind) {
                    kind2 = StandardWatchEventKinds.ENTRY_DELETE;
                    if (kind5 != kind2) {
                        kind3 = StandardWatchEventKinds.ENTRY_MODIFY;
                        if (kind5 != kind3) {
                            kind4 = StandardWatchEventKinds.OVERFLOW;
                            if (kind5 == kind4) {
                                a2 = a;
                            } else {
                                a2 = M.a(kind5);
                            }
                        } else {
                            a2 = d;
                        }
                    } else {
                        a2 = c;
                    }
                } else {
                    a2 = b;
                }
            } else {
                a2 = null;
            }
            oArr[i] = a2;
        }
        return oArr;
    }

    public static /* synthetic */ java.nio.file.LinkOption[] l(LinkOption[] linkOptionArr) {
        java.nio.file.LinkOption linkOption;
        if (linkOptionArr == null) {
            return null;
        }
        int length = linkOptionArr.length;
        java.nio.file.LinkOption[] linkOptionArr2 = new java.nio.file.LinkOption[length];
        for (int i = 0; i < length; i++) {
            if (linkOptionArr[i] != null) {
                linkOption = java.nio.file.LinkOption.NOFOLLOW_LINKS;
            } else {
                linkOption = null;
            }
            linkOptionArr2[i] = linkOption;
        }
        return linkOptionArr2;
    }

    public static WatchEvent.Kind[] m(O[] oArr) {
        WatchEvent.Kind a2;
        if (oArr == null) {
            return null;
        }
        int length = oArr.length;
        WatchEvent.Kind[] kindArr = new WatchEvent.Kind[length];
        for (int i = 0; i < length; i++) {
            O o = oArr[i];
            if (o == null) {
                a2 = null;
            } else if (o == b) {
                a2 = StandardWatchEventKinds.ENTRY_CREATE;
            } else {
                a2 = o == c ? StandardWatchEventKinds.ENTRY_DELETE : o == d ? StandardWatchEventKinds.ENTRY_MODIFY : o == a ? StandardWatchEventKinds.OVERFLOW : N.a(o);
            }
            kindArr[i] = a2;
        }
        return kindArr;
    }
}
