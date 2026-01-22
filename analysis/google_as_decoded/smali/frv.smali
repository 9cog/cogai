.class public final Lfrv;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public a:Z

.field public b:Ljava/lang/Object;

.field public c:Z

.field public d:Ljava/lang/String;

.field public e:J

.field public f:Z

.field public g:Z

.field public h:Lfsf;

.field public i:I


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

    const-string v0, "feedback"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    const/4 v2, 0x1

    const/4 v3, 0x0

    const/4 v4, 0x0

    if-nez v1, :cond_0

    iput-boolean v3, p0, Lfrv;->a:Z

    goto/16 :goto_0

    .line 3
    :cond_0
    iput-boolean v2, p0, Lfrv;->a:Z

    const-string v1, "feedback#tag"

    .line 4
    invoke-virtual {p1, v1}, Landroid/os/Bundle;->getInt(Ljava/lang/String;)I

    move-result v1

    packed-switch v1, :pswitch_data_0

    iput-boolean v3, p0, Lfrv;->a:Z

    goto/16 :goto_0

    .line 5
    :pswitch_0
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    if-nez v0, :cond_1

    iput-object v4, p0, Lfrv;->b:Ljava/lang/Object;

    goto/16 :goto_0

    :cond_1
    new-instance v1, Lfru;

    .line 6
    invoke-direct {v1, v0}, Lfru;-><init>(Landroid/os/Bundle;)V

    iput-object v1, p0, Lfrv;->b:Ljava/lang/Object;

    goto/16 :goto_0

    .line 7
    :pswitch_1
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    if-nez v0, :cond_2

    iput-object v4, p0, Lfrv;->b:Ljava/lang/Object;

    goto :goto_0

    :cond_2
    new-instance v1, Lfsa;

    .line 8
    invoke-direct {v1, v0}, Lfsa;-><init>(Landroid/os/Bundle;)V

    iput-object v1, p0, Lfrv;->b:Ljava/lang/Object;

    goto :goto_0

    .line 9
    :pswitch_2
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    if-nez v0, :cond_3

    iput-object v4, p0, Lfrv;->b:Ljava/lang/Object;

    goto :goto_0

    :cond_3
    new-instance v1, Lfse;

    .line 10
    invoke-direct {v1, v0}, Lfse;-><init>(Landroid/os/Bundle;)V

    iput-object v1, p0, Lfrv;->b:Ljava/lang/Object;

    goto :goto_0

    .line 11
    :pswitch_3
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    if-nez v0, :cond_4

    iput-object v4, p0, Lfrv;->b:Ljava/lang/Object;

    goto :goto_0

    :cond_4
    new-instance v1, Lfrr;

    .line 12
    invoke-direct {v1, v0}, Lfrr;-><init>(Landroid/os/Bundle;)V

    iput-object v1, p0, Lfrv;->b:Ljava/lang/Object;

    goto :goto_0

    .line 13
    :pswitch_4
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    if-nez v0, :cond_5

    iput-object v4, p0, Lfrv;->b:Ljava/lang/Object;

    goto :goto_0

    :cond_5
    new-instance v1, Lfrq;

    .line 14
    invoke-direct {v1, v0}, Lfrq;-><init>(Landroid/os/Bundle;)V

    iput-object v1, p0, Lfrv;->b:Ljava/lang/Object;

    goto :goto_0

    .line 15
    :pswitch_5
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    if-nez v0, :cond_6

    iput-object v4, p0, Lfrv;->b:Ljava/lang/Object;

    goto :goto_0

    :cond_6
    new-instance v1, Lfsd;

    .line 16
    invoke-direct {v1, v0}, Lfsd;-><init>(Landroid/os/Bundle;)V

    iput-object v1, p0, Lfrv;->b:Ljava/lang/Object;

    goto :goto_0

    .line 17
    :pswitch_6
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    if-nez v0, :cond_7

    iput-object v4, p0, Lfrv;->b:Ljava/lang/Object;

    goto :goto_0

    :cond_7
    new-instance v1, Lfrx;

    .line 18
    invoke-direct {v1, v0}, Lfrx;-><init>(Landroid/os/Bundle;)V

    iput-object v1, p0, Lfrv;->b:Ljava/lang/Object;

    .line 19
    :goto_0
    const-string v0, "id"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_8

    iput-boolean v3, p0, Lfrv;->c:Z

    goto :goto_1

    .line 20
    :cond_8
    iput-boolean v2, p0, Lfrv;->c:Z

    .line 21
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lfrv;->d:Ljava/lang/String;

    .line 22
    :goto_1
    const-string v0, "timestampMs"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_9

    .line 23
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getLong(Ljava/lang/String;)J

    move-result-wide v0

    iput-wide v0, p0, Lfrv;->e:J

    .line 24
    :cond_9
    const-string v0, "suggestionAction"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_a

    iput-boolean v3, p0, Lfrv;->f:Z

    goto :goto_3

    .line 25
    :cond_a
    iput-boolean v2, p0, Lfrv;->f:Z

    .line 26
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    if-nez v0, :cond_b

    iput v3, p0, Lfrv;->i:I

    goto :goto_2

    :cond_b
    const-string v1, "value"

    .line 27
    invoke-virtual {v0, v1}, Landroid/os/Bundle;->getInt(Ljava/lang/String;)I

    move-result v0

    invoke-static {v0}, Lfss;->b(I)I

    move-result v0

    iput v0, p0, Lfrv;->i:I

    if-nez v0, :cond_c

    .line 28
    :goto_2
    iput-boolean v3, p0, Lfrv;->f:Z

    .line 29
    :cond_c
    :goto_3
    const-string v0, "interactionContext"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_d

    iput-boolean v3, p0, Lfrv;->g:Z

    return-void

    :cond_d
    iput-boolean v2, p0, Lfrv;->g:Z

    .line 30
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object p1

    if-nez p1, :cond_e

    iput-object v4, p0, Lfrv;->h:Lfsf;

    return-void

    :cond_e
    new-instance v0, Lfsf;

    .line 31
    invoke-direct {v0, p1}, Lfsf;-><init>(Landroid/os/Bundle;)V

    iput-object v0, p0, Lfrv;->h:Lfsf;

    return-void

    :pswitch_data_0
    .packed-switch 0x6
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lfrv;->b:Ljava/lang/Object;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    iput-boolean p1, p0, Lfrv;->a:Z

    .line 5
    .line 6
    return-void
    .line 7
    .line 8
    .line 9
    .line 10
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
