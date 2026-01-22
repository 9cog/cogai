.class public Lf9/p;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Lg9/a;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# static fields
.field private static e:Ljava/lang/String;


# instance fields
.field private final a:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "TT;>;"
        }
    .end annotation
.end field

.field private b:Lz8/g;

.field private c:Ljava/lang/String;

.field private final d:Lk9/o;


# direct methods
.method public constructor <init>(Lk9/o;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk9/o;",
            "Ljava/lang/String;",
            "Ljava/lang/Class<",
            "TT;>;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v0, "default"

    iput-object v0, p0, Lf9/p;->c:Ljava/lang/String;

    iput-object p3, p0, Lf9/p;->a:Ljava/lang/Class;

    iput-object p1, p0, Lf9/p;->d:Lk9/o;

    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "sharedManager."

    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, "."

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    :try_start_0
    invoke-virtual {p1, p2}, Lk9/o;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lf9/p;->c:Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    iput-object p2, p0, Lf9/p;->c:Ljava/lang/String;

    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p3

    new-instance p4, Ljava/lang/StringBuilder;

    invoke-direct {p4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "SharedManager could not be correctly initialized: "

    invoke-virtual {p4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance p4, Ljava/lang/StringBuilder;

    invoke-direct {p4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "initialization."

    invoke-virtual {p4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    const-string p4, "SharedManager"

    const-string v0, "SHARED_PREFERENCES_NOT_AVAILABLE"

    invoke-virtual {p3, p4, v0, p1, p2}, Lb9/b;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    :goto_0
    return-void
.end method

.method private b(Landroid/content/Context;Landroid/content/SharedPreferences;)Lz8/g;
    .locals 5

    iget-object v0, p0, Lf9/p;->b:Lz8/g;

    iget-object v1, p0, Lf9/p;->c:Ljava/lang/String;

    const-string v2, "conv"

    const/4 v3, 0x0

    invoke-virtual {v0, p1, v2, v1, v3}, Lz8/g;->l(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object p1, p0, Lf9/p;->b:Lz8/g;

    return-object p1

    :cond_0
    iget-object v0, p0, Lf9/p;->b:Lz8/g;

    iget-object v1, p0, Lf9/p;->c:Ljava/lang/String;

    invoke-virtual {v0, p1, v1}, Lz8/g;->P(Landroid/content/Context;Ljava/lang/String;)I

    move-result v0

    if-nez v0, :cond_2

    :try_start_0
    invoke-interface {p2}, Landroid/content/SharedPreferences;->getAll()Ljava/util/Map;

    move-result-object p2

    if-eqz p2, :cond_2

    invoke-interface {p2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p2

    invoke-interface {p2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_1
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map$Entry;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    instance-of v3, v0, Ljava/lang/String;

    if-eqz v3, :cond_1

    iget-object v3, p0, Lf9/p;->b:Lz8/g;

    iget-object v4, p0, Lf9/p;->c:Ljava/lang/String;

    check-cast v0, Ljava/lang/String;

    invoke-virtual {v3, p1, v4, v1, v0}, Lz8/g;->O(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p2

    const-string v0, "SharedManager"

    const-string v1, "SHARED_PREFERENCES_NOT_AVAILABLE"

    const-string v2, "sharedPreferences.getAllObjects"

    invoke-virtual {p2, v0, v1, v2, p1}, Lb9/b;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)Lb9/a;

    move-result-object p1

    throw p1

    :cond_2
    iget-object p2, p0, Lf9/p;->b:Lz8/g;

    iget-object v0, p0, Lf9/p;->c:Ljava/lang/String;

    const/4 v1, 0x1

    invoke-virtual {p2, p1, v2, v0, v1}, Lz8/g;->J(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Z)Z

    iget-object p1, p0, Lf9/p;->b:Lz8/g;

    return-object p1
.end method

.method private e(Landroid/content/Context;)Lz8/g;
    .locals 4

    invoke-static {p1}, Lz8/i;->a(Landroid/content/Context;)V

    sget-object v0, Lf9/p;->e:Ljava/lang/String;

    if-nez v0, :cond_0

    invoke-static {p1}, Lt8/a;->K(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lf9/p;->e:Ljava/lang/String;

    :cond_0
    iget-object v0, p0, Lf9/p;->c:Ljava/lang/String;

    const/4 v1, 0x0

    invoke-virtual {p1, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v0

    if-eqz v0, :cond_2

    iget-object v1, p0, Lf9/p;->b:Lz8/g;

    if-nez v1, :cond_1

    invoke-static {p1}, Lz8/g;->n(Landroid/content/Context;)Lz8/g;

    move-result-object v1

    iput-object v1, p0, Lf9/p;->b:Lz8/g;

    :cond_1
    invoke-direct {p0, p1, v0}, Lf9/p;->b(Landroid/content/Context;Landroid/content/SharedPreferences;)Lz8/g;

    move-result-object p1

    return-object p1

    :cond_2
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string v0, "SharedManager"

    const-string v1, "SHARED_PREFERENCES_NOT_AVAILABLE"

    const-string v2, "SharedPreferences.getSharedPreferences is not available"

    const-string v3, "sharedPreferences.getSharedInstance"

    invoke-virtual {p1, v0, v1, v2, v3}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1
.end method


# virtual methods
.method public a(Landroid/content/Context;)Z
    .locals 4

    :try_start_0
    invoke-direct {p0, p1}, Lf9/p;->e(Landroid/content/Context;)Lz8/g;

    move-result-object v0

    invoke-virtual {v0, p1}, Lz8/g;->b(Landroid/content/Context;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    const/4 p1, 0x1

    return p1

    :catch_0
    move-exception p1

    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object v0

    const-string v1, "SharedManager"

    const-string v2, "SHARED_PREFERENCES_NOT_AVAILABLE"

    const-string v3, "sharedPreferences.commit"

    invoke-virtual {v0, v1, v2, v3, p1}, Lb9/b;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)Lb9/a;

    move-result-object p1

    throw p1
.end method

.method public c(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Lg9/a;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")TT;"
        }
    .end annotation

    :try_start_0
    invoke-direct {p0, p1}, Lf9/p;->e(Landroid/content/Context;)Lz8/g;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, p1, p2, p3, v1}, Lz8/g;->v(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iget-object p2, p0, Lf9/p;->d:Lk9/o;

    invoke-virtual {p2, p1}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-nez p2, :cond_0

    iget-object p2, p0, Lf9/p;->a:Ljava/lang/Class;

    invoke-virtual {p2}, Ljava/lang/Class;->newInstance()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lg9/a;

    invoke-virtual {p2, p1}, Lg9/a;->c(Ljava/lang/String;)Lg9/a;

    move-result-object p1
    :try_end_0
    .catch Lb9/a; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    if-eqz p1, :cond_0

    move-object v1, p1

    :cond_0
    return-object v1

    :catch_0
    move-exception p1

    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p2

    const-string p3, "SharedManager"

    const-string v0, "SHARED_PREFERENCES_NOT_AVAILABLE"

    const-string v1, "sharedPreferences.get"

    invoke-virtual {p2, p3, v0, v1, p1}, Lb9/b;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)Lb9/a;

    move-result-object p1

    throw p1

    :catch_1
    move-exception p1

    throw p1
.end method

.method public d(Landroid/content/Context;Ljava/lang/String;)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "TT;>;"
        }
    .end annotation

    const-string v0, "sharedPreferences.getAllObjects"

    const-string v1, "SHARED_PREFERENCES_NOT_AVAILABLE"

    const-string v2, "SharedManager"

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    :try_start_0
    invoke-direct {p0, p1}, Lf9/p;->e(Landroid/content/Context;)Lz8/g;

    move-result-object v4

    invoke-virtual {v4, p1, p2}, Lz8/g;->i(Landroid/content/Context;Ljava/lang/String;)Ljava/util/Map;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/util/Map$Entry;

    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object p2

    instance-of v4, p2, Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    if-nez v4, :cond_0

    goto :goto_0

    :cond_0
    :try_start_1
    iget-object v4, p0, Lf9/p;->a:Ljava/lang/Class;

    invoke-virtual {v4}, Ljava/lang/Class;->newInstance()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lg9/a;

    check-cast p2, Ljava/lang/String;

    invoke-virtual {v4, p2}, Lg9/a;->c(Ljava/lang/String;)Lg9/a;

    move-result-object p2

    invoke-interface {v3, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_0

    :catch_0
    move-exception p2

    :try_start_2
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object v4

    invoke-virtual {v4, v2, v1, v0, p2}, Lb9/b;->g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    goto :goto_0

    :cond_1
    return-object v3

    :catch_1
    move-exception p1

    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p2

    invoke-virtual {p2, v2, v1, v0, p1}, Lb9/b;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)Lb9/a;

    move-result-object p1

    throw p1
.end method

.method public f(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Boolean;
    .locals 2

    :try_start_0
    invoke-direct {p0, p1}, Lf9/p;->e(Landroid/content/Context;)Lz8/g;

    move-result-object v0

    invoke-virtual {v0, p1, p2, p3}, Lz8/g;->I(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;
    :try_end_0
    .catch Lb9/a; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    move-exception p1

    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p2

    const-string p3, "SharedManager"

    const-string v0, "SHARED_PREFERENCES_NOT_AVAILABLE"

    const-string v1, "sharedPreferences.remove"

    invoke-virtual {p2, p3, v0, v1, p1}, Lb9/b;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)Lb9/a;

    move-result-object p1

    throw p1

    :catch_1
    move-exception p1

    throw p1
.end method

.method public g(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/Boolean;
    .locals 3

    :try_start_0
    invoke-direct {p0, p1}, Lf9/p;->e(Landroid/content/Context;)Lz8/g;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lz8/g;->F(Landroid/content/Context;Ljava/lang/String;)V

    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;
    :try_end_0
    .catch Lb9/a; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    move-exception p1

    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p2

    const-string v0, "SharedManager"

    const-string v1, "SHARED_PREFERENCES_NOT_AVAILABLE"

    const-string v2, "sharedPreferences.removeAll"

    invoke-virtual {p2, v0, v1, v2, p1}, Lb9/b;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)Lb9/a;

    move-result-object p1

    throw p1

    :catch_1
    move-exception p1

    throw p1
.end method

.method public h(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lg9/a;)Ljava/lang/Boolean;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "TT;)",
            "Ljava/lang/Boolean;"
        }
    .end annotation

    :try_start_0
    invoke-direct {p0, p1}, Lf9/p;->e(Landroid/content/Context;)Lz8/g;

    move-result-object v0

    invoke-virtual {p4}, Lg9/a;->O()Ljava/lang/String;

    move-result-object p4

    invoke-virtual {v0, p1, p2, p3, p4}, Lz8/g;->O(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;
    :try_end_0
    .catch Lb9/a; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    move-exception p1

    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p2

    const-string p3, "SharedManager"

    const-string p4, "SHARED_PREFERENCES_NOT_AVAILABLE"

    const-string v0, "sharedPreferences.set"

    invoke-virtual {p2, p3, p4, v0, p1}, Lb9/b;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)Lb9/a;

    move-result-object p1

    throw p1

    :catch_1
    move-exception p1

    throw p1
.end method
