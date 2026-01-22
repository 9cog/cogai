.class public final Lfrz;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public a:Z

.field public b:Ljava/lang/String;

.field public c:Z

.field public d:Z

.field public e:Lfry;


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

    const-string v0, "actionType"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-nez v1, :cond_0

    iput-boolean v2, p0, Lfrz;->a:Z

    goto :goto_0

    .line 3
    :cond_0
    iput-boolean v3, p0, Lfrz;->a:Z

    .line 4
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lfrz;->b:Ljava/lang/String;

    .line 5
    :goto_0
    const-string v0, "isSmartActions"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_1

    .line 6
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    move-result v0

    iput-boolean v0, p0, Lfrz;->c:Z

    .line 7
    :cond_1
    const-string v0, "quickShareInfo"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_2

    iput-boolean v2, p0, Lfrz;->d:Z

    return-void

    :cond_2
    iput-boolean v3, p0, Lfrz;->d:Z

    .line 8
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object p1

    if-nez p1, :cond_3

    const/4 p1, 0x0

    iput-object p1, p0, Lfrz;->e:Lfry;

    return-void

    :cond_3
    new-instance v0, Lfry;

    .line 9
    invoke-direct {v0, p1}, Lfry;-><init>(Landroid/os/Bundle;)V

    iput-object v0, p0, Lfrz;->e:Lfry;

    return-void
.end method
