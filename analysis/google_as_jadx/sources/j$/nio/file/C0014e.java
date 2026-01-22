package j$.nio.file;

import java.nio.file.FileStore;
/* renamed from: j$.nio.file.e  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final /* synthetic */ class C0014e {
    public final /* synthetic */ FileStore a;

    private C0014e(FileStore fileStore) {
        this.a = fileStore;
    }

    public static /* synthetic */ C0014e a(FileStore fileStore) {
        if (fileStore == null) {
            return null;
        }
        return new C0014e(fileStore);
    }

    public final /* synthetic */ boolean equals(Object obj) {
        FileStore fileStore = this.a;
        if (obj instanceof C0014e) {
            obj = ((C0014e) obj).a;
        }
        return fileStore.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.a.hashCode();
    }
}
