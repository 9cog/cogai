.class public final Lfrq;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public A:I

.field public B:I

.field public C:I

.field public a:Z

.field public b:Z

.field public c:Lfsp;

.field public d:Z

.field public e:Ljava/util/List;

.field public f:Z

.field public g:Lfsl;

.field public h:Z

.field public i:I

.field public j:Z

.field public k:Lfsc;

.field public l:Z

.field public m:Ljava/lang/String;

.field public n:Z

.field public o:Ljava/lang/String;

.field public p:Z

.field public q:Ljava/lang/String;

.field public r:Z

.field public s:Ljava/lang/String;

.field public t:Z

.field public u:Ljava/lang/String;

.field public v:Z

.field public w:Ljava/util/List;

.field public x:Z

.field public y:Lfrs;

.field public z:Z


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

    const-string v0, "selectionType"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-nez v1, :cond_0

    iput-boolean v3, p0, Lfrq;->a:Z

    goto :goto_1

    .line 3
    :cond_0
    iput-boolean v2, p0, Lfrq;->a:Z

    .line 4
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    if-nez v0, :cond_1

    iput v3, p0, Lfrq;->A:I

    goto :goto_0

    .line 5
    :cond_1
    invoke-static {v0}, Ldor;->L(Landroid/os/Bundle;)I

    move-result v0

    iput v0, p0, Lfrq;->A:I

    if-nez v0, :cond_2

    .line 6
    :goto_0
    iput-boolean v3, p0, Lfrq;->a:Z

    .line 7
    :cond_2
    :goto_1
    const-string v0, "selectedEntity"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    const/4 v4, 0x0

    if-nez v1, :cond_3

    iput-boolean v3, p0, Lfrq;->b:Z

    goto :goto_2

    .line 8
    :cond_3
    iput-boolean v2, p0, Lfrq;->b:Z

    .line 9
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    if-nez v0, :cond_4

    iput-object v4, p0, Lfrq;->c:Lfsp;

    goto :goto_2

    :cond_4
    new-instance v1, Lfsp;

    .line 10
    invoke-direct {v1, v0}, Lfsp;-><init>(Landroid/os/Bundle;)V

    iput-object v1, p0, Lfrq;->c:Lfsp;

    .line 11
    :goto_2
    const-string v0, "actionShown"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_5

    iput-boolean v3, p0, Lfrq;->d:Z

    goto :goto_5

    .line 12
    :cond_5
    iput-boolean v2, p0, Lfrq;->d:Z

    .line 13
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelableArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object v0

    if-nez v0, :cond_6

    iput-object v4, p0, Lfrq;->e:Ljava/util/List;

    goto :goto_5

    :cond_6
    new-instance v1, Ljava/util/ArrayList;

    .line 14
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v5

    invoke-direct {v1, v5}, Ljava/util/ArrayList;-><init>(I)V

    iput-object v1, p0, Lfrq;->e:Ljava/util/List;

    .line 15
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    move v5, v3

    :goto_3
    if-ge v5, v1, :cond_8

    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    .line 16
    check-cast v6, Landroid/os/Bundle;

    if-nez v6, :cond_7

    iget-object v6, p0, Lfrq;->e:Ljava/util/List;

    .line 17
    invoke-interface {v6, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_4

    :cond_7
    iget-object v7, p0, Lfrq;->e:Ljava/util/List;

    new-instance v8, Lfsl;

    .line 18
    invoke-direct {v8, v6}, Lfsl;-><init>(Landroid/os/Bundle;)V

    .line 19
    invoke-interface {v7, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :goto_4
    add-int/lit8 v5, v5, 0x1

    goto :goto_3

    .line 20
    :cond_8
    :goto_5
    const-string v0, "invokedAction"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_9

    iput-boolean v3, p0, Lfrq;->f:Z

    goto :goto_6

    .line 21
    :cond_9
    iput-boolean v2, p0, Lfrq;->f:Z

    .line 22
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    if-nez v0, :cond_a

    iput-object v4, p0, Lfrq;->g:Lfsl;

    goto :goto_6

    :cond_a
    new-instance v1, Lfsl;

    .line 23
    invoke-direct {v1, v0}, Lfsl;-><init>(Landroid/os/Bundle;)V

    iput-object v1, p0, Lfrq;->g:Lfsl;

    .line 24
    :goto_6
    const-string v0, "userInteraction"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_b

    iput-boolean v3, p0, Lfrq;->h:Z

    goto :goto_8

    .line 25
    :cond_b
    iput-boolean v2, p0, Lfrq;->h:Z

    .line 26
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    if-nez v0, :cond_c

    iput v3, p0, Lfrq;->B:I

    goto :goto_7

    :cond_c
    const-string v1, "value"

    .line 27
    invoke-virtual {v0, v1}, Landroid/os/Bundle;->getInt(Ljava/lang/String;)I

    move-result v0

    invoke-static {v0}, Lfss;->b(I)I

    move-result v0

    iput v0, p0, Lfrq;->B:I

    if-nez v0, :cond_d

    .line 28
    :goto_7
    iput-boolean v3, p0, Lfrq;->h:Z

    .line 29
    :cond_d
    :goto_8
    const-string v0, "actionPresentationMode"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_e

    .line 30
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getInt(Ljava/lang/String;)I

    move-result v0

    iput v0, p0, Lfrq;->i:I

    .line 31
    :cond_e
    const-string v0, "selection"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_f

    iput-boolean v3, p0, Lfrq;->j:Z

    goto :goto_9

    .line 32
    :cond_f
    iput-boolean v2, p0, Lfrq;->j:Z

    .line 33
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    if-nez v0, :cond_10

    iput-object v4, p0, Lfrq;->k:Lfsc;

    goto :goto_9

    :cond_10
    new-instance v1, Lfsc;

    .line 34
    invoke-direct {v1, v0}, Lfsc;-><init>(Landroid/os/Bundle;)V

    iput-object v1, p0, Lfrq;->k:Lfsc;

    .line 35
    :goto_9
    const-string v0, "overviewSessionId"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_11

    iput-boolean v3, p0, Lfrq;->l:Z

    goto :goto_a

    .line 36
    :cond_11
    iput-boolean v2, p0, Lfrq;->l:Z

    .line 37
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lfrq;->m:Ljava/lang/String;

    .line 38
    :goto_a
    const-string v0, "taskSnapshotSessionId"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_12

    iput-boolean v3, p0, Lfrq;->n:Z

    goto :goto_b

    .line 39
    :cond_12
    iput-boolean v2, p0, Lfrq;->n:Z

    .line 40
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lfrq;->o:Ljava/lang/String;

    .line 41
    :goto_b
    const-string v0, "interactionSessionId"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_13

    iput-boolean v3, p0, Lfrq;->p:Z

    goto :goto_c

    .line 42
    :cond_13
    iput-boolean v2, p0, Lfrq;->p:Z

    .line 43
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lfrq;->q:Ljava/lang/String;

    .line 44
    :goto_c
    const-string v0, "selectionSessionId"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_14

    iput-boolean v3, p0, Lfrq;->r:Z

    goto :goto_d

    .line 45
    :cond_14
    iput-boolean v2, p0, Lfrq;->r:Z

    .line 46
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lfrq;->s:Ljava/lang/String;

    .line 47
    :goto_d
    const-string v0, "verticalTypeName"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_15

    iput-boolean v3, p0, Lfrq;->t:Z

    goto :goto_e

    .line 48
    :cond_15
    iput-boolean v2, p0, Lfrq;->t:Z

    .line 49
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lfrq;->u:Ljava/lang/String;

    .line 50
    :goto_e
    const-string v0, "actionMenuItems"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_16

    iput-boolean v3, p0, Lfrq;->v:Z

    goto :goto_11

    .line 51
    :cond_16
    iput-boolean v2, p0, Lfrq;->v:Z

    .line 52
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelableArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object v0

    if-nez v0, :cond_17

    iput-object v4, p0, Lfrq;->w:Ljava/util/List;

    goto :goto_11

    :cond_17
    new-instance v1, Ljava/util/ArrayList;

    .line 53
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v5

    invoke-direct {v1, v5}, Ljava/util/ArrayList;-><init>(I)V

    iput-object v1, p0, Lfrq;->w:Ljava/util/List;

    .line 54
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    move v5, v3

    :goto_f
    if-ge v5, v1, :cond_19

    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    .line 55
    check-cast v6, Landroid/os/Bundle;

    if-nez v6, :cond_18

    iget-object v6, p0, Lfrq;->w:Ljava/util/List;

    .line 56
    invoke-interface {v6, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_10

    :cond_18
    iget-object v7, p0, Lfrq;->w:Ljava/util/List;

    new-instance v8, Lfrs;

    .line 57
    invoke-direct {v8, v6}, Lfrs;-><init>(Landroid/os/Bundle;)V

    .line 58
    invoke-interface {v7, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :goto_10
    add-int/lit8 v5, v5, 0x1

    goto :goto_f

    .line 59
    :cond_19
    :goto_11
    const-string v0, "invokedActionMenuItem"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_1a

    iput-boolean v3, p0, Lfrq;->x:Z

    goto :goto_12

    .line 60
    :cond_1a
    iput-boolean v2, p0, Lfrq;->x:Z

    .line 61
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    if-nez v0, :cond_1b

    iput-object v4, p0, Lfrq;->y:Lfrs;

    goto :goto_12

    :cond_1b
    new-instance v1, Lfrs;

    .line 62
    invoke-direct {v1, v0}, Lfrs;-><init>(Landroid/os/Bundle;)V

    iput-object v1, p0, Lfrq;->y:Lfrs;

    .line 63
    :goto_12
    const-string v0, "interactionType"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_1c

    iput-boolean v3, p0, Lfrq;->z:Z

    return-void

    :cond_1c
    iput-boolean v2, p0, Lfrq;->z:Z

    .line 64
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object p1

    if-nez p1, :cond_1d

    iput v3, p0, Lfrq;->C:I

    goto :goto_13

    .line 65
    :cond_1d
    invoke-static {p1}, Ldoz;->aB(Landroid/os/Bundle;)I

    move-result p1

    iput p1, p0, Lfrq;->C:I

    if-eqz p1, :cond_1e

    return-void

    .line 66
    :cond_1e
    :goto_13
    iput-boolean v3, p0, Lfrq;->z:Z

    return-void
.end method
