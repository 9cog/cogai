.class public Lf9/g;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final b:Lf9/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lf9/p<",
            "Lg9/b;",
            ">;"
        }
    .end annotation
.end field

.field private static c:Lf9/g;


# instance fields
.field private a:Lz8/g;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, Lf9/p;

    invoke-static {}, Lk9/o;->c()Lk9/o;

    move-result-object v1

    const-class v2, Lg9/b;

    const-string v3, "DefaultsManager"

    const-string v4, "DefaultsModel"

    invoke-direct {v0, v1, v3, v2, v4}, Lf9/p;-><init>(Lk9/o;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/String;)V

    sput-object v0, Lf9/g;->b:Lf9/p;

    return-void
.end method

.method private constructor <init>(Landroid/content/Context;)V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, Lz8/g;->n(Landroid/content/Context;)Lz8/g;

    move-result-object v0

    iput-object v0, p0, Lf9/g;->a:Lz8/g;

    :try_start_0
    invoke-static {p1}, Lf9/g;->e(Landroid/content/Context;)Lg9/b;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v1, v0, Lg9/b;->i:Ljava/lang/String;

    invoke-virtual {p0, p1, v1}, Lf9/g;->k(Landroid/content/Context;Ljava/lang/String;)Z

    iget-object v1, v0, Lg9/b;->k:Ljava/lang/String;

    invoke-static {v1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    invoke-virtual {p0, p1, v1}, Lf9/g;->j(Landroid/content/Context;Ljava/lang/Long;)Z

    iget-object v0, v0, Lg9/b;->j:Ljava/lang/String;

    invoke-static {v0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-virtual {p0, p1, v0}, Lf9/g;->h(Landroid/content/Context;Ljava/lang/Long;)Z

    const/4 v0, 0x0

    invoke-static {p1, v0}, Lf9/g;->g(Landroid/content/Context;Lg9/b;)V
    :try_end_0
    .catch Lb9/a; {:try_start_0 .. :try_end_0} :catch_0

    :cond_0
    return-void

    :catch_0
    move-exception p1

    new-instance v0, Ljava/lang/RuntimeException;

    invoke-direct {v0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw v0
.end method

.method private static e(Landroid/content/Context;)Lg9/b;
    .locals 3

    sget-object v0, Lf9/g;->b:Lf9/p;

    const-string v1, "defaults"

    const-string v2, "Defaults"

    invoke-virtual {v0, p0, v1, v2}, Lf9/p;->c(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Lg9/a;

    move-result-object p0

    check-cast p0, Lg9/b;

    return-object p0
.end method

.method public static f(Landroid/content/Context;)Lf9/g;
    .locals 1

    sget-object v0, Lf9/g;->c:Lf9/g;

    if-nez v0, :cond_0

    new-instance v0, Lf9/g;

    invoke-direct {v0, p0}, Lf9/g;-><init>(Landroid/content/Context;)V

    sput-object v0, Lf9/g;->c:Lf9/g;

    :cond_0
    sget-object p0, Lf9/g;->c:Lf9/g;

    return-object p0
.end method

.method private static g(Landroid/content/Context;Lg9/b;)V
    .locals 3

    const-string v0, "Defaults"

    const-string v1, "defaults"

    if-eqz p1, :cond_0

    sget-object v2, Lf9/g;->b:Lf9/p;

    invoke-virtual {v2, p0, v1, v0, p1}, Lf9/p;->h(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lg9/a;)Ljava/lang/Boolean;

    goto :goto_0

    :cond_0
    sget-object p1, Lf9/g;->b:Lf9/p;

    invoke-virtual {p1, p0, v1, v0}, Lf9/p;->f(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Boolean;

    :goto_0
    return-void
.end method


# virtual methods
.method public a(Landroid/content/Context;)V
    .locals 1

    sget-object v0, Lf9/g;->b:Lf9/p;

    invoke-virtual {v0, p1}, Lf9/p;->a(Landroid/content/Context;)Z

    return-void
.end method

.method public b(Landroid/content/Context;)Ljava/lang/Long;
    .locals 6

    iget-object v0, p0, Lf9/g;->a:Lz8/g;

    const-string v2, "defaults"

    const-string v3, "actionHandle"

    const-wide/16 v4, 0x0

    move-object v1, p1

    invoke-virtual/range {v0 .. v5}, Lz8/g;->r(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;J)J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    return-object p1
.end method

.method public c(Landroid/content/Context;)Ljava/lang/Long;
    .locals 6

    iget-object v0, p0, Lf9/g;->a:Lz8/g;

    const-string v2, "defaults"

    const-string v3, "awesomeDartBGHandle"

    const-wide/16 v4, 0x0

    move-object v1, p1

    invoke-virtual/range {v0 .. v5}, Lz8/g;->r(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;J)J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    return-object p1
.end method

.method public d(Landroid/content/Context;)Ljava/lang/String;
    .locals 4

    iget-object v0, p0, Lf9/g;->a:Lz8/g;

    const-string v1, "defaults"

    const-string v2, "defaultIcon"

    const/4 v3, 0x0

    invoke-virtual {v0, p1, v1, v2, v3}, Lz8/g;->v(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public h(Landroid/content/Context;Ljava/lang/Long;)Z
    .locals 6

    iget-object v0, p0, Lf9/g;->a:Lz8/g;

    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    move-result-wide v4

    const-string v2, "defaults"

    const-string v3, "actionHandle"

    move-object v1, p1

    invoke-virtual/range {v0 .. v5}, Lz8/g;->N(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;J)Z

    move-result p1

    return p1
.end method

.method public i(Landroid/content/Context;Ljava/lang/Long;)Z
    .locals 6

    iget-object v0, p0, Lf9/g;->a:Lz8/g;

    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    move-result-wide v4

    const-string v2, "defaults"

    const-string v3, "createdHandle"

    move-object v1, p1

    invoke-virtual/range {v0 .. v5}, Lz8/g;->N(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;J)Z

    move-result p1

    return p1
.end method

.method public j(Landroid/content/Context;Ljava/lang/Long;)Z
    .locals 6

    iget-object v0, p0, Lf9/g;->a:Lz8/g;

    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    move-result-wide v4

    const-string v2, "defaults"

    const-string v3, "awesomeDartBGHandle"

    move-object v1, p1

    invoke-virtual/range {v0 .. v5}, Lz8/g;->N(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;J)Z

    move-result p1

    return p1
.end method

.method public k(Landroid/content/Context;Ljava/lang/String;)Z
    .locals 3

    iget-object v0, p0, Lf9/g;->a:Lz8/g;

    const-string v1, "defaults"

    const-string v2, "defaultIcon"

    invoke-virtual {v0, p1, v1, v2, p2}, Lz8/g;->O(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    move-result p1

    return p1
.end method

.method public l(Landroid/content/Context;Ljava/lang/Long;)Z
    .locals 6

    iget-object v0, p0, Lf9/g;->a:Lz8/g;

    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    move-result-wide v4

    const-string v2, "defaults"

    const-string v3, "dismissedHandle"

    move-object v1, p1

    invoke-virtual/range {v0 .. v5}, Lz8/g;->N(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;J)Z

    move-result p1

    return p1
.end method

.method public m(Landroid/content/Context;Ljava/lang/Long;)Z
    .locals 6

    iget-object v0, p0, Lf9/g;->a:Lz8/g;

    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    move-result-wide v4

    const-string v2, "defaults"

    const-string v3, "displayedHandle"

    move-object v1, p1

    invoke-virtual/range {v0 .. v5}, Lz8/g;->N(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;J)Z

    move-result p1

    return p1
.end method
