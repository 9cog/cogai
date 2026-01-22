package j$.nio.file.attribute;
/* loaded from: classes2.dex */
public interface DosFileAttributeView extends InterfaceC0007e {
    @Override // j$.nio.file.attribute.InterfaceC0007e
    j readAttributes();

    void setArchive(boolean z);

    void setHidden(boolean z);

    void setReadOnly(boolean z);

    void setSystem(boolean z);
}
