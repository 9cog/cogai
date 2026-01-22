.class public final Ljbg;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public final a:Ljava/lang/Object;

.field public final b:Ljava/lang/Object;

.field public final c:Ljava/lang/Object;

.field public d:Ljava/lang/Object;

.field public final e:Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(Lafn;Lagt;)V
    .locals 2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ljbg;->c:Ljava/lang/Object;

    iput-object p2, p0, Ljbg;->a:Ljava/lang/Object;

    iget-object v0, p1, Lafn;->d:Ljava/util/List;

    iput-object v0, p0, Ljbg;->e:Ljava/lang/Object;

    iget-object v0, p1, Lafn;->a:Landroid/content/Context;

    invoke-static {v0}, Lwq;->i(Landroid/content/Context;)Lajo;

    move-result-object v0

    iget-object v1, p1, Lafn;->b:Ljava/lang/String;

    iput-object v1, v0, Lajo;->a:Ljava/lang/String;

    new-instance v1, Lagj;

    iget p2, p2, Lagt;->a:I

    invoke-direct {v1, p0, p2}, Lagj;-><init>(Ljbg;I)V

    iput-object v1, v0, Lajo;->b:Lajn;

    .line 3
    invoke-virtual {v0}, Lajo;->a()Lajp;

    move-result-object p2

    new-instance v0, Laia;

    new-instance v1, Lbdx;

    iget-object p1, p1, Lafn;->c:Lajq;

    .line 4
    invoke-interface {p1, p2}, Lajq;->a(Lajp;)Lajr;

    move-result-object p1

    invoke-direct {v1, p1}, Lbdx;-><init>(Lajr;)V

    .line 5
    invoke-direct {v0, v1}, Laia;-><init>(Lbdx;)V

    iput-object v0, p0, Ljbg;->b:Ljava/lang/Object;

    .line 6
    invoke-direct {p0}, Ljbg;->d()V

    return-void
.end method

