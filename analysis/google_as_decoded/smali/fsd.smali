.class public final Lfsd;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public a:Z

.field public b:Z

.field public c:Lfsp;

.field public d:Z

.field public e:Lfsc;

.field public f:Z

.field public g:I

.field public h:Z

.field public i:Ljava/lang/String;

.field public j:Z

.field public k:Ljava/lang/String;

.field public l:Z

.field public m:Ljava/lang/String;

.field public n:Z

.field public o:Ljava/lang/String;

.field public p:Z

.field public q:Lfrm;

.field public r:Z

.field public s:Z

.field public t:Ljava/lang/String;

.field public u:I

.field public v:I

.field public w:I


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Landroid/os/Bundle;)V
    .locals 5

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v0, "type"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-nez v1, :cond_0

    iput-boolean v3, p0, Lfsd;->a:Z

    goto :goto_1

    .line 3
    :cond_0
    iput-boolean v2, p0, Lfsd;->a:Z

    .line 4
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    if-nez v0, :cond_1

    iput v3, p0, Lfsd;->u:I

    goto :goto_0

    .line 5
    :cond_1
    invoke-static {v0}, Ldor;->L(Landroid/os/Bundle;)I

    move-result v0

    iput v0, p0, Lfsd;->u:I

    if-nez v0, :cond_2

    .line 6
    :goto_0
    iput-boolean v3, p0, Lfsd;->a:Z

    .line 7
    :cond_2
    :goto_1
    const-string v0, "selectedEntity"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    const/4 v4, 0x0

    if-nez v1, :cond_3

    iput-boolean v3, p0, Lfsd;->b:Z

    goto :goto_2

    .line 8
    :cond_3
    iput-boolean v2, p0, Lfsd;->b:Z

    .line 9
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    if-nez v0, :cond_4

    iput-object v4, p0, Lfsd;->c:Lfsp;

    goto :goto_2

    :cond_4
    new-instance v1, Lfsp;

    .line 10
    invoke-direct {v1, v0}, Lfsp;-><init>(Landroid/os/Bundle;)V

    iput-object v1, p0, Lfsd;->c:Lfsp;

    .line 11
    :goto_2
    const-string v0, "selection"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_5

    iput-boolean v3, p0, Lfsd;->d:Z

    goto :goto_3

    .line 12
    :cond_5
    iput-boolean v2, p0, Lfsd;->d:Z

    .line 13
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    if-nez v0, :cond_6

    iput-object v4, p0, Lfsd;->e:Lfsc;

    goto :goto_3

    :cond_6
    new-instance v1, Lfsc;

    .line 14
    invoke-direct {v1, v0}, Lfsc;-><init>(Landroid/os/Bundle;)V

    iput-object v1, p0, Lfsd;->e:Lfsc;

    .line 15
    :goto_3
    const-string v0, "userInteraction"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_7

    iput-boolean v3, p0, Lfsd;->f:Z

    goto :goto_5

    .line 16
    :cond_7
    iput-boolean v2, p0, Lfsd;->f:Z

    .line 17
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    if-nez v0, :cond_8

    iput v3, p0, Lfsd;->v:I

    goto :goto_4

    :cond_8
    const-string v1, "value"

    .line 18
    invoke-virtual {v0, v1}, Landroid/os/Bundle;->getInt(Ljava/lang/String;)I

    move-result v0

    invoke-static {v0}, Lfss;->d(I)I

    move-result v0

    iput v0, p0, Lfsd;->v:I

    if-nez v0, :cond_9

    .line 19
    :goto_4
    iput-boolean v3, p0, Lfsd;->f:Z

    .line 20
    :cond_9
    :goto_5
    const-string v0, "selectionPresentationMode"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_a

    .line 21
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getInt(Ljava/lang/String;)I

    move-result v0

    iput v0, p0, Lfsd;->g:I

    .line 22
    :cond_a
    const-string v0, "overviewSessionId"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_b

    iput-boolean v3, p0, Lfsd;->h:Z

    goto :goto_6

    .line 23
    :cond_b
    iput-boolean v2, p0, Lfsd;->h:Z

    .line 24
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lfsd;->i:Ljava/lang/String;

    .line 25
    :goto_6
    const-string v0, "taskSnapshotSessionId"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_c

    iput-boolean v3, p0, Lfsd;->j:Z

    goto :goto_7

    .line 26
    :cond_c
    iput-boolean v2, p0, Lfsd;->j:Z

    .line 27
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lfsd;->k:Ljava/lang/String;

    .line 28
    :goto_7
    const-string v0, "interactionSessionId"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_d

    iput-boolean v3, p0, Lfsd;->l:Z

    goto :goto_8

    .line 29
    :cond_d
    iput-boolean v2, p0, Lfsd;->l:Z

    .line 30
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lfsd;->m:Ljava/lang/String;

    .line 31
    :goto_8
    const-string v0, "selectionSessionId"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_e

    iput-boolean v3, p0, Lfsd;->n:Z

    goto :goto_9

    .line 32
    :cond_e
    iput-boolean v2, p0, Lfsd;->n:Z

    .line 33
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lfsd;->o:Ljava/lang/String;

    .line 34
    :goto_9
    const-string v0, "screenContents"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_f

    iput-boolean v3, p0, Lfsd;->p:Z

    goto :goto_a

    .line 35
    :cond_f
    iput-boolean v2, p0, Lfsd;->p:Z

    .line 36
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    if-nez v0, :cond_10

    iput-object v4, p0, Lfsd;->q:Lfrm;

    goto :goto_a

    :cond_10
    new-instance v1, Lfrm;

    .line 37
    invoke-direct {v1, v0}, Lfrm;-><init>(Landroid/os/Bundle;)V

    iput-object v1, p0, Lfsd;->q:Lfrm;

    .line 38
    :goto_a
    const-string v0, "interactionType"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_11

    iput-boolean v3, p0, Lfsd;->r:Z

    goto :goto_c

    .line 39
    :cond_11
    iput-boolean v2, p0, Lfsd;->r:Z

    .line 40
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    if-nez v0, :cond_12

    iput v3, p0, Lfsd;->w:I

    goto :goto_b

    .line 41
    :cond_12
    invoke-static {v0}, Ldoz;->aB(Landroid/os/Bundle;)I

    move-result v0

    iput v0, p0, Lfsd;->w:I

    if-nez v0, :cond_13

    .line 42
    :goto_b
    iput-boolean v3, p0, Lfsd;->r:Z

    .line 43
    :cond_13
    :goto_c
    const-string v0, "selectionId"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_14

    iput-boolean v3, p0, Lfsd;->s:Z

    return-void

    :cond_14
    iput-boolean v2, p0, Lfsd;->s:Z

    .line 44
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lfsd;->t:Ljava/lang/String;

    return-void
.end method
