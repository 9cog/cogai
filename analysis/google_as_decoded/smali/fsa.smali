.class public final Lfsa;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public a:Z

.field public b:Ljava/lang/Object;

.field public c:Z

.field public d:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Landroid/os/Bundle;)V
    .locals 6

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v0, "screenshotFeedback"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-nez v1, :cond_0

    iput-boolean v3, p0, Lfsa;->a:Z

    goto :goto_0

    .line 3
    :cond_0
    iput-boolean v2, p0, Lfsa;->a:Z

    const-string v1, "screenshotFeedback#tag"

    .line 4
    invoke-virtual {p1, v1}, Landroid/os/Bundle;->getInt(Ljava/lang/String;)I

    move-result v1

    const/4 v4, 0x2

    const/4 v5, 0x0

    if-eq v1, v4, :cond_3

    const/4 v4, 0x3

    if-eq v1, v4, :cond_1

    iput-boolean v3, p0, Lfsa;->a:Z

    goto :goto_0

    .line 5
    :cond_1
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    if-nez v0, :cond_2

    iput-object v5, p0, Lfsa;->b:Ljava/lang/Object;

    goto :goto_0

    :cond_2
    new-instance v1, Lfrz;

    .line 6
    invoke-direct {v1, v0}, Lfrz;-><init>(Landroid/os/Bundle;)V

    iput-object v1, p0, Lfsa;->b:Ljava/lang/Object;

    goto :goto_0

    .line 7
    :cond_3
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    if-nez v0, :cond_4

    iput-object v5, p0, Lfsa;->b:Ljava/lang/Object;

    goto :goto_0

    :cond_4
    new-instance v1, Lfsb;

    .line 8
    invoke-direct {v1, v0}, Lfsb;-><init>(Landroid/os/Bundle;)V

    iput-object v1, p0, Lfsa;->b:Ljava/lang/Object;

    .line 9
    :goto_0
    const-string v0, "screenshotId"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_5

    iput-boolean v3, p0, Lfsa;->c:Z

    return-void

    :cond_5
    iput-boolean v2, p0, Lfsa;->c:Z

    .line 10
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lfsa;->d:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lfsa;->b:Ljava/lang/Object;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    iput-boolean p1, p0, Lfsa;->a:Z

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
