package j$.nio.file.attribute;

import java.nio.file.attribute.DosFileAttributes;
/* renamed from: j$.nio.file.attribute.h */
/* loaded from: classes2.dex */
public final /* synthetic */ class C0010h implements DosFileAttributeView {
    public final /* synthetic */ java.nio.file.attribute.DosFileAttributeView a;

    private /* synthetic */ C0010h(java.nio.file.attribute.DosFileAttributeView dosFileAttributeView) {
        this.a = dosFileAttributeView;
    }

    public static /* synthetic */ DosFileAttributeView c(java.nio.file.attribute.DosFileAttributeView dosFileAttributeView) {
        if (dosFileAttributeView == null) {
            return null;
        }
        return dosFileAttributeView instanceof i ? ((i) dosFileAttributeView).a : new C0010h(dosFileAttributeView);
    }

    @Override // j$.nio.file.attribute.InterfaceC0007e
    public final /* synthetic */ void a(x xVar, x xVar2, x xVar3) {
        this.a.setTimes(p.d(xVar), p.d(xVar2), p.d(xVar3));
    }

    public final /* synthetic */ boolean equals(Object obj) {
        java.nio.file.attribute.DosFileAttributeView dosFileAttributeView = this.a;
        if (obj instanceof C0010h) {
            obj = ((C0010h) obj).a;
        }
        return dosFileAttributeView.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.a.hashCode();
    }

    @Override // j$.nio.file.attribute.FileAttributeView
    public final /* synthetic */ String name() {
        String name;
        name = this.a.name();
        return name;
    }

    @Override // j$.nio.file.attribute.InterfaceC0007e
    public final /* synthetic */ BasicFileAttributes readAttributes() {
        java.nio.file.attribute.BasicFileAttributes readAttributes;
        readAttributes = this.a.readAttributes();
        return C0008f.a(readAttributes);
    }

    @Override // j$.nio.file.attribute.DosFileAttributeView
    public final /* synthetic */ void setArchive(boolean z) {
        this.a.setArchive(z);
    }

    @Override // j$.nio.file.attribute.DosFileAttributeView
    public final /* synthetic */ void setHidden(boolean z) {
        this.a.setHidden(z);
    }

    @Override // j$.nio.file.attribute.DosFileAttributeView
    public final /* synthetic */ void setReadOnly(boolean z) {
        this.a.setReadOnly(z);
    }

    @Override // j$.nio.file.attribute.DosFileAttributeView
    public final /* synthetic */ void setSystem(boolean z) {
        this.a.setSystem(z);
    }

    @Override // j$.nio.file.attribute.DosFileAttributeView, j$.nio.file.attribute.InterfaceC0007e
    public final /* synthetic */ j readAttributes() {
        DosFileAttributes readAttributes;
        readAttributes = this.a.readAttributes();
        return j.a(readAttributes);
    }
}
