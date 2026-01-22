.class public final Lfso;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public a:Z

.field public b:Ljava/lang/String;

.field public c:Z

.field public d:Z

.field public e:Ljava/util/List;

.field public f:Z

.field public g:Lfsx;

.field public h:Z

.field public i:Z

.field public j:Lfsr;

.field public k:Z

.field public l:Ljava/lang/String;

.field public m:Z

.field public n:Lfsw;

.field public o:Ldoz;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Landroid/os/Bundle;)V
    .locals 9

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v0, "id"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-nez v1, :cond_0

    iput-boolean v2, p0, Lfso;->a:Z

    goto :goto_0

    .line 3
    :cond_0
    iput-boolean v3, p0, Lfso;->a:Z

    .line 4
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lfso;->b:Ljava/lang/String;

    .line 5
    :goto_0
    const-string v0, "success"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_1

    .line 6
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    move-result v0

    iput-boolean v0, p0, Lfso;->c:Z

    .line 7
    :cond_1
    const-string v0, "entities"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    const/4 v4, 0x0

    if-nez v1, :cond_2

    iput-boolean v2, p0, Lfso;->d:Z

    goto :goto_3

    .line 8
    :cond_2
    iput-boolean v3, p0, Lfso;->d:Z

    .line 9
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelableArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object v0

    if-nez v0, :cond_3

    iput-object v4, p0, Lfso;->e:Ljava/util/List;

    goto :goto_3

    :cond_3
    new-instance v1, Ljava/util/ArrayList;

    .line 10
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v5

    invoke-direct {v1, v5}, Ljava/util/ArrayList;-><init>(I)V

    iput-object v1, p0, Lfso;->e:Ljava/util/List;

    .line 11
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    move v5, v2

    :goto_1
    if-ge v5, v1, :cond_5

    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    .line 12
    check-cast v6, Landroid/os/Bundle;

    if-nez v6, :cond_4

    iget-object v6, p0, Lfso;->e:Ljava/util/List;

    .line 13
    invoke-interface {v6, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_4
    iget-object v7, p0, Lfso;->e:Ljava/util/List;

    new-instance v8, Lfsp;

    .line 14
    invoke-direct {v8, v6}, Lfsp;-><init>(Landroid/os/Bundle;)V

    .line 15
    invoke-interface {v7, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :goto_2
    add-int/lit8 v5, v5, 0x1

    goto :goto_1

    .line 16
    :cond_5
    :goto_3
    const-string v0, "stats"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_6

    iput-boolean v2, p0, Lfso;->f:Z

    goto :goto_4

    .line 17
    :cond_6
    iput-boolean v3, p0, Lfso;->f:Z

    .line 18
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    if-nez v0, :cond_7

    iput-object v4, p0, Lfso;->g:Lfsx;

    goto :goto_4

    :cond_7
    new-instance v1, Lfsx;

    .line 19
    invoke-direct {v1, v0}, Lfsx;-><init>(Landroid/os/Bundle;)V

    iput-object v1, p0, Lfso;->g:Lfsx;

    .line 20
    :goto_4
    const-string v0, "debugInfo"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_8

    iput-boolean v2, p0, Lfso;->h:Z

    goto :goto_5

    .line 21
    :cond_8
    iput-boolean v3, p0, Lfso;->h:Z

    .line 22
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    if-nez v0, :cond_9

    iput-object v4, p0, Lfso;->o:Ldoz;

    goto :goto_5

    :cond_9
    new-instance v0, Ldoz;

    invoke-direct {v0}, Ldoz;-><init>()V

    iput-object v0, p0, Lfso;->o:Ldoz;

    .line 23
    :goto_5
    const-string v0, "extrasInfo"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_a

    iput-boolean v2, p0, Lfso;->i:Z

    goto :goto_6

    .line 24
    :cond_a
    iput-boolean v3, p0, Lfso;->i:Z

    .line 25
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    if-nez v0, :cond_b

    iput-object v4, p0, Lfso;->j:Lfsr;

    goto :goto_6

    :cond_b
    new-instance v1, Lfsr;

    .line 26
    invoke-direct {v1, v0}, Lfsr;-><init>(Landroid/os/Bundle;)V

    iput-object v1, p0, Lfso;->j:Lfsr;

    .line 27
    :goto_6
    const-string v0, "opaquePayload"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_c

    iput-boolean v2, p0, Lfso;->k:Z

    goto :goto_7

    .line 28
    :cond_c
    iput-boolean v3, p0, Lfso;->k:Z

    .line 29
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lfso;->l:Ljava/lang/String;

    .line 30
    :goto_7
    const-string v0, "setupInfo"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_d

    iput-boolean v2, p0, Lfso;->m:Z

    return-void

    :cond_d
    iput-boolean v3, p0, Lfso;->m:Z

    .line 31
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object p1

    if-nez p1, :cond_e

    iput-object v4, p0, Lfso;->n:Lfsw;

    return-void

    :cond_e
    new-instance v0, Lfsw;

    .line 32
    invoke-direct {v0, p1}, Lfsw;-><init>(Landroid/os/Bundle;)V

    iput-object v0, p0, Lfso;->n:Lfsw;

    return-void
.end method
