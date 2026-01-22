.class public final synthetic Lj$/nio/file/attribute/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/nio/file/attribute/DosFileAttributeView;


# instance fields
.field public final synthetic a:Lj$/nio/file/attribute/DosFileAttributeView;


# direct methods
.method private synthetic constructor <init>(Lj$/nio/file/attribute/DosFileAttributeView;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lj$/nio/file/attribute/i;->a:Lj$/nio/file/attribute/DosFileAttributeView;

    return-void
.end method

.method public static synthetic a(Lj$/nio/file/attribute/DosFileAttributeView;)Ljava/nio/file/attribute/DosFileAttributeView;
    .locals 1

    .line 1
    if-nez p0, :cond_0

    const/4 p0, 0x0

    return-object p0

    :cond_0
    instance-of v0, p0, Lj$/nio/file/attribute/h;

    if-eqz v0, :cond_1

    check-cast p0, Lj$/nio/file/attribute/h;

    iget-object p0, p0, Lj$/nio/file/attribute/h;->a:Ljava/nio/file/attribute/DosFileAttributeView;

    return-object p0

    :cond_1
    new-instance v0, Lj$/nio/file/attribute/i;

    invoke-direct {v0, p0}, Lj$/nio/file/attribute/i;-><init>(Lj$/nio/file/attribute/DosFileAttributeView;)V

    return-object v0
.end method


# virtual methods
.method public final synthetic equals(Ljava/lang/Object;)Z
    .locals 2

    iget-object v0, p0, Lj$/nio/file/attribute/i;->a:Lj$/nio/file/attribute/DosFileAttributeView;

    instance-of v1, p1, Lj$/nio/file/attribute/i;

    if-eqz v1, :cond_0

    check-cast p1, Lj$/nio/file/attribute/i;

    iget-object p1, p1, Lj$/nio/file/attribute/i;->a:Lj$/nio/file/attribute/DosFileAttributeView;

    :cond_0
    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public final synthetic hashCode()I
    .locals 1

    iget-object v0, p0, Lj$/nio/file/attribute/i;->a:Lj$/nio/file/attribute/DosFileAttributeView;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    return v0
.end method

.method public final synthetic name()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lj$/nio/file/attribute/i;->a:Lj$/nio/file/attribute/DosFileAttributeView;

    invoke-interface {v0}, Lj$/nio/file/attribute/FileAttributeView;->name()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final synthetic readAttributes()Ljava/nio/file/attribute/BasicFileAttributes;
    .locals 1

    .line 1
    iget-object v0, p0, Lj$/nio/file/attribute/i;->a:Lj$/nio/file/attribute/DosFileAttributeView;

    invoke-interface {v0}, Lj$/nio/file/attribute/e;->readAttributes()Lj$/nio/file/attribute/BasicFileAttributes;

    move-result-object v0

    invoke-static {v0}, Lj$/nio/file/attribute/g;->a(Lj$/nio/file/attribute/BasicFileAttributes;)Ljava/nio/file/attribute/BasicFileAttributes;

    move-result-object v0

    return-object v0
.end method

.method public final synthetic readAttributes()Ljava/nio/file/attribute/DosFileAttributes;
    .locals 1

    iget-object v0, p0, Lj$/nio/file/attribute/i;->a:Lj$/nio/file/attribute/DosFileAttributeView;

    invoke-interface {v0}, Lj$/nio/file/attribute/DosFileAttributeView;->readAttributes()Lj$/nio/file/attribute/j;

    move-result-object v0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    .line 2
    :cond_0
    iget-object v0, v0, Lj$/nio/file/attribute/j;->a:Ljava/nio/file/attribute/DosFileAttributes;

    :goto_0
    return-object v0
.end method

.method public final synthetic setArchive(Z)V
    .locals 1

    iget-object v0, p0, Lj$/nio/file/attribute/i;->a:Lj$/nio/file/attribute/DosFileAttributeView;

    invoke-interface {v0, p1}, Lj$/nio/file/attribute/DosFileAttributeView;->setArchive(Z)V

    return-void
.end method

.method public final synthetic setHidden(Z)V
    .locals 1

    iget-object v0, p0, Lj$/nio/file/attribute/i;->a:Lj$/nio/file/attribute/DosFileAttributeView;

    invoke-interface {v0, p1}, Lj$/nio/file/attribute/DosFileAttributeView;->setHidden(Z)V

    return-void
.end method

.method public final synthetic setReadOnly(Z)V
    .locals 1

    iget-object v0, p0, Lj$/nio/file/attribute/i;->a:Lj$/nio/file/attribute/DosFileAttributeView;

    invoke-interface {v0, p1}, Lj$/nio/file/attribute/DosFileAttributeView;->setReadOnly(Z)V

    return-void
.end method

.method public final synthetic setSystem(Z)V
    .locals 1

    iget-object v0, p0, Lj$/nio/file/attribute/i;->a:Lj$/nio/file/attribute/DosFileAttributeView;

    invoke-interface {v0, p1}, Lj$/nio/file/attribute/DosFileAttributeView;->setSystem(Z)V

    return-void
.end method

.method public final synthetic setTimes(Ljava/nio/file/attribute/FileTime;Ljava/nio/file/attribute/FileTime;Ljava/nio/file/attribute/FileTime;)V
    .locals 1

    iget-object v0, p0, Lj$/nio/file/attribute/i;->a:Lj$/nio/file/attribute/DosFileAttributeView;

    invoke-static {p1}, Lj$/nio/file/attribute/p;->b(Ljava/nio/file/attribute/FileTime;)Lj$/nio/file/attribute/x;

    move-result-object p1

    invoke-static {p2}, Lj$/nio/file/attribute/p;->b(Ljava/nio/file/attribute/FileTime;)Lj$/nio/file/attribute/x;

    move-result-object p2

    invoke-static {p3}, Lj$/nio/file/attribute/p;->b(Ljava/nio/file/attribute/FileTime;)Lj$/nio/file/attribute/x;

    move-result-object p3

    invoke-interface {v0, p1, p2, p3}, Lj$/nio/file/attribute/e;->a(Lj$/nio/file/attribute/x;Lj$/nio/file/attribute/x;Lj$/nio/file/attribute/x;)V

    return-void
.end method
