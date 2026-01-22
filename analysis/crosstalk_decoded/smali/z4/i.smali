.class public final Lz4/i;
.super Lz4/j;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lz4/i$a;
    }
.end annotation


# direct methods
.method static synthetic a([SSII)I
    .locals 0

    invoke-static {p0, p1, p2, p3}, Lz4/i;->d([SSII)I

    move-result p0

    return p0
.end method

.method static synthetic b([SSII)I
    .locals 0

    invoke-static {p0, p1, p2, p3}, Lz4/i;->e([SSII)I

    move-result p0

    return p0
.end method

.method public static c(S)I
    .locals 0

    return p0
.end method

.method private static d([SSII)I
    .locals 1

    :goto_0
    if-ge p2, p3, :cond_1

    aget-short v0, p0, p2

    if-ne v0, p1, :cond_0

    return p2

    :cond_0
    add-int/lit8 p2, p2, 0x1

    goto :goto_0

    :cond_1
    const/4 p0, -0x1

    return p0
.end method

.method private static e([SSII)I
    .locals 1

    add-int/lit8 p3, p3, -0x1

    :goto_0
    if-lt p3, p2, :cond_1

    aget-short v0, p0, p3

    if-ne v0, p1, :cond_0

    return p3

    :cond_0
    add-int/lit8 p3, p3, -0x1

    goto :goto_0

    :cond_1
    const/4 p0, -0x1

    return p0
.end method

.method public static f(Ljava/util/Collection;)[S
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "+",
            "Ljava/lang/Number;",
            ">;)[S"
        }
    .end annotation

    instance-of v0, p0, Lz4/i$a;

    if-eqz v0, :cond_0

    check-cast p0, Lz4/i$a;

    invoke-virtual {p0}, Lz4/i$a;->o()[S

    move-result-object p0

    return-object p0

    :cond_0
    invoke-interface {p0}, Ljava/util/Collection;->toArray()[Ljava/lang/Object;

    move-result-object p0

    array-length v0, p0

    new-array v1, v0, [S

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v0, :cond_1

    aget-object v3, p0, v2

    invoke-static {v3}, Ly4/d;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->shortValue()S

    move-result v3

    aput-short v3, v1, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    return-object v1
.end method