.method public constructor <init>(Lafn;Loft;)V
    .locals 20

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    .line 7
    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    iput-object v1, v0, Ljbg;->c:Ljava/lang/Object;

    new-instance v2, Lagi;

    invoke-direct {v2}, Lagi;-><init>()V

    iput-object v2, v0, Ljbg;->a:Ljava/lang/Object;

    iget-object v2, v1, Lafn;->d:Ljava/util/List;

    iput-object v2, v0, Ljbg;->e:Ljava/lang/Object;

    new-instance v2, Lagk;

    invoke-direct {v2, v0}, Lagk;-><init>(Ljbg;)V

    iget-object v3, v1, Lafn;->d:Ljava/util/List;

    new-instance v4, Lagl;

    invoke-direct {v4, v2}, Lagl;-><init>(Loft;)V

    invoke-static {v3, v4}, Lobr;->an(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v10

    iget-object v6, v1, Lafn;->a:Landroid/content/Context;

    iget-object v7, v1, Lafn;->b:Ljava/lang/String;

    iget-object v8, v1, Lafn;->c:Lajq;

    iget-object v9, v1, Lafn;->n:Lbdx;

    iget-boolean v11, v1, Lafn;->e:Z

    iget-object v12, v1, Lafn;->f:Lagn;

    iget-object v13, v1, Lafn;->g:Ljava/util/concurrent/Executor;

    iget-object v14, v1, Lafn;->h:Ljava/util/concurrent/Executor;

    iget-boolean v15, v1, Lafn;->i:Z

    iget-boolean v2, v1, Lafn;->j:Z

    iget-object v3, v1, Lafn;->k:Ljava/util/Set;

    iget-object v4, v1, Lafn;->l:Ljava/util/List;

    iget-object v1, v1, Lafn;->m:Ljava/util/List;

    .line 8
    const-string v5, "context"

    invoke-static {v6, v5}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v5, "journalMode"

    invoke-static {v12, v5}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v5, Lafn;

    move-object/from16 p1, v5

    move/from16 v16, v2

    move-object/from16 v17, v3

    move-object/from16 v18, v4

    move-object/from16 v19, v1

    .line 9
    invoke-direct/range {v5 .. v19}, Lafn;-><init>(Landroid/content/Context;Ljava/lang/String;Lajq;Lbdx;Ljava/util/List;ZLagn;Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;ZZLjava/util/Set;Ljava/util/List;Ljava/util/List;)V

    new-instance v1, Laia;

    new-instance v2, Lbdx;

    move-object/from16 v4, p1

    move-object/from16 v3, p2

    .line 10
    invoke-interface {v3, v4}, Loft;->a(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    .line 11
    invoke-direct {v2, v3}, Lbdx;-><init>(Lajr;)V

    .line 12
    invoke-direct {v1, v2}, Laia;-><init>(Lbdx;)V

    iput-object v1, v0, Ljbg;->b:Ljava/lang/Object;

    .line 13
    invoke-direct/range {p0 .. p0}, Ljbg;->d()V

    return-void
.end method

.method public constructor <init>(Landroid/graphics/drawable/Drawable$Callback;)V
    .locals 1

    .line 14
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lbch;

    invoke-direct {v0}, Lbch;-><init>()V

    iput-object v0, p0, Ljbg;->a:Ljava/lang/Object;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Ljbg;->e:Ljava/lang/Object;

    new-instance v0, Ljava/util/HashMap;

    .line 15
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Ljbg;->b:Ljava/lang/Object;

    const-string v0, ".ttf"

    iput-object v0, p0, Ljbg;->d:Ljava/lang/Object;

    .line 16
    instance-of v0, p1, Landroid/view/View;

    if-nez v0, :cond_0

    const-string p1, "LottieDrawable must be inside of a view for images to work."

    .line 17
    invoke-static {p1}, Lbfq;->a(Ljava/lang/String;)V

    const/4 p1, 0x0

    iput-object p1, p0, Ljbg;->c:Ljava/lang/Object;

    return-void

    .line 18
    :cond_0
    check-cast p1, Landroid/view/View;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    move-result-object p1

    iput-object p1, p0, Ljbg;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 22
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ljbg;->a:Ljava/lang/Object;

    const-string p1, ""

    iput-object p1, p0, Ljbg;->d:Ljava/lang/Object;

    sget-object p1, Ljbl;->a:Ljbl;

    iput-object p1, p0, Ljbg;->c:Ljava/lang/Object;

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Ljbg;->b:Ljava/lang/Object;

    new-instance p1, Ljava/util/LinkedHashMap;

    .line 23
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p1, p0, Ljbg;->e:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ljbg;)V
    .locals 2

    iget-object v0, p1, Ljbg;->a:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    .line 19
    invoke-direct {p0, v0}, Ljbg;-><init>(Ljava/lang/String;)V

    iget-object v0, p1, Ljbg;->d:Ljava/lang/Object;

    iput-object v0, p0, Ljbg;->d:Ljava/lang/Object;

    iget-object v0, p1, Ljbg;->c:Ljava/lang/Object;

    iput-object v0, p0, Ljbg;->c:Ljava/lang/Object;

    iget-object v0, p0, Ljbg;->b:Ljava/lang/Object;

    iget-object v1, p1, Ljbg;->b:Ljava/lang/Object;

    .line 20
    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    iget-object p0, p0, Ljbg;->e:Ljava/lang/Object;

    iget-object p1, p1, Ljbg;->e:Ljava/lang/Object;

    .line 21
    invoke-interface {p0, p1}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    return-void
.end method

.method private final d()V
    .locals 2

    .line 1
    sget-object v0, Lagn;->c:Lagn;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljbg;->a()Lajr;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    iget-object p0, p0, Ljbg;->c:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast p0, Lafn;

    .line 12
    .line 13
    iget-object p0, p0, Lafn;->f:Lagn;

    .line 14
    .line 15
    if-ne p0, v0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    :goto_0
    invoke-interface {v1, p0}, Lajr;->c(Z)V

    .line 21
    .line 22
    .line 23
    :cond_1
    return-void
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method


# virtual methods
.method public final a()Lajr;
    .locals 3

    .line 1
    iget-object p0, p0, Ljbg;->b:Ljava/lang/Object;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    instance-of v1, p0, Laia;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    if-eq v0, v1, :cond_0

    .line 8
    .line 9
    move-object p0, v2

    .line 10
    :cond_0
    if-eqz p0, :cond_1

    .line 11
    .line 12
    check-cast p0, Laia;

    .line 13
    .line 14
    iget-object p0, p0, Laia;->b:Lbdx;

    .line 15
    .line 16
    iget-object p0, p0, Lbdx;->a:Ljava/lang/Object;

    .line 17
    .line 18
    return-object p0

    .line 19
    :cond_1
    return-object v2
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method

.method public final b()Z
    .locals 0

    .line 1
    iget-object p0, p0, Ljbg;->d:Ljava/lang/Object;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0}, Lajm;->j()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final c(Lbdx;)V
    .locals 1

    .line 1
    const-string v0, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Ljbg;->a:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, Lagt;

    .line 9
    .line 10
    iget-object p0, p0, Lagt;->b:Ljava/lang/String;

    .line 11
    .line 12
    invoke-static {p0}, Lyf;->f(Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    return-void
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method
