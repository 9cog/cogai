.class public Lg9/e;
.super Lg9/a;
.source "SourceFile"


# instance fields
.field public i:Ljava/lang/String;

.field public j:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lg9/a;-><init>()V

    return-void
.end method


# virtual methods
.method public O()Ljava/lang/String;
    .locals 1

    invoke-virtual {p0}, Lg9/a;->N()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public P()Ljava/util/Map;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iget-object v1, p0, Lg9/e;->i:Ljava/lang/String;

    const-string v2, "channelGroupName"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/e;->j:Ljava/lang/String;

    const-string v2, "channelGroupKey"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    return-object v0
.end method

.method public Q(Landroid/content/Context;)V
    .locals 4

    iget-object p1, p0, Lg9/a;->f:Lk9/o;

    iget-object v0, p0, Lg9/e;->i:Ljava/lang/String;

    invoke-virtual {p1, v0}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    const-string v0, "INVALID_ARGUMENTS"

    const-string v1, "NotificationChannelGroupModel"

    if-nez p1, :cond_1

    iget-object p1, p0, Lg9/a;->f:Lk9/o;

    iget-object v2, p0, Lg9/e;->j:Ljava/lang/String;

    invoke-virtual {p1, v2}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-nez p1, :cond_0

    return-void

    :cond_0
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string v2, "Channel group key cannot be null or empty"

    const-string v3, "arguments.invalid.channelGroup.key"

    invoke-virtual {p1, v1, v0, v2, v3}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1

    :cond_1
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string v2, "Channel group name cannot be null or empty"

    const-string v3, "arguments.invalid.channelGroup.name"

    invoke-virtual {p1, v1, v0, v2, v3}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1
.end method

.method public R(Ljava/lang/String;)Lg9/e;
    .locals 0

    invoke-super {p0, p1}, Lg9/a;->M(Ljava/lang/String;)Lg9/a;

    move-result-object p1

    check-cast p1, Lg9/e;

    return-object p1
.end method

.method public S(Ljava/util/Map;)Lg9/e;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)",
            "Lg9/e;"
        }
    .end annotation

    const-class v0, Ljava/lang/String;

    const-string v1, "channelGroupName"

    const/4 v2, 0x0

    invoke-virtual {p0, p1, v1, v0, v2}, Lg9/a;->j(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lg9/e;->i:Ljava/lang/String;

    const-string v1, "channelGroupKey"

    invoke-virtual {p0, p1, v1, v0, v2}, Lg9/a;->j(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lg9/e;->j:Ljava/lang/String;

    return-object p0
.end method

.method public bridge synthetic c(Ljava/lang/String;)Lg9/a;
    .locals 0

    invoke-virtual {p0, p1}, Lg9/e;->R(Ljava/lang/String;)Lg9/e;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic d(Ljava/util/Map;)Lg9/a;
    .locals 0

    invoke-virtual {p0, p1}, Lg9/e;->S(Ljava/util/Map;)Lg9/e;

    move-result-object p1

    return-object p1
.end method
