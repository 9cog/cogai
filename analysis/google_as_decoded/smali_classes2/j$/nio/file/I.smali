.class public final synthetic Lj$/nio/file/I;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lj$/nio/file/PathMatcher;


# instance fields
.field public final synthetic a:Ljava/nio/file/PathMatcher;


# direct methods
.method private synthetic constructor <init>(Ljava/nio/file/PathMatcher;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lj$/nio/file/I;->a:Ljava/nio/file/PathMatcher;

    return-void
.end method

.method public static synthetic a(Ljava/nio/file/PathMatcher;)Lj$/nio/file/PathMatcher;
    .locals 1

    .line 1
    if-nez p0, :cond_0

    const/4 p0, 0x0

    return-object p0

    :cond_0
    instance-of v0, p0, Lj$/nio/file/J;

    if-eqz v0, :cond_1

    check-cast p0, Lj$/nio/file/J;

    iget-object p0, p0, Lj$/nio/file/J;->a:Lj$/nio/file/PathMatcher;

    return-object p0

    :cond_1
    new-instance v0, Lj$/nio/file/I;

    invoke-direct {v0, p0}, Lj$/nio/file/I;-><init>(Ljava/nio/file/PathMatcher;)V

    return-object v0
.end method


# virtual methods
.method public final synthetic equals(Ljava/lang/Object;)Z
    .locals 2

    iget-object v0, p0, Lj$/nio/file/I;->a:Ljava/nio/file/PathMatcher;

    instance-of v1, p1, Lj$/nio/file/I;

    if-eqz v1, :cond_0

    check-cast p1, Lj$/nio/file/I;

    iget-object p1, p1, Lj$/nio/file/I;->a:Ljava/nio/file/PathMatcher;

    :cond_0
    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public final synthetic hashCode()I
    .locals 1

    iget-object v0, p0, Lj$/nio/file/I;->a:Ljava/nio/file/PathMatcher;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    return v0
.end method

.method public final synthetic matches(Lj$/nio/file/Path;)Z
    .locals 1

    iget-object v0, p0, Lj$/nio/file/I;->a:Ljava/nio/file/PathMatcher;

    invoke-static {p1}, Lj$/nio/file/C;->o(Lj$/nio/file/Path;)Ljava/nio/file/Path;

    move-result-object p1

    invoke-static {v0, p1}, Lj$/nio/file/A;->n(Ljava/nio/file/PathMatcher;Ljava/nio/file/Path;)Z

    move-result p1

    return p1
.end method
