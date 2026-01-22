.class public final Lfsf;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public a:J

.field public b:Z

.field public c:Lfsv;

.field public d:Z

.field public e:I

.field public f:Z

.field public g:Lfrm;

.field public h:Z

.field public i:Z

.field public j:Z

.field public k:Z

.field public l:I

.field public m:Z

.field public n:Ljava/util/List;

.field public o:Z

.field public p:Z

.field public q:I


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

    const-string v0, "screenSessionId"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_0

    .line 3
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getLong(Ljava/lang/String;)J

    move-result-wide v0

    iput-wide v0, p0, Lfsf;->a:J

    .line 4
    :cond_0
    const-string v0, "focusRect"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    const/4 v2, 0x0

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-nez v1, :cond_1

    iput-boolean v4, p0, Lfsf;->b:Z

    goto :goto_0

    .line 5
    :cond_1
    iput-boolean v3, p0, Lfsf;->b:Z

    .line 6
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    if-nez v0, :cond_2

    iput-object v2, p0, Lfsf;->c:Lfsv;

    goto :goto_0

    :cond_2
    new-instance v1, Lfsv;

    .line 7
    invoke-direct {v1, v0}, Lfsv;-><init>(Landroid/os/Bundle;)V

    iput-object v1, p0, Lfsf;->c:Lfsv;

    .line 8
    :goto_0
    const-string v0, "expandFocusRect"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_3

    .line 9
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    move-result v0

    iput-boolean v0, p0, Lfsf;->d:Z

    .line 10
    :cond_3
    const-string v0, "focusRectExpandPx"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_4

    .line 11
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getInt(Ljava/lang/String;)I

    move-result v0

    iput v0, p0, Lfsf;->e:I

    .line 12
    :cond_4
    const-string v0, "previousContents"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_5

    iput-boolean v4, p0, Lfsf;->f:Z

    goto :goto_1

    .line 13
    :cond_5
    iput-boolean v3, p0, Lfsf;->f:Z

    .line 14
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    if-nez v0, :cond_6

    iput-object v2, p0, Lfsf;->g:Lfrm;

    goto :goto_1

    :cond_6
    new-instance v1, Lfrm;

    .line 15
    invoke-direct {v1, v0}, Lfrm;-><init>(Landroid/os/Bundle;)V

    iput-object v1, p0, Lfsf;->g:Lfrm;

    .line 16
    :goto_1
    const-string v0, "requestStats"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_7

    .line 17
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    move-result v0

    iput-boolean v0, p0, Lfsf;->h:Z

    .line 18
    :cond_7
    const-string v0, "requestDebugInfo"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_8

    .line 19
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    move-result v0

    iput-boolean v0, p0, Lfsf;->i:Z

    .line 20
    :cond_8
    const-string v0, "isRtlContent"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_9

    .line 21
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    move-result v0

    iput-boolean v0, p0, Lfsf;->j:Z

    .line 22
    :cond_9
    const-string v0, "disallowCopyPaste"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_a

    .line 23
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    move-result v0

    iput-boolean v0, p0, Lfsf;->k:Z

    .line 24
    :cond_a
    const-string v0, "versionCode"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_b

    .line 25
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getInt(Ljava/lang/String;)I

    move-result v0

    iput v0, p0, Lfsf;->l:I

    .line 26
    :cond_b
    const-string v0, "interactionEvents"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_c

    iput-boolean v4, p0, Lfsf;->m:Z

    goto :goto_4

    .line 27
    :cond_c
    iput-boolean v3, p0, Lfsf;->m:Z

    .line 28
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelableArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object v0

    if-nez v0, :cond_d

    iput-object v2, p0, Lfsf;->n:Ljava/util/List;

    goto :goto_4

    :cond_d
    new-instance v1, Ljava/util/ArrayList;

    .line 29
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v5

    invoke-direct {v1, v5}, Ljava/util/ArrayList;-><init>(I)V

    iput-object v1, p0, Lfsf;->n:Ljava/util/List;

    .line 30
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    move v5, v4

    :goto_2
    if-ge v5, v1, :cond_f

    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    .line 31
    check-cast v6, Landroid/os/Bundle;

    if-nez v6, :cond_e

    iget-object v6, p0, Lfsf;->n:Ljava/util/List;

    .line 32
    invoke-interface {v6, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_e
    iget-object v7, p0, Lfsf;->n:Ljava/util/List;

    new-instance v8, Lfsg;

    .line 33
    invoke-direct {v8, v6}, Lfsg;-><init>(Landroid/os/Bundle;)V

    .line 34
    invoke-interface {v7, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :goto_3
    add-int/lit8 v5, v5, 0x1

    goto :goto_2

    .line 35
    :cond_f
    :goto_4
    const-string v0, "interactionType"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_10

    iput-boolean v4, p0, Lfsf;->o:Z

    goto :goto_6

    .line 36
    :cond_10
    iput-boolean v3, p0, Lfsf;->o:Z

    .line 37
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    if-nez v0, :cond_11

    iput v4, p0, Lfsf;->q:I

    goto :goto_5

    .line 38
    :cond_11
    invoke-static {v0}, Ldoz;->aB(Landroid/os/Bundle;)I

    move-result v0

    iput v0, p0, Lfsf;->q:I

    if-nez v0, :cond_12

    .line 39
    :goto_5
    iput-boolean v4, p0, Lfsf;->o:Z

    .line 40
    :cond_12
    :goto_6
    const-string v0, "isPrimaryTask"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_13

    return-void

    .line 41
    :cond_13
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    move-result p1

    iput-boolean p1, p0, Lfsf;->p:Z

    return-void
.end method


# virtual methods
.method public final a(I)V
    .locals 0

    .line 1
    iput p1, p0, Lfsf;->q:I

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 p1, 0x0

    .line 8
    :goto_0
    iput-boolean p1, p0, Lfsf;->o:Z

    .line 9
    .line 10
    return-void
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method
