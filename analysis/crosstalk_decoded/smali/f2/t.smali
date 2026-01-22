.class public Lf2/t;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Lf2/l;

.field private final b:J

.field private final c:J

.field private final d:Z


# direct methods
.method private constructor <init>(Lf2/l;JJZ)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lf2/t;->a:Lf2/l;

    iput-wide p2, p0, Lf2/t;->b:J

    iput-wide p4, p0, Lf2/t;->c:J

    iput-boolean p6, p0, Lf2/t;->d:Z

    return-void
.end method

.method public static e(Ljava/util/Map;)Lf2/t;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)",
            "Lf2/t;"
        }
    .end annotation

    if-nez p0, :cond_0

    new-instance p0, Lf2/t;

    sget-object v1, Lf2/l;->best:Lf2/l;

    const-wide/16 v2, 0x0

    const-wide/16 v4, 0x1388

    const/4 v6, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v6}, Lf2/t;-><init>(Lf2/l;JJZ)V

    return-object p0

    :cond_0
    const-string v0, "accuracy"

    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    const-string v1, "distanceFilter"

    invoke-interface {p0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    const-string v2, "timeInterval"

    invoke-interface {p0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    const-string v3, "useMSLAltitude"

    invoke-interface {p0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Boolean;

    sget-object v3, Lf2/l;->best:Lf2/l;

    const/4 v4, 0x1

    if-eqz v0, :cond_6

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-eqz v0, :cond_5

    if-eq v0, v4, :cond_4

    const/4 v5, 0x2

    if-eq v0, v5, :cond_3

    const/4 v5, 0x3

    if-eq v0, v5, :cond_2

    const/4 v5, 0x5

    if-eq v0, v5, :cond_1

    goto :goto_0

    :cond_1
    sget-object v3, Lf2/l;->bestForNavigation:Lf2/l;

    goto :goto_0

    :cond_2
    sget-object v3, Lf2/l;->high:Lf2/l;

    goto :goto_0

    :cond_3
    sget-object v3, Lf2/l;->medium:Lf2/l;

    goto :goto_0

    :cond_4
    sget-object v3, Lf2/l;->low:Lf2/l;

    goto :goto_0

    :cond_5
    sget-object v3, Lf2/l;->lowest:Lf2/l;

    :cond_6
    :goto_0
    move-object v6, v3

    new-instance v0, Lf2/t;

    if-eqz v1, :cond_7

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    int-to-long v7, v1

    goto :goto_1

    :cond_7
    const-wide/16 v7, 0x0

    :goto_1
    if-eqz v2, :cond_8

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v1

    int-to-long v1, v1

    goto :goto_2

    :cond_8
    const-wide/16 v1, 0x1388

    :goto_2
    move-wide v9, v1

    if-eqz p0, :cond_9

    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p0

    if-eqz p0, :cond_9

    const/4 v11, 0x1

    goto :goto_3

    :cond_9
    const/4 v4, 0x0

    const/4 v11, 0x0

    :goto_3
    move-object v5, v0

    invoke-direct/range {v5 .. v11}, Lf2/t;-><init>(Lf2/l;JJZ)V

    return-object v0
.end method


# virtual methods
.method public a()Lf2/l;
    .locals 1

    iget-object v0, p0, Lf2/t;->a:Lf2/l;

    return-object v0
.end method

.method public b()J
    .locals 2

    iget-wide v0, p0, Lf2/t;->b:J

    return-wide v0
.end method

.method public c()J
    .locals 2

    iget-wide v0, p0, Lf2/t;->c:J

    return-wide v0
.end method

.method public d()Z
    .locals 1

    iget-boolean v0, p0, Lf2/t;->d:Z

    return v0
.end method
