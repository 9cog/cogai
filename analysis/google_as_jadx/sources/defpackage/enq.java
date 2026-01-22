package defpackage;

import j$.nio.file.Files;
import j$.nio.file.LinkOption;
import j$.nio.file.Path;
import j$.nio.file.Paths;
import j$.nio.file.attribute.BasicFileAttributes;
import java.nio.file.DirectoryStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.PriorityQueue;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: enq  reason: default package */
/* loaded from: classes.dex */
public final class enq extends ofb implements ofx {
    final /* synthetic */ eno a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public enq(eno enoVar, oei oeiVar) {
        super(2, oeiVar);
        this.a = enoVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((enq) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        enn ennVar;
        obr.k(obj);
        ArrayList arrayList = new ArrayList();
        PriorityQueue priorityQueue = new PriorityQueue();
        priorityQueue.add(new enn(null, this.a.a, 0, ""));
        while (!priorityQueue.isEmpty() && (ennVar = (enn) priorityQueue.poll()) != null) {
            enr.a.l().v("Scanning: %s", ennVar);
            if (ennVar.c > this.a.b) {
                break;
            }
            arrayList.add(ennVar);
            try {
                Path path = Paths.get(ennVar.a(), new String[0]);
                ogo.d(path, "get(...)");
                DirectoryStream<Path> newDirectoryStream = Files.newDirectoryStream(path);
                ogo.d(newDirectoryStream, "newDirectoryStream(...)");
                Iterator<Path> it = newDirectoryStream.iterator();
                ogo.d(it, "iterator(...)");
                while (it.hasNext()) {
                    Path next = it.next();
                    ogo.d(next, "next(...)");
                    Path path2 = next;
                    BasicFileAttributes readAttributes = Files.readAttributes(path2, BasicFileAttributes.class, LinkOption.NOFOLLOW_LINKS);
                    ogo.d(readAttributes, "readAttributes(...)");
                    if (readAttributes.isRegularFile()) {
                        ennVar.e += readAttributes.size();
                    } else if (readAttributes.isDirectory()) {
                        String valueOf = String.valueOf(path2.getFileName());
                        ogo.e(valueOf, "childName");
                        priorityQueue.add(new enn(ennVar, ennVar.b, ennVar.c + 1, ennVar.d + "/" + valueOf));
                    }
                }
            } catch (Exception e) {
                ((lpe) ((lpe) enr.a.h()).i(e)).s("Fail to collect directory stats.");
            }
        }
        return arrayList;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new enq(this.a, oeiVar);
    }
}
