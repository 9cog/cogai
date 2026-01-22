.class final Lq3/i0;
.super Lq3/g0;
.source "SourceFile"

# interfaces
.implements Ljava/util/ListIterator;


# instance fields
.field final synthetic h:Lq3/j0;


# direct methods
.method constructor <init>(Lq3/j0;)V
    .locals 0

    iput-object p1, p0, Lq3/i0;->h:Lq3/j0;

    invoke-direct {p0, p1}, Lq3/g0;-><init>(Lq3/h0;)V

    return-void
.end method

.method public constructor <init>(Lq3/j0;I)V
    .locals 1

    iput-object p1, p0, Lq3/i0;->h:Lq3/j0;

    iget-object v0, p1, Lq3/h0;->f:Ljava/util/Collection;

    check-cast v0, Ljava/util/List;

    invoke-interface {v0, p2}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    move-result-object p2

    invoke-direct {p0, p1, p2}, Lq3/g0;-><init>(Lq3/h0;Ljava/util/Iterator;)V

    return-void
.end method


# virtual methods
.method public final add(Ljava/lang/Object;)V
    .locals 2

    iget-object v0, p0, Lq3/i0;->h:Lq3/j0;

    invoke-virtual {v0}, Ljava/util/AbstractCollection;->isEmpty()Z

    move-result v0

    invoke-virtual {p0}, Lq3/g0;->b()V

    iget-object v1, p0, Lq3/g0;->e:Ljava/util/Iterator;

    check-cast v1, Ljava/util/ListIterator;

    invoke-interface {v1, p1}, Ljava/util/ListIterator;->add(Ljava/lang/Object;)V

    iget-object p1, p0, Lq3/i0;->h:Lq3/j0;

    iget-object p1, p1, Lq3/j0;->j:Lq3/k0;

    invoke-static {p1}, Lq3/k0;->i(Lq3/k0;)I

    move-result v1

    add-int/lit8 v1, v1, 0x1

    invoke-static {p1, v1}, Lq3/k0;->m(Lq3/k0;I)V

    if-eqz v0, :cond_0

    iget-object p1, p0, Lq3/i0;->h:Lq3/j0;

    invoke-virtual {p1}, Lq3/h0;->g()V

    :cond_0
    return-void
.end method

.method public final hasPrevious()Z
    .locals 1

    invoke-virtual {p0}, Lq3/g0;->b()V

    iget-object v0, p0, Lq3/g0;->e:Ljava/util/Iterator;

    check-cast v0, Ljava/util/ListIterator;

    invoke-interface {v0}, Ljava/util/ListIterator;->hasPrevious()Z

    move-result v0

    return v0
.end method

.method public final nextIndex()I
    .locals 1

    invoke-virtual {p0}, Lq3/g0;->b()V

    iget-object v0, p0, Lq3/g0;->e:Ljava/util/Iterator;

    check-cast v0, Ljava/util/ListIterator;

    invoke-interface {v0}, Ljava/util/ListIterator;->nextIndex()I

    move-result v0

    return v0
.end method

.method public final previous()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Lq3/g0;->b()V

    iget-object v0, p0, Lq3/g0;->e:Ljava/util/Iterator;

    check-cast v0, Ljava/util/ListIterator;

    invoke-interface {v0}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final previousIndex()I
    .locals 1

    invoke-virtual {p0}, Lq3/g0;->b()V

    iget-object v0, p0, Lq3/g0;->e:Ljava/util/Iterator;

    check-cast v0, Ljava/util/ListIterator;

    invoke-interface {v0}, Ljava/util/ListIterator;->previousIndex()I

    move-result v0

    return v0
.end method

.method public final set(Ljava/lang/Object;)V
    .locals 1

    invoke-virtual {p0}, Lq3/g0;->b()V

    iget-object v0, p0, Lq3/g0;->e:Ljava/util/Iterator;

    check-cast v0, Ljava/util/ListIterator;

    invoke-interface {v0, p1}, Ljava/util/ListIterator;->set(Ljava/lang/Object;)V

    return-void
.end method
