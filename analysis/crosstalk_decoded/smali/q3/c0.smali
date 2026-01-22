.class final Lq3/c0;
.super Lq3/u1;
.source "SourceFile"


# instance fields
.field final transient g:Ljava/util/Map;

.field final synthetic h:Lq3/k0;


# direct methods
.method constructor <init>(Lq3/k0;Ljava/util/Map;)V
    .locals 0

    iput-object p1, p0, Lq3/c0;->h:Lq3/k0;

    invoke-direct {p0}, Lq3/u1;-><init>()V

    iput-object p2, p0, Lq3/c0;->g:Ljava/util/Map;

    return-void
.end method


# virtual methods
.method protected final a()Ljava/util/Set;
    .locals 1

    new-instance v0, Lq3/a0;

    invoke-direct {v0, p0}, Lq3/a0;-><init>(Lq3/c0;)V

    return-object v0
.end method

.method public final b(Ljava/lang/Object;)Ljava/util/Collection;
    .locals 2

    iget-object v0, p0, Lq3/c0;->g:Ljava/util/Map;

    invoke-static {v0, p1}, Lq3/v1;->a(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Collection;

    if-nez v0, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    iget-object v1, p0, Lq3/c0;->h:Lq3/k0;

    invoke-virtual {v1, p1, v0}, Lq3/k0;->h(Ljava/lang/Object;Ljava/util/Collection;)Ljava/util/Collection;

    move-result-object p1

    return-object p1
.end method

.method public final clear()V
    .locals 3

    iget-object v0, p0, Lq3/c0;->g:Ljava/util/Map;

    iget-object v1, p0, Lq3/c0;->h:Lq3/k0;

    invoke-static {v1}, Lq3/k0;->l(Lq3/k0;)Ljava/util/Map;

    move-result-object v2

    if-ne v0, v2, :cond_0

    invoke-virtual {v1}, Lq3/k0;->o()V

    return-void

    :cond_0
    new-instance v0, Lq3/b0;

    invoke-direct {v0, p0}, Lq3/b0;-><init>(Lq3/c0;)V

    invoke-static {v0}, Lq3/o1;->a(Ljava/util/Iterator;)V

    return-void
.end method

.method public final containsKey(Ljava/lang/Object;)Z
    .locals 1

    iget-object v0, p0, Lq3/c0;->g:Ljava/util/Map;

    invoke-static {v0, p1}, Lq3/v1;->b(Ljava/util/Map;Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    if-eq p0, p1, :cond_1

    iget-object v0, p0, Lq3/c0;->g:Ljava/util/Map;

    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    return p1

    :cond_1
    :goto_0
    const/4 p1, 0x1

    return p1
.end method

.method public final bridge synthetic get(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    invoke-virtual {p0, p1}, Lq3/c0;->b(Ljava/lang/Object;)Ljava/util/Collection;

    move-result-object p1

    return-object p1
.end method

.method public final hashCode()I
    .locals 1

    iget-object v0, p0, Lq3/c0;->g:Ljava/util/Map;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    return v0
.end method

.method public final keySet()Ljava/util/Set;
    .locals 1

    iget-object v0, p0, Lq3/c0;->h:Lq3/k0;

    invoke-virtual {v0}, Lq3/m0;->c()Ljava/util/Set;

    move-result-object v0

    return-object v0
.end method

.method public final bridge synthetic remove(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    iget-object v0, p0, Lq3/c0;->g:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/Collection;

    if-nez p1, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    iget-object v0, p0, Lq3/c0;->h:Lq3/k0;

    invoke-virtual {v0}, Lq3/k0;->g()Ljava/util/Collection;

    move-result-object v0

    invoke-interface {v0, p1}, Ljava/util/Collection;->addAll(Ljava/util/Collection;)Z

    iget-object v1, p0, Lq3/c0;->h:Lq3/k0;

    invoke-static {v1}, Lq3/k0;->i(Lq3/k0;)I

    move-result v2

    invoke-interface {p1}, Ljava/util/Collection;->size()I

    move-result v3

    sub-int/2addr v2, v3

    invoke-static {v1, v2}, Lq3/k0;->m(Lq3/k0;I)V

    invoke-interface {p1}, Ljava/util/Collection;->clear()V

    return-object v0
.end method

.method public final size()I
    .locals 1

    iget-object v0, p0, Lq3/c0;->g:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->size()I

    move-result v0

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lq3/c0;->g:Ljava/util/Map;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
