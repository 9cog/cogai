.class public final Lfrx;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public a:Z

.field public b:I

.field public c:I

.field public d:I

.field public e:Z

.field public f:Ljava/lang/String;

.field public g:Z

.field public h:Ljava/lang/String;

.field public i:Z

.field public j:Ljava/lang/String;

.field public k:Z

.field public l:Ljava/util/List;

.field public m:I


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Landroid/os/Bundle;)V
    .locals 4

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v0, "userInteraction"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-nez v1, :cond_0

    iput-boolean v3, p0, Lfrx;->a:Z

    goto :goto_1

    .line 3
    :cond_0
    iput-boolean v2, p0, Lfrx;->a:Z

    .line 4
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    if-nez v0, :cond_1

    iput v3, p0, Lfrx;->m:I

    goto :goto_0

    :cond_1
    const-string v1, "value"

    .line 5
    invoke-virtual {v0, v1}, Landroid/os/Bundle;->getInt(Ljava/lang/String;)I

    move-result v0

    invoke-static {v0}, Ldor;->M(I)I

    move-result v0

    iput v0, p0, Lfrx;->m:I

    if-nez v0, :cond_2

    .line 6
    :goto_0
    iput-boolean v3, p0, Lfrx;->a:Z

    .line 7
    :cond_2
    :goto_1
    const-string v0, "overviewPresentationMode"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_3

    .line 8
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getInt(Ljava/lang/String;)I

    move-result v0

    iput v0, p0, Lfrx;->b:I

    .line 9
    :cond_3
    const-string v0, "numSelectionsSuggested"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_4

    .line 10
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getInt(Ljava/lang/String;)I

    move-result v0

    iput v0, p0, Lfrx;->c:I

    .line 11
    :cond_4
    const-string v0, "numSelectionsInitialized"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_5

    .line 12
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getInt(Ljava/lang/String;)I

    move-result v0

    iput v0, p0, Lfrx;->d:I

    .line 13
    :cond_5
    const-string v0, "overviewSessionId"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_6

    iput-boolean v3, p0, Lfrx;->e:Z

    goto :goto_2

    .line 14
    :cond_6
    iput-boolean v2, p0, Lfrx;->e:Z

    .line 15
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lfrx;->f:Ljava/lang/String;

    .line 16
    :goto_2
    const-string v0, "taskSnapshotSessionId"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_7

    iput-boolean v3, p0, Lfrx;->g:Z

    goto :goto_3

    .line 17
    :cond_7
    iput-boolean v2, p0, Lfrx;->g:Z

    .line 18
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lfrx;->h:Ljava/lang/String;

    .line 19
    :goto_3
    const-string v0, "primaryTaskAppComponentName"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_8

    iput-boolean v3, p0, Lfrx;->i:Z

    goto :goto_4

    .line 20
    :cond_8
    iput-boolean v2, p0, Lfrx;->i:Z

    .line 21
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lfrx;->j:Ljava/lang/String;

    .line 22
    :goto_4
    const-string v0, "taskAppComponentNameList"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_9

    iput-boolean v3, p0, Lfrx;->k:Z

    return-void

    :cond_9
    iput-boolean v2, p0, Lfrx;->k:Z

    .line 23
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object p1

    iput-object p1, p0, Lfrx;->l:Ljava/util/List;

    return-void
.end method
