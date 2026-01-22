.class public abstract Lg9/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Cloneable;


# static fields
.field public static h:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field protected final e:Lk9/n;

.field protected final f:Lk9/o;

.field private g:Lk5/e;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    sput-object v0, Lg9/a;->h:Ljava/util/Map;

    return-void
.end method

.method protected constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lk5/e;

    invoke-direct {v0}, Lk5/e;-><init>()V

    iput-object v0, p0, Lg9/a;->g:Lk5/e;

    invoke-static {}, Lk9/n;->c()Lk9/n;

    move-result-object v0

    iput-object v0, p0, Lg9/a;->e:Lk9/n;

    invoke-static {}, Lk9/o;->c()Lk9/o;

    move-result-object v0

    iput-object v0, p0, Lg9/a;->f:Lk9/o;

    return-void
.end method

.method private L(Ljava/lang/String;Ljava/util/Map;Lme/carda/awesome_notifications/core/enumerators/q;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Lme/carda/awesome_notifications/core/enumerators/q;",
            ")V"
        }
    .end annotation

    if-nez p3, :cond_0

    return-void

    :cond_0
    invoke-interface {p3}, Lme/carda/awesome_notifications/core/enumerators/q;->g()Ljava/lang/String;

    move-result-object p3

    invoke-interface {p2, p1, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public A(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Lme/carda/awesome_notifications/core/enumerators/o;)Lme/carda/awesome_notifications/core/enumerators/o;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/lang/Class<",
            "Lme/carda/awesome_notifications/core/enumerators/o;",
            ">;",
            "Lme/carda/awesome_notifications/core/enumerators/o;",
            ")",
            "Lme/carda/awesome_notifications/core/enumerators/o;"
        }
    .end annotation

    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_0

    return-object p4

    :cond_0
    instance-of p2, p1, Ljava/lang/String;

    if-eqz p2, :cond_1

    check-cast p1, Ljava/lang/String;

    invoke-static {p1}, Lme/carda/awesome_notifications/core/enumerators/o;->i(Ljava/lang/String;)Lme/carda/awesome_notifications/core/enumerators/o;

    move-result-object p1

    return-object p1

    :cond_1
    instance-of p2, p1, Lme/carda/awesome_notifications/core/enumerators/o;

    if-eqz p2, :cond_2

    check-cast p1, Lme/carda/awesome_notifications/core/enumerators/o;

    return-object p1

    :cond_2
    return-object p4
.end method

