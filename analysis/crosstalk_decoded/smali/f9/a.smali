.class public Lf9/a;
.super Lf9/j;
.source "SourceFile"


# static fields
.field private static c:Lf9/a;


# instance fields
.field private final a:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Lh9/a;",
            ">;"
        }
    .end annotation
.end field

.field private b:Lh9/a;


# direct methods
.method private constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lf9/j;-><init>()V

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lf9/a;->a:Ljava/util/Map;

    return-void
.end method

.method public static f()Lf9/a;
    .locals 1

    sget-object v0, Lf9/a;->c:Lf9/a;

    if-nez v0, :cond_0

    new-instance v0, Lf9/a;

    invoke-direct {v0}, Lf9/a;-><init>()V

    sput-object v0, Lf9/a;->c:Lf9/a;

    :cond_0
    sget-object v0, Lf9/a;->c:Lf9/a;

    return-object v0
.end method


# virtual methods
.method public d(Landroid/content/Context;)Z
    .locals 0

    const/4 p1, 0x1

    return p1
.end method

.method public e()Lh9/a;
    .locals 1

    iget-object v0, p0, Lf9/a;->b:Lh9/a;

    return-object v0
.end method

.method public g(Landroid/content/Context;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Ljava/util/List<",
            "Lh9/a;",
            ">;"
        }
    .end annotation

    new-instance p1, Ljava/util/ArrayList;

    iget-object v0, p0, Lf9/a;->a:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    return-object p1
.end method

.method public h(Landroid/content/Context;Ljava/lang/Integer;)Z
    .locals 0

    iget-object p1, p0, Lf9/a;->a:Ljava/util/Map;

    invoke-interface {p1, p2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    const/4 p1, 0x1

    return p1
.end method

.method public i(Landroid/content/Context;)Z
    .locals 0

    const/4 p1, 0x0

    iput-object p1, p0, Lf9/a;->b:Lh9/a;

    iget-object p1, p0, Lf9/a;->a:Ljava/util/Map;

    invoke-interface {p1}, Ljava/util/Map;->clear()V

    const/4 p1, 0x1

    return p1
.end method

.method public j(Landroid/content/Context;Lh9/a;)Z
    .locals 1

    iget-object p1, p0, Lf9/a;->a:Ljava/util/Map;

    iget-object v0, p2, Lg9/g;->k:Ljava/lang/Integer;

    invoke-interface {p1, v0, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public k(Landroid/content/Context;Lh9/a;)V
    .locals 0

    iput-object p2, p0, Lf9/a;->b:Lh9/a;

    return-void
.end method
