.class public Lg9/l;
.super Lg9/a;
.source "SourceFile"


# instance fields
.field public i:Z

.field public j:Ljava/lang/String;

.field public k:Lg9/g;

.field public l:Lg9/m;

.field public m:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lg9/c;",
            ">;"
        }
    .end annotation
.end field

.field public n:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lg9/j;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lg9/a;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lg9/l;->i:Z

    return-void
.end method

.method private static S(Ljava/util/Map;)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)",
            "Ljava/util/List<",
            "Lg9/c;",
            ">;"
        }
    .end annotation

    const-string v0, "actionButtons"

    invoke-interface {p0, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    const/4 v2, 0x0

    if-nez v1, :cond_0

    return-object v2

    :cond_0
    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    instance-of v0, p0, Ljava/util/List;

    if-nez v0, :cond_1

    return-object v2

    :cond_1
    check-cast p0, Ljava/util/List;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_4

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    instance-of v3, v1, Ljava/util/Map;

    if-nez v3, :cond_2

    return-object v2

    :cond_2
    check-cast v1, Ljava/util/Map;

    invoke-interface {v1}, Ljava/util/Map;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_3

    goto :goto_0

    :cond_3
    new-instance v3, Lg9/c;

    invoke-direct {v3}, Lg9/c;-><init>()V

    invoke-virtual {v3, v1}, Lg9/c;->T(Ljava/util/Map;)Lg9/c;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_4
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result p0

    if-eqz p0, :cond_5

    return-object v2

    :cond_5
    return-object v0
.end method

.method private static T(Ljava/util/Map;)Lg9/g;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)",
            "Lg9/g;"
        }
    .end annotation

    const-string v0, "content"

    invoke-interface {p0, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    const/4 v2, 0x0

    if-nez v1, :cond_0

    return-object v2

    :cond_0
    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    instance-of v0, p0, Ljava/util/Map;

    if-nez v0, :cond_1

    return-object v2

    :cond_1
    check-cast p0, Ljava/util/Map;

    invoke-interface {p0}, Ljava/util/Map;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_2

    return-object v2

    :cond_2
    new-instance v0, Lg9/g;

    invoke-direct {v0}, Lg9/g;-><init>()V

    invoke-virtual {v0, p0}, Lg9/g;->S(Ljava/util/Map;)Lg9/g;

    move-result-object p0

    return-object p0
.end method

.method private U(Ljava/util/Map;)Ljava/util/Map;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lg9/j;",
            ">;"
        }
    .end annotation

    const-string v0, "localizations"

    invoke-interface {p1, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    const/4 v2, 0x0

    if-nez v1, :cond_0

    return-object v2

    :cond_0
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    instance-of v0, p1, Ljava/util/Map;

    if-nez v0, :cond_1

    return-object v2

    :cond_1
    check-cast p1, Ljava/util/Map;

    if-nez p1, :cond_2

    return-object v2

    :cond_2
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_5

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v3

    instance-of v3, v3, Ljava/util/Map;

    if-nez v3, :cond_3

    goto :goto_0

    :cond_3
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/Map;

    new-instance v4, Lg9/j;

    invoke-direct {v4}, Lg9/j;-><init>()V

    invoke-virtual {v4, v3}, Lg9/j;->S(Ljava/util/Map;)Lg9/j;

    move-result-object v3

    if-nez v3, :cond_4

    goto :goto_0

    :cond_4
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-interface {v0, v1, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_5
    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_6

    return-object v2

    :cond_6
    return-object v0
.end method

.method private static V(Ljava/util/Map;)Lg9/m;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)",
            "Lg9/m;"
        }
    .end annotation

    const-string v0, "schedule"

    invoke-interface {p0, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    const/4 v2, 0x0

    if-nez v1, :cond_0

    return-object v2

    :cond_0
    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    instance-of v0, p0, Ljava/util/Map;

    if-nez v0, :cond_1

    return-object v2

    :cond_1
    check-cast p0, Ljava/util/Map;

    invoke-static {p0}, Lg9/m;->T(Ljava/util/Map;)Lg9/m;

    move-result-object p0

    return-object p0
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

    iget-object v0, p0, Lg9/l;->k:Lg9/g;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return-object v0

    :cond_0
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iget-object v1, p0, Lg9/l;->k:Lg9/g;

    const-string v2, "content"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->F(Ljava/lang/String;Ljava/util/Map;Lg9/a;)V

    iget-object v1, p0, Lg9/l;->l:Lg9/m;

    const-string v2, "schedule"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->F(Ljava/lang/String;Ljava/util/Map;Lg9/a;)V

    iget-object v1, p0, Lg9/l;->m:Ljava/util/List;

    const-string v2, "actionButtons"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->I(Ljava/lang/String;Ljava/util/Map;Ljava/util/List;)V

    iget-object v1, p0, Lg9/l;->n:Ljava/util/Map;

    const-string v2, "localizations"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->J(Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;)V

    return-object v0
.end method

.method public Q(Landroid/content/Context;)V
    .locals 4

    iget-object v0, p0, Lg9/l;->k:Lg9/g;

    if-eqz v0, :cond_2

    invoke-virtual {v0, p1}, Lg9/g;->Q(Landroid/content/Context;)V

    iget-object v0, p0, Lg9/l;->l:Lg9/m;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lg9/a;->Q(Landroid/content/Context;)V

    :cond_0
    iget-object v0, p0, Lg9/l;->m:Ljava/util/List;

    if-eqz v0, :cond_1

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lg9/c;

    invoke-virtual {v1, p1}, Lg9/c;->Q(Landroid/content/Context;)V

    goto :goto_0

    :cond_1
    return-void

    :cond_2
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string v0, "NotificationModel"

    const-string v1, "INVALID_ARGUMENTS"

    const-string v2, "Notification content is required"

    const-string v3, "arguments.invalid.notificationContent"

    invoke-virtual {p1, v0, v1, v2, v3}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1
.end method

.method public R()Lg9/l;
    .locals 2

    new-instance v0, Lg9/l;

    invoke-direct {v0}, Lg9/l;-><init>()V

    invoke-virtual {p0}, Lg9/l;->P()Ljava/util/Map;

    move-result-object v1

    invoke-virtual {v0, v1}, Lg9/l;->X(Ljava/util/Map;)Lg9/l;

    move-result-object v0

    return-object v0
.end method

.method public W(Ljava/lang/String;)Lg9/l;
    .locals 0

    invoke-super {p0, p1}, Lg9/a;->M(Ljava/lang/String;)Lg9/a;

    move-result-object p1

    check-cast p1, Lg9/l;

    return-object p1
.end method

.method public X(Ljava/util/Map;)Lg9/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)",
            "Lg9/l;"
        }
    .end annotation

    invoke-static {p1}, Lg9/l;->T(Ljava/util/Map;)Lg9/g;

    move-result-object v0

    iput-object v0, p0, Lg9/l;->k:Lg9/g;

    if-nez v0, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    invoke-static {p1}, Lg9/l;->V(Ljava/util/Map;)Lg9/m;

    move-result-object v0

    iput-object v0, p0, Lg9/l;->l:Lg9/m;

    invoke-static {p1}, Lg9/l;->S(Ljava/util/Map;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lg9/l;->m:Ljava/util/List;

    invoke-direct {p0, p1}, Lg9/l;->U(Ljava/util/Map;)Ljava/util/Map;

    move-result-object p1

    iput-object p1, p0, Lg9/l;->n:Ljava/util/Map;

    return-object p0
.end method

.method public bridge synthetic c(Ljava/lang/String;)Lg9/a;
    .locals 0

    invoke-virtual {p0, p1}, Lg9/l;->W(Ljava/lang/String;)Lg9/l;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic d(Ljava/util/Map;)Lg9/a;
    .locals 0

    invoke-virtual {p0, p1}, Lg9/l;->X(Ljava/util/Map;)Lg9/l;

    move-result-object p1

    return-object p1
.end method
