.class public final synthetic Lj$/nio/file/N;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/nio/file/WatchEvent$Kind;


# instance fields
.field public final synthetic a:Lj$/nio/file/O;


# direct methods
.method private synthetic constructor <init>(Lj$/nio/file/O;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lj$/nio/file/N;->a:Lj$/nio/file/O;

    return-void
.end method

.method public static synthetic a(Lj$/nio/file/O;)Ljava/nio/file/WatchEvent$Kind;
    .locals 1

    .line 1
    if-nez p0, :cond_0

    const/4 p0, 0x0

    return-object p0

    :cond_0
    instance-of v0, p0, Lj$/nio/file/M;

    if-eqz v0, :cond_1

    check-cast p0, Lj$/nio/file/M;

    iget-object p0, p0, Lj$/nio/file/M;->a:Ljava/nio/file/WatchEvent$Kind;

    return-object p0

    :cond_1
    new-instance v0, Lj$/nio/file/N;

    invoke-direct {v0, p0}, Lj$/nio/file/N;-><init>(Lj$/nio/file/O;)V

    return-object v0
.end method


# virtual methods
.method public final synthetic equals(Ljava/lang/Object;)Z
    .locals 2

    iget-object v0, p0, Lj$/nio/file/N;->a:Lj$/nio/file/O;

    instance-of v1, p1, Lj$/nio/file/N;

    if-eqz v1, :cond_0

    check-cast p1, Lj$/nio/file/N;

    iget-object p1, p1, Lj$/nio/file/N;->a:Lj$/nio/file/O;

    :cond_0
    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public final synthetic hashCode()I
    .locals 1

    iget-object v0, p0, Lj$/nio/file/N;->a:Lj$/nio/file/O;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    return v0
.end method

.method public final synthetic name()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lj$/nio/file/N;->a:Lj$/nio/file/O;

    invoke-interface {v0}, Lj$/nio/file/O;->name()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final synthetic type()Ljava/lang/Class;
    .locals 1

    iget-object v0, p0, Lj$/nio/file/N;->a:Lj$/nio/file/O;

    invoke-interface {v0}, Lj$/nio/file/O;->type()Ljava/lang/Class;

    move-result-object v0

    return-object v0
.end method
