.class public final Lfru;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public a:Z

.field public b:I

.field public c:Z

.field public d:Ljava/lang/String;

.field public e:Z

.field public f:Ljava/util/List;

.field public g:I


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Landroid/os/Bundle;)V
    .locals 6

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v0, "feedbackType"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-nez v1, :cond_0

    iput-boolean v3, p0, Lfru;->a:Z

    goto :goto_3

    .line 3
    :cond_0
    iput-boolean v2, p0, Lfru;->a:Z

    .line 4
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    if-nez v0, :cond_1

    iput v3, p0, Lfru;->g:I

    goto :goto_2

    :cond_1
    const-string v1, "value"

    .line 5
    invoke-virtual {v0, v1}, Landroid/os/Bundle;->getInt(Ljava/lang/String;)I

    move-result v0

    if-nez v0, :cond_2

    move v1, v2

    goto :goto_1

    :cond_2
    const/4 v1, 0x2

    if-ne v0, v2, :cond_3

    goto :goto_1

    :cond_3
    const/4 v4, 0x3

    if-ne v0, v1, :cond_4

    :goto_0
    move v1, v4

    goto :goto_1

    :cond_4
    const/4 v1, 0x4

    if-ne v0, v4, :cond_5

    goto :goto_1

    :cond_5
    const/4 v4, 0x5

    if-ne v0, v1, :cond_6

    goto :goto_0

    :cond_6
    if-ne v0, v4, :cond_7

    const/4 v1, 0x6

    goto :goto_1

    :cond_7
    move v1, v3

    :goto_1
    iput v1, p0, Lfru;->g:I

    if-nez v1, :cond_8

    .line 6
    :goto_2
    iput-boolean v3, p0, Lfru;->a:Z

    .line 7
    :cond_8
    :goto_3
    const-string v0, "itemId"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_9

    .line 8
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getInt(Ljava/lang/String;)I

    move-result v0

    iput v0, p0, Lfru;->b:I

    .line 9
    :cond_9
    const-string v0, "text"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_a

    iput-boolean v3, p0, Lfru;->c:Z

    goto :goto_4

    .line 10
    :cond_a
    iput-boolean v2, p0, Lfru;->c:Z

    .line 11
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lfru;->d:Ljava/lang/String;

    .line 12
    :goto_4
    const-string v0, "actionFeedback"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_b

    iput-boolean v3, p0, Lfru;->e:Z

    return-void

    :cond_b
    iput-boolean v2, p0, Lfru;->e:Z

    .line 13
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelableArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object p1

    const/4 v0, 0x0

    if-nez p1, :cond_c

    iput-object v0, p0, Lfru;->f:Ljava/util/List;

    return-void

    :cond_c
    new-instance v1, Ljava/util/ArrayList;

    .line 14
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v2

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    iput-object v1, p0, Lfru;->f:Ljava/util/List;

    .line 15
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v1

    :goto_5
    if-ge v3, v1, :cond_e

    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    .line 16
    check-cast v2, Landroid/os/Bundle;

    if-nez v2, :cond_d

    iget-object v2, p0, Lfru;->f:Ljava/util/List;

    .line 17
    invoke-interface {v2, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_6

    :cond_d
    iget-object v4, p0, Lfru;->f:Ljava/util/List;

    new-instance v5, Lfrt;

    .line 18
    invoke-direct {v5, v2}, Lfrt;-><init>(Landroid/os/Bundle;)V

    .line 19
    invoke-interface {v4, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :goto_6
    add-int/lit8 v3, v3, 0x1

    goto :goto_5

    :cond_e
    return-void
.end method