.method public B(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;[J)[J
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/lang/Class<",
            "[J>;[J)[J"
        }
    .end annotation

    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_0

    return-object p4

    :cond_0
    instance-of p2, p1, Ljava/util/List;

    if-eqz p2, :cond_1

    check-cast p1, Ljava/util/List;

    invoke-static {p1}, Lz4/h;->f(Ljava/util/Collection;)[J

    move-result-object p1

    return-object p1

    :cond_1
    instance-of p2, p1, [J

    if-eqz p2, :cond_2

    check-cast p1, [J

    return-object p1

    :cond_2
    return-object p4
.end method

.method public C(Ljava/util/Map;Ljava/lang/String;Ljava/util/List;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/util/Calendar;",
            ">;)",
            "Ljava/util/List<",
            "Ljava/util/Calendar;",
            ">;"
        }
    .end annotation

    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_0

    return-object p3

    :cond_0
    const-class p2, Ljava/util/List;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result p2

    if-nez p2, :cond_1

    return-object p3

    :cond_1
    check-cast p1, Ljava/util/List;

    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p3

    if-eqz p3, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Ljava/lang/String;

    iget-object v0, p0, Lg9/a;->e:Lk9/n;

    invoke-virtual {v0, p3}, Lk9/n;->a(Ljava/lang/String;)Ljava/util/Calendar;

    move-result-object p3

    invoke-interface {p2, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    return-object p2
.end method

.method public D(Ljava/util/Map;Ljava/lang/String;Ljava/util/List;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "TT;>;)",
            "Ljava/util/List<",
            "TT;>;"
        }
    .end annotation

    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_0

    return-object p3

    :cond_0
    instance-of p2, p1, Ljava/util/List;

    if-eqz p2, :cond_1

    check-cast p1, Ljava/util/List;

    return-object p1

    :cond_1
    instance-of p2, p1, Ljava/lang/String;

    if-eqz p2, :cond_6

    check-cast p1, Ljava/lang/String;

    const-string p2, "["

    invoke-virtual {p1, p2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result p2

    if-eqz p2, :cond_3

    new-instance p2, Lg9/a$a;

    invoke-direct {p2, p0}, Lg9/a$a;-><init>(Lg9/a;)V

    invoke-virtual {p2}, La5/b;->b()Ljava/lang/reflect/Type;

    move-result-object p2

    :try_start_0
    iget-object v0, p0, Lg9/a;->g:Lk5/e;

    invoke-virtual {v0, p1, p2}, Lk5/e;->h(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/List;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    if-eqz p1, :cond_2

    move-object p3, p1

    :catch_0
    :cond_2
    return-object p3

    :cond_3
    const-string p2, ","

    invoke-virtual {p1, p2}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    array-length v0, p1

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_4

    aget-object v2, p1, v1

    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v2

    invoke-interface {p2, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_4
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_5

    goto :goto_1

    :cond_5
    move-object p3, p2

    :cond_6
    :goto_1
    return-object p3
.end method

.method public E(Ljava/util/Map;Ljava/lang/String;Ljava/util/Map;)Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "K:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "TT;TK;>;)",
            "Ljava/util/Map<",
            "TT;TK;>;"
        }
    .end annotation

    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_0

    return-object p3

    :cond_0
    new-instance p2, Lg9/a$b;

    invoke-direct {p2, p0}, Lg9/a$b;-><init>(Lg9/a;)V

    invoke-virtual {p2}, La5/b;->b()Ljava/lang/reflect/Type;

    move-result-object p2

    :try_start_0
    iget-object v0, p0, Lg9/a;->g:Lk5/e;

    invoke-virtual {v0, p1}, Lk5/e;->q(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1, p2}, Lk5/e;->h(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/Map;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    if-eqz p1, :cond_1

    move-object p3, p1

    :catch_0
    :cond_1
    return-object p3
.end method

.method public F(Ljava/lang/String;Ljava/util/Map;Lg9/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Lg9/a;",
            ")V"
        }
    .end annotation

    if-nez p3, :cond_0

    return-void

    :cond_0
    invoke-virtual {p3}, Lg9/a;->P()Ljava/util/Map;

    move-result-object p3

    invoke-interface {p2, p1, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/io/Serializable;",
            ")V"
        }
    .end annotation

    if-nez p3, :cond_0

    return-void

    :cond_0
    instance-of v0, p3, Lme/carda/awesome_notifications/core/enumerators/q;

    if-eqz v0, :cond_1

    check-cast p3, Lme/carda/awesome_notifications/core/enumerators/q;

    invoke-direct {p0, p1, p2, p3}, Lg9/a;->L(Ljava/lang/String;Ljava/util/Map;Lme/carda/awesome_notifications/core/enumerators/q;)V

    goto :goto_0

    :cond_1
    invoke-interface {p2, p1, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :goto_0
    return-void
.end method

.method public H(Ljava/lang/String;Ljava/util/Map;Ljava/util/Calendar;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/util/Calendar;",
            ")V"
        }
    .end annotation

    if-nez p3, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lg9/a;->e:Lk9/n;

    invoke-virtual {v0, p3}, Lk9/n;->d(Ljava/util/Calendar;)Ljava/lang/Object;

    move-result-object p3

    invoke-interface {p2, p1, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public I(Ljava/lang/String;Ljava/util/Map;Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/util/List;",
            ")V"
        }
    .end annotation

    if-nez p3, :cond_0

    return-void

    :cond_0
    invoke-interface {p3}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_1

    return-void

    :cond_1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p3

    :cond_2
    :goto_0
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_6

    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    instance-of v2, v1, Lg9/a;

    if-eqz v2, :cond_3

    check-cast v1, Lg9/a;

    invoke-virtual {v1}, Lg9/a;->P()Ljava/util/Map;

    move-result-object v1

    :goto_1
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_3
    instance-of v2, v1, Lme/carda/awesome_notifications/core/enumerators/q;

    if-eqz v2, :cond_4

    check-cast v1, Lme/carda/awesome_notifications/core/enumerators/q;

    invoke-interface {v1}, Lme/carda/awesome_notifications/core/enumerators/q;->g()Ljava/lang/String;

    move-result-object v1

    goto :goto_1

    :cond_4
    instance-of v2, v1, Ljava/util/Calendar;

    if-eqz v2, :cond_5

    invoke-static {}, Lk9/n;->c()Lk9/n;

    move-result-object v2

    check-cast v1, Ljava/util/Calendar;

    invoke-virtual {v2, v1}, Lk9/n;->d(Ljava/util/Calendar;)Ljava/lang/Object;

    move-result-object v1

    goto :goto_1

    :cond_5
    instance-of v2, v1, Ljava/io/Serializable;

    if-eqz v2, :cond_2

    goto :goto_1

    :cond_6
    invoke-interface {p2, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public J(Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/util/Map;",
            ")V"
        }
    .end annotation

    if-nez p3, :cond_0

    return-void

    :cond_0
    invoke-interface {p3}, Ljava/util/Map;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_1

    return-void

    :cond_1
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    invoke-interface {p3}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p3

    invoke-interface {p3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p3

    :cond_2
    :goto_0
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_4

    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    if-eqz v2, :cond_2

    instance-of v3, v2, Lg9/a;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    if-eqz v3, :cond_3

    check-cast v2, Lg9/a;

    invoke-virtual {v2}, Lg9/a;->P()Ljava/util/Map;

    move-result-object v2

    :cond_3
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_4
    invoke-interface {p2, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public K(Ljava/lang/String;Ljava/util/Map;Ljava/util/TimeZone;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/util/TimeZone;",
            ")V"
        }
    .end annotation

    if-nez p3, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lg9/a;->e:Lk9/n;

    invoke-virtual {v0, p3}, Lk9/n;->e(Ljava/util/TimeZone;)Ljava/lang/Object;

    move-result-object p3

    invoke-interface {p2, p1, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method protected M(Ljava/lang/String;)Lg9/a;
    .locals 1

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {p1}, Lk9/j;->e(Ljava/lang/String;)Ljava/util/Map;

    move-result-object p1

    invoke-virtual {p0, p1}, Lg9/a;->d(Ljava/util/Map;)Lg9/a;

    move-result-object p1

    return-object p1

    :cond_1
    :goto_0
    const/4 p1, 0x0

    return-object p1
.end method

.method protected N()Ljava/lang/String;
    .locals 1

    invoke-virtual {p0}, Lg9/a;->P()Ljava/util/Map;

    move-result-object v0

    invoke-static {v0}, Lk9/j;->g(Ljava/util/Map;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public abstract O()Ljava/lang/String;
.end method

.method public abstract P()Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end method

.method public abstract Q(Landroid/content/Context;)V
.end method

.method public abstract c(Ljava/lang/String;)Lg9/a;
.end method

.method public abstract d(Ljava/util/Map;)Lg9/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)",
            "Lg9/a;"
        }
    .end annotation
.end method

.method public e(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Boolean;)Ljava/lang/Boolean;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/lang/Class<",
            "Ljava/lang/Boolean;",
            ">;",
            "Ljava/lang/Boolean;",
            ")",
            "Ljava/lang/Boolean;"
        }
    .end annotation

    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_0

    return-object p4

    :cond_0
    instance-of p2, p1, Ljava/lang/Boolean;

    if-eqz p2, :cond_1

    check-cast p1, Ljava/lang/Boolean;

    return-object p1

    :cond_1
    return-object p4
.end method

.method public f(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Float;)Ljava/lang/Float;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/lang/Class<",
            "Ljava/lang/Float;",
            ">;",
            "Ljava/lang/Float;",
            ")",
            "Ljava/lang/Float;"
        }
    .end annotation

    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_0

    return-object p4

    :cond_0
    instance-of p2, p1, Ljava/lang/Number;

    if-eqz p2, :cond_1

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    move-result p1

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    return-object p1

    :cond_1
    instance-of p2, p1, Ljava/lang/String;

    if-eqz p2, :cond_2

    :try_start_0
    check-cast p1, Ljava/lang/String;

    invoke-static {p1}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    move-result p1

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    :cond_2
    return-object p4
.end method

.method public h(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Integer;)Ljava/lang/Integer;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/lang/Class<",
            "Ljava/lang/Integer;",
            ">;",
            "Ljava/lang/Integer;",
            ")",
            "Ljava/lang/Integer;"
        }
    .end annotation

    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_0

    return-object p4

    :cond_0
    instance-of p2, p1, Ljava/lang/Number;

    if-eqz p2, :cond_1

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    :cond_1
    return-object p4
.end method

.method public i(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Long;)Ljava/lang/Long;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/lang/Class<",
            "Ljava/lang/Long;",
            ">;",
            "Ljava/lang/Long;",
            ")",
            "Ljava/lang/Long;"
        }
    .end annotation

    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_0

    return-object p4

    :cond_0
    instance-of p2, p1, Ljava/lang/Number;

    if-eqz p2, :cond_1

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    move-result-wide p1

    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    return-object p1

    :cond_1
    const-class p2, Ljava/lang/Long;

    if-ne p3, p2, :cond_4

    instance-of p2, p1, Ljava/lang/String;

    if-eqz p2, :cond_4

    const-string p2, "(0x|#)(\\w{2})?(\\w{6})"

    const/4 v0, 0x2

    invoke-static {p2, v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    move-result-object p2

    check-cast p1, Ljava/lang/String;

    invoke-virtual {p2, p1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object p1

    invoke-virtual {p1}, Ljava/util/regex/Matcher;->find()Z

    move-result p2

    if-eqz p2, :cond_4

    invoke-virtual {p1, v0}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    move-result-object p2

    new-instance p4, Ljava/lang/StringBuilder;

    invoke-direct {p4}, Ljava/lang/StringBuilder;-><init>()V

    if-nez p2, :cond_2

    const-string p2, "FF"

    :cond_2
    invoke-virtual {p4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 p2, 0x3

    invoke-virtual {p1, p2}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-wide/16 v0, 0x0

    invoke-static {}, Lk9/o;->c()Lk9/o;

    move-result-object p2

    invoke-virtual {p2, p1}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-nez p2, :cond_3

    const/16 p2, 0x10

    invoke-static {p1, p2}, Ljava/lang/Long;->parseLong(Ljava/lang/String;I)J

    move-result-wide p1

    add-long/2addr v0, p1

    :cond_3
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    invoke-virtual {p3, p1}, Ljava/lang/Class;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Long;

    return-object p1

    :cond_4
    return-object p4
.end method

.method public j(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/lang/Class<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            ")",
            "Ljava/lang/String;"
        }
    .end annotation

    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_0

    return-object p4

    :cond_0
    instance-of p2, p1, Ljava/lang/String;

    if-eqz p2, :cond_1

    check-cast p1, Ljava/lang/String;

    return-object p1

    :cond_1
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public k(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/util/Calendar;)Ljava/util/Calendar;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/lang/Class<",
            "Ljava/util/Calendar;",
            ">;",
            "Ljava/util/Calendar;",
            ")",
            "Ljava/util/Calendar;"
        }
    .end annotation

    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_0

    return-object p4

    :cond_0
    instance-of p2, p1, Ljava/lang/String;

    if-eqz p2, :cond_1

    iget-object p2, p0, Lg9/a;->e:Lk9/n;

    check-cast p1, Ljava/lang/String;

    invoke-virtual {p2, p1}, Lk9/n;->a(Ljava/lang/String;)Ljava/util/Calendar;

    move-result-object p1

    return-object p1

    :cond_1
    return-object p4
.end method

.method public l(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/util/TimeZone;)Ljava/util/TimeZone;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/lang/Class<",
            "Ljava/util/TimeZone;",
            ">;",
            "Ljava/util/TimeZone;",
            ")",
            "Ljava/util/TimeZone;"
        }
    .end annotation

    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_0

    return-object p4

    :cond_0
    iget-object p2, p0, Lg9/a;->e:Lk9/n;

    check-cast p1, Ljava/lang/String;

    invoke-virtual {p2, p1}, Lk9/n;->b(Ljava/lang/String;)Ljava/util/TimeZone;

    move-result-object p1

    return-object p1
.end method

.method public n(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Lme/carda/awesome_notifications/core/enumerators/a;)Lme/carda/awesome_notifications/core/enumerators/a;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/lang/Class<",
            "Lme/carda/awesome_notifications/core/enumerators/a;",
            ">;",
            "Lme/carda/awesome_notifications/core/enumerators/a;",
            ")",
            "Lme/carda/awesome_notifications/core/enumerators/a;"
        }
    .end annotation

    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_0

    return-object p4

    :cond_0
    instance-of p2, p1, Ljava/lang/String;

    if-eqz p2, :cond_1

    check-cast p1, Ljava/lang/String;

    invoke-static {p1}, Lme/carda/awesome_notifications/core/enumerators/a;->i(Ljava/lang/String;)Lme/carda/awesome_notifications/core/enumerators/a;

    move-result-object p1

    return-object p1

    :cond_1
    return-object p4
.end method

.method public p(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Lme/carda/awesome_notifications/core/enumerators/b;)Lme/carda/awesome_notifications/core/enumerators/b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/lang/Class<",
            "Lme/carda/awesome_notifications/core/enumerators/b;",
            ">;",
            "Lme/carda/awesome_notifications/core/enumerators/b;",
            ")",
            "Lme/carda/awesome_notifications/core/enumerators/b;"
        }
    .end annotation

    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_0

    return-object p4

    :cond_0
    instance-of p2, p1, Ljava/lang/String;

    if-eqz p2, :cond_1

    check-cast p1, Ljava/lang/String;

    invoke-static {p1}, Lme/carda/awesome_notifications/core/enumerators/b;->i(Ljava/lang/String;)Lme/carda/awesome_notifications/core/enumerators/b;

    move-result-object p1

    return-object p1

    :cond_1
    return-object p4
.end method

.method public q(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Lme/carda/awesome_notifications/core/enumerators/c;)Lme/carda/awesome_notifications/core/enumerators/c;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/lang/Class<",
            "Lme/carda/awesome_notifications/core/enumerators/c;",
            ">;",
            "Lme/carda/awesome_notifications/core/enumerators/c;",
            ")",
            "Lme/carda/awesome_notifications/core/enumerators/c;"
        }
    .end annotation

    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_0

    return-object p4

    :cond_0
    instance-of p2, p1, Ljava/lang/String;

    if-eqz p2, :cond_1

    check-cast p1, Ljava/lang/String;

    invoke-static {p1}, Lme/carda/awesome_notifications/core/enumerators/c;->i(Ljava/lang/String;)Lme/carda/awesome_notifications/core/enumerators/c;

    move-result-object p1

    return-object p1

    :cond_1
    return-object p4
.end method

.method public r(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Lme/carda/awesome_notifications/core/enumerators/d;)Lme/carda/awesome_notifications/core/enumerators/d;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/lang/Class<",
            "Lme/carda/awesome_notifications/core/enumerators/d;",
            ">;",
            "Lme/carda/awesome_notifications/core/enumerators/d;",
            ")",
            "Lme/carda/awesome_notifications/core/enumerators/d;"
        }
    .end annotation

    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_0

    return-object p4

    :cond_0
    instance-of p2, p1, Ljava/lang/String;

    if-eqz p2, :cond_1

    check-cast p1, Ljava/lang/String;

    invoke-static {p1}, Lme/carda/awesome_notifications/core/enumerators/d;->i(Ljava/lang/String;)Lme/carda/awesome_notifications/core/enumerators/d;

    move-result-object p1

    return-object p1

    :cond_1
    return-object p4
.end method

.method public t(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Lme/carda/awesome_notifications/core/enumerators/e;)Lme/carda/awesome_notifications/core/enumerators/e;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/lang/Class<",
            "Lme/carda/awesome_notifications/core/enumerators/e;",
            ">;",
            "Lme/carda/awesome_notifications/core/enumerators/e;",
            ")",
            "Lme/carda/awesome_notifications/core/enumerators/e;"
        }
    .end annotation

    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_0

    return-object p4

    :cond_0
    instance-of p2, p1, Ljava/lang/String;

    if-eqz p2, :cond_1

    check-cast p1, Ljava/lang/String;

    invoke-static {p1}, Lme/carda/awesome_notifications/core/enumerators/e;->i(Ljava/lang/String;)Lme/carda/awesome_notifications/core/enumerators/e;

    move-result-object p1

    return-object p1

    :cond_1
    return-object p4
.end method

.method public u(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Lme/carda/awesome_notifications/core/enumerators/f;)Lme/carda/awesome_notifications/core/enumerators/f;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/lang/Class<",
            "Lme/carda/awesome_notifications/core/enumerators/f;",
            ">;",
            "Lme/carda/awesome_notifications/core/enumerators/f;",
            ")",
            "Lme/carda/awesome_notifications/core/enumerators/f;"
        }
    .end annotation

    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_0

    return-object p4

    :cond_0
    instance-of p2, p1, Ljava/lang/String;

    if-eqz p2, :cond_1

    check-cast p1, Ljava/lang/String;

    invoke-static {p1}, Lme/carda/awesome_notifications/core/enumerators/f;->i(Ljava/lang/String;)Lme/carda/awesome_notifications/core/enumerators/f;

    move-result-object p1

    return-object p1

    :cond_1
    return-object p4
.end method

.method public v(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Lme/carda/awesome_notifications/core/enumerators/h;)Lme/carda/awesome_notifications/core/enumerators/h;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/lang/Class<",
            "Lme/carda/awesome_notifications/core/enumerators/h;",
            ">;",
            "Lme/carda/awesome_notifications/core/enumerators/h;",
            ")",
            "Lme/carda/awesome_notifications/core/enumerators/h;"
        }
    .end annotation

    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_0

    return-object p4

    :cond_0
    instance-of p2, p1, Ljava/lang/String;

    if-eqz p2, :cond_1

    check-cast p1, Ljava/lang/String;

    invoke-static {p1}, Lme/carda/awesome_notifications/core/enumerators/h;->i(Ljava/lang/String;)Lme/carda/awesome_notifications/core/enumerators/h;

    move-result-object p1

    return-object p1

    :cond_1
    return-object p4
.end method

.method public w(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Lme/carda/awesome_notifications/core/enumerators/i;)Lme/carda/awesome_notifications/core/enumerators/i;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/lang/Class<",
            "Lme/carda/awesome_notifications/core/enumerators/i;",
            ">;",
            "Lme/carda/awesome_notifications/core/enumerators/i;",
            ")",
            "Lme/carda/awesome_notifications/core/enumerators/i;"
        }
    .end annotation

    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_0

    return-object p4

    :cond_0
    instance-of p2, p1, Ljava/lang/String;

    if-eqz p2, :cond_1

    check-cast p1, Ljava/lang/String;

    invoke-static {p1}, Lme/carda/awesome_notifications/core/enumerators/i;->k(Ljava/lang/String;)Lme/carda/awesome_notifications/core/enumerators/i;

    move-result-object p1

    return-object p1

    :cond_1
    return-object p4
.end method

.method public x(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Lme/carda/awesome_notifications/core/enumerators/j;)Lme/carda/awesome_notifications/core/enumerators/j;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/lang/Class<",
            "Lme/carda/awesome_notifications/core/enumerators/j;",
            ">;",
            "Lme/carda/awesome_notifications/core/enumerators/j;",
            ")",
            "Lme/carda/awesome_notifications/core/enumerators/j;"
        }
    .end annotation

    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_0

    return-object p4

    :cond_0
    instance-of p2, p1, Ljava/lang/String;

    if-eqz p2, :cond_1

    check-cast p1, Ljava/lang/String;

    invoke-static {p1}, Lme/carda/awesome_notifications/core/enumerators/j;->i(Ljava/lang/String;)Lme/carda/awesome_notifications/core/enumerators/j;

    move-result-object p1

    return-object p1

    :cond_1
    instance-of p2, p1, Lme/carda/awesome_notifications/core/enumerators/j;

    if-eqz p2, :cond_2

    check-cast p1, Lme/carda/awesome_notifications/core/enumerators/j;

    return-object p1

    :cond_2
    return-object p4
