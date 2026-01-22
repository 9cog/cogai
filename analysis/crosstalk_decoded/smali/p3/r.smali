.class public abstract Lp3/r;
.super Lp3/k;
.source "SourceFile"

# interfaces
.implements Ljava/util/Set;


# instance fields
.field private transient f:Lp3/n;


# direct methods
.method constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lp3/k;-><init>()V

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-eq p1, p0, :cond_3

    const/4 v1, 0x0

    if-ne p1, p0, :cond_0

    goto :goto_1

    :cond_0
    instance-of v2, p1, Ljava/util/Set;

    if-eqz v2, :cond_2

    check-cast p1, Ljava/util/Set;

    :try_start_0
    invoke-interface {p0}, Ljava/util/Set;->size()I

    move-result v2

    invoke-interface {p1}, Ljava/util/Set;->size()I

    move-result v3

    if-ne v2, v3, :cond_2

    invoke-interface {p0, p1}, Ljava/util/Set;->containsAll(Ljava/util/Collection;)Z

    move-result p1
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/ClassCastException; {:try_start_0 .. :try_end_0} :catch_0

    if-nez p1, :cond_1

    goto :goto_0

    :cond_1
    return v0

    :catch_0
    :cond_2
    :goto_0
    const/4 v0, 0x0

    :cond_3
    :goto_1
    return v0
.end method

.method public final hashCode()I
    .locals 1

    invoke-static {p0}, Lp3/z;->a(Ljava/util/Set;)I

    move-result v0

    return v0
.end method

.method public final u()Lp3/n;
    .locals 1

    iget-object v0, p0, Lp3/r;->f:Lp3/n;

    if-nez v0, :cond_0

    invoke-virtual {p0}, Lp3/r;->v()Lp3/n;

    move-result-object v0

    iput-object v0, p0, Lp3/r;->f:Lp3/n;

    :cond_0
    return-object v0
.end method

.method v()Lp3/n;
    .locals 2

    invoke-virtual {p0}, Lp3/k;->toArray()[Ljava/lang/Object;

    move-result-object v0

    sget v1, Lp3/n;->g:I

    array-length v1, v0

    invoke-static {v0, v1}, Lp3/n;->v([Ljava/lang/Object;I)Lp3/n;

    move-result-object v0

    return-object v0
.end method
