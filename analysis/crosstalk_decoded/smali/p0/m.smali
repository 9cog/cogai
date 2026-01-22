.class public Lp0/m;
.super Lp0/e;
.source "SourceFile"


# instance fields
.field public w0:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lp0/e;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lp0/e;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lp0/m;->w0:Ljava/util/ArrayList;

    return-void
.end method


# virtual methods
.method public K0()V
    .locals 4

    iget-object v0, p0, Lp0/m;->w0:Ljava/util/ArrayList;

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_2

    iget-object v2, p0, Lp0/m;->w0:Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lp0/e;

    instance-of v3, v2, Lp0/m;

    if-eqz v3, :cond_1

    check-cast v2, Lp0/m;

    invoke-virtual {v2}, Lp0/m;->K0()V

    :cond_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_2
    return-void
.end method

.method public L0(Lp0/e;)V
    .locals 1

    iget-object v0, p0, Lp0/m;->w0:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Lp0/e;->w0(Lp0/e;)V

    return-void
.end method

.method public M0()V
    .locals 1

    iget-object v0, p0, Lp0/m;->w0:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    return-void
.end method

.method public Y()V
    .locals 1

    iget-object v0, p0, Lp0/m;->w0:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    invoke-super {p0}, Lp0/e;->Y()V

    return-void
.end method

.method public a(Lp0/e;)V
    .locals 1

    iget-object v0, p0, Lp0/m;->w0:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {p1}, Lp0/e;->G()Lp0/e;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Lp0/e;->G()Lp0/e;

    move-result-object v0

    check-cast v0, Lp0/m;

    invoke-virtual {v0, p1}, Lp0/m;->L0(Lp0/e;)V

    :cond_0
    invoke-virtual {p1, p0}, Lp0/e;->w0(Lp0/e;)V

    return-void
.end method

.method public a0(Lo0/c;)V
    .locals 3

    invoke-super {p0, p1}, Lp0/e;->a0(Lo0/c;)V

    iget-object v0, p0, Lp0/m;->w0:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_0

    iget-object v2, p0, Lp0/m;->w0:Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lp0/e;

    invoke-virtual {v2, p1}, Lp0/e;->a0(Lo0/c;)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method
