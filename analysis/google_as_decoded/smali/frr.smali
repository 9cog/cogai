.class public final Lfrr;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public a:Z

.field public b:Z

.field public c:Lfsp;

.field public d:Z

.field public e:Ljava/util/List;

.field public f:Z

.field public g:Lfsm;

.field public h:Z

.field public i:I

.field public j:Z

.field public k:Lfsc;

.field public l:I

.field public m:I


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

    iput-boolean v3, p0, Lfrr;->a:Z

    goto :goto_1

    .line 3
    :cond_0
    iput-boolean v2, p0, Lfrr;->a:Z

    .line 4
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    if-nez v0, :cond_1

    iput v3, p0, Lfrr;->l:I

    goto :goto_0

    .line 5
    :cond_1
    invoke-static {v0}, Ldor;->L(Landroid/os/Bundle;)I

    move-result v0

    iput v0, p0, Lfrr;->l:I

    if-nez v0, :cond_2

    .line 6
    :goto_0
    iput-boolean v3, p0, Lfrr;->a:Z

    .line 7
    :cond_2
    :goto_1
    const-string v0, "selectedEntity"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    const/4 v4, 0x0

    if-nez v1, :cond_3

    iput-boolean v3, p0, Lfrr;->b:Z

    goto :goto_2

    .line 8
    :cond_3
    iput-boolean v2, p0, Lfrr;->b:Z

    .line 9
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    if-nez v0, :cond_4

    iput-object v4, p0, Lfrr;->c:Lfsp;

    goto :goto_2

    :cond_4
    new-instance v1, Lfsp;

    .line 10
    invoke-direct {v1, v0}, Lfsp;-><init>(Landroid/os/Bundle;)V

    iput-object v1, p0, Lfrr;->c:Lfsp;

    .line 11
    :goto_2
    const-string v0, "actionGroupShown"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_5

    iput-boolean v3, p0, Lfrr;->d:Z

    goto :goto_5

    .line 12
    :cond_5
    iput-boolean v2, p0, Lfrr;->d:Z

    .line 13
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelableArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object v0

    if-nez v0, :cond_6

    iput-object v4, p0, Lfrr;->e:Ljava/util/List;

    goto :goto_5

    :cond_6
    new-instance v1, Ljava/util/ArrayList;

    .line 14
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v5

    invoke-direct {v1, v5}, Ljava/util/ArrayList;-><init>(I)V

    iput-object v1, p0, Lfrr;->e:Ljava/util/List;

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

    iget-object v6, p0, Lfrr;->e:Ljava/util/List;

    .line 17
    invoke-interface {v6, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_4

    :cond_7
    iget-object v7, p0, Lfrr;->e:Ljava/util/List;

    new-instance v8, Lfsm;

    .line 18
    invoke-direct {v8, v6}, Lfsm;-><init>(Landroid/os/Bundle;)V

    .line 19
    invoke-interface {v7, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :goto_4
    add-int/lit8 v5, v5, 0x1

    goto :goto_3

    .line 20
    :cond_8
    :goto_5
    const-string v0, "actionGroup"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_9

    iput-boolean v3, p0, Lfrr;->f:Z

    goto :goto_6

    .line 21
    :cond_9
    iput-boolean v2, p0, Lfrr;->f:Z

    .line 22
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    if-nez v0, :cond_a

    iput-object v4, p0, Lfrr;->g:Lfsm;

    goto :goto_6

    :cond_a
    new-instance v1, Lfsm;

    .line 23
    invoke-direct {v1, v0}, Lfsm;-><init>(Landroid/os/Bundle;)V

    iput-object v1, p0, Lfrr;->g:Lfsm;

    .line 24
    :goto_6
    const-string v0, "userInteraction"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_b

    iput-boolean v3, p0, Lfrr;->h:Z

    goto :goto_8

    .line 25
    :cond_b
    iput-boolean v2, p0, Lfrr;->h:Z

    .line 26
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    if-nez v0, :cond_c

    iput v3, p0, Lfrr;->m:I

    goto :goto_7

    :cond_c
    const-string v1, "value"

    .line 27
    invoke-virtual {v0, v1}, Landroid/os/Bundle;->getInt(Ljava/lang/String;)I

    move-result v0

    invoke-static {v0}, Lfss;->c(I)I

    move-result v0

    iput v0, p0, Lfrr;->m:I

    if-nez v0, :cond_d

    .line 28
    :goto_7
    iput-boolean v3, p0, Lfrr;->h:Z

    .line 29
    :cond_d
    :goto_8
    const-string v0, "actionGroupPresentationMode"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_e

    .line 30
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getInt(Ljava/lang/String;)I

    move-result v0

    iput v0, p0, Lfrr;->i:I

    .line 31
    :cond_e
    const-string v0, "selection"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_f

    iput-boolean v3, p0, Lfrr;->j:Z

    return-void

    :cond_f
    iput-boolean v2, p0, Lfrr;->j:Z

    .line 32
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object p1

    if-nez p1, :cond_10

    iput-object v4, p0, Lfrr;->k:Lfsc;

    return-void

    :cond_10
    new-instance v0, Lfsc;

    .line 33
    invoke-direct {v0, p1}, Lfsc;-><init>(Landroid/os/Bundle;)V

    iput-object v0, p0, Lfrr;->k:Lfsc;

    return-void
.end method
