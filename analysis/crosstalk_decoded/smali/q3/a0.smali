.class final Lq3/a0;
.super Lq3/r1;
.source "SourceFile"


# instance fields
.field final synthetic e:Lq3/c0;


# direct methods
.method constructor <init>(Lq3/c0;)V
    .locals 0

    iput-object p1, p0, Lq3/a0;->e:Lq3/c0;

    invoke-direct {p0}, Lq3/r1;-><init>()V

    return-void
.end method


# virtual methods
.method public final contains(Ljava/lang/Object;)Z
    .locals 1

    iget-object v0, p0, Lq3/a0;->e:Lq3/c0;

    iget-object v0, v0, Lq3/c0;->g:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :try_start_0
    invoke-interface {v0, p1}, Ljava/util/Collection;->contains(Ljava/lang/Object;)Z

    move-result p1
    :try_end_0
    .catch Ljava/lang/ClassCastException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method final g()Ljava/util/Map;
    .locals 1

    iget-object v0, p0, Lq3/a0;->e:Lq3/c0;

    return-object v0
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 2

    new-instance v0, Lq3/b0;

    iget-object v1, p0, Lq3/a0;->e:Lq3/c0;

    invoke-direct {v0, v1}, Lq3/b0;-><init>(Lq3/c0;)V

    return-object v0
.end method

.method public final remove(Ljava/lang/Object;)Z
    .locals 1

    invoke-virtual {p0, p1}, Lq3/r1;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    check-cast p1, Ljava/util/Map$Entry;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, p0, Lq3/a0;->e:Lq3/c0;

    iget-object v0, v0, Lq3/c0;->h:Lq3/k0;

    invoke-interface {p1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object p1

    invoke-static {v0, p1}, Lq3/k0;->n(Lq3/k0;Ljava/lang/Object;)V

    const/4 p1, 0x1

    return p1
.end method