.end method

.method public y(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Lme/carda/awesome_notifications/core/enumerators/k;)Lme/carda/awesome_notifications/core/enumerators/k;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/lang/Class<",
            "Lme/carda/awesome_notifications/core/enumerators/k;",
            ">;",
            "Lme/carda/awesome_notifications/core/enumerators/k;",
            ")",
            "Lme/carda/awesome_notifications/core/enumerators/k;"
        }
    .end annotation

    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_0

    return-object p4

    :cond_0
    instance-of p2, p1, Ljava/lang/String;

    if-eqz p2, :cond_1

    check-cast p1, Ljava/lang/String;

    invoke-static {p1}, Lme/carda/awesome_notifications/core/enumerators/k;->i(Ljava/lang/String;)Lme/carda/awesome_notifications/core/enumerators/k;

    move-result-object p1

    return-object p1

    :cond_1
    instance-of p2, p1, Lme/carda/awesome_notifications/core/enumerators/k;

    if-eqz p2, :cond_2

    check-cast p1, Lme/carda/awesome_notifications/core/enumerators/k;

    return-object p1

    :cond_2
    return-object p4
.end method

.method public z(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Lme/carda/awesome_notifications/core/enumerators/n;)Lme/carda/awesome_notifications/core/enumerators/n;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/lang/Class<",
            "Lme/carda/awesome_notifications/core/enumerators/n;",
            ">;",
            "Lme/carda/awesome_notifications/core/enumerators/n;",
            ")",
            "Lme/carda/awesome_notifications/core/enumerators/n;"
        }
    .end annotation

    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_0

    return-object p4

    :cond_0
    instance-of p2, p1, Ljava/lang/String;

    if-eqz p2, :cond_1

    check-cast p1, Ljava/lang/String;

    invoke-static {p1}, Lme/carda/awesome_notifications/core/enumerators/n;->i(Ljava/lang/String;)Lme/carda/awesome_notifications/core/enumerators/n;

    move-result-object p1

    return-object p1

    :cond_1
    instance-of p2, p1, Lme/carda/awesome_notifications/core/enumerators/n;

    if-eqz p2, :cond_2

    check-cast p1, Lme/carda/awesome_notifications/core/enumerators/n;

    return-object p1

    :cond_2
    return-object p4
.end method
