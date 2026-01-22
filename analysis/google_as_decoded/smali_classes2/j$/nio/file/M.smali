.class public final synthetic Lj$/nio/file/M;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lj$/nio/file/O;


# instance fields
.field public final synthetic a:Ljava/nio/file/WatchEvent$Kind;


# direct methods
.method private synthetic constructor <init>(Ljava/nio/file/WatchEvent$Kind;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lj$/nio/file/M;->a:Ljava/nio/file/WatchEvent$Kind;

    return-void
.end method

.method public static synthetic a(Ljava/nio/file/WatchEvent$Kind;)Lj$/nio/file/O;
    .locals 1

    .line 1
    if-nez p0, :cond_0

    const/4 p0, 0x0

    return-object p0

    :cond_0
    instance-of v0, p0, Lj$/nio/file/N;

    if-eqz v0, :cond_1

    check-cast p0, Lj$/nio/file/N;

    iget-object p0, p0, Lj$/nio/file/N;->a:Lj$/nio/file/O;

    return-object p0

    :cond_1
    new-instance v0, Lj$/nio/file/M;

    invoke-direct {v0, p0}, Lj$/nio/file/M;-><init>(Ljava/nio/file/WatchEvent$Kind;)V

    return-object v0
.end method


# virtual methods
.method public final synthetic equals(Ljava/lang/Object;)Z
    .locals 2

    iget-object v0, p0, Lj$/nio/file/M;->a:Ljava/nio/file/WatchEvent$Kind;

    instance-of v1, p1, Lj$/nio/file/M;

    if-eqz v1, :cond_0

    check-cast p1, Lj$/nio/file/M;

    iget-object p1, p1, Lj$/nio/file/M;->a:Ljava/nio/file/WatchEvent$Kind;

    :cond_0
    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public final synthetic hashCode()I
    .locals 1

    iget-object v0, p0, Lj$/nio/file/M;->a:Ljava/nio/file/WatchEvent$Kind;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    return v0
.end method

.method public final synthetic name()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lj$/nio/file/M;->a:Ljava/nio/file/WatchEvent$Kind;

    invoke-static {v0}, Lj$/nio/file/A;->b(Ljava/nio/file/WatchEvent$Kind;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final synthetic type()Ljava/lang/Class;
    .locals 1

    iget-object v0, p0, Lj$/nio/file/M;->a:Ljava/nio/file/WatchEvent$Kind;

    invoke-static {v0}, Lj$/nio/file/A;->a(Ljava/nio/file/WatchEvent$Kind;)Ljava/lang/Class;

    move-result-object v0

    return-object v0
.end method
