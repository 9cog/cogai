.class public Lr3/jb;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Closeable;


# static fields
.field private static final l:Ljava/util/Map;


# instance fields
.field private final e:Ljava/lang/String;

.field private f:I

.field private g:D

.field private h:J

.field private i:J

.field private j:J

.field private k:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    sput-object v0, Lr3/jb;->l:Ljava/util/Map;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-wide/32 v0, 0x7fffffff

    iput-wide v0, p0, Lr3/jb;->j:J

    const-wide/32 v0, -0x80000000

    iput-wide v0, p0, Lr3/jb;->k:J

    iput-object p1, p0, Lr3/jb;->e:Ljava/lang/String;

    return-void
.end method

.method synthetic constructor <init>(Ljava/lang/String;Lr3/ib;)V
    .locals 0

    const-string p1, "unusedTag"

    invoke-direct {p0, p1}, Lr3/jb;-><init>(Ljava/lang/String;)V

    return-void
.end method

.method private final a()V
    .locals 2

    const/4 v0, 0x0

    iput v0, p0, Lr3/jb;->f:I

    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lr3/jb;->g:D

    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lr3/jb;->h:J

    const-wide/32 v0, 0x7fffffff

    iput-wide v0, p0, Lr3/jb;->j:J

    const-wide/32 v0, -0x80000000

    iput-wide v0, p0, Lr3/jb;->k:J

    return-void
.end method

.method public static h(Ljava/lang/String;)Lr3/jb;
    .locals 2

    invoke-static {}, Lr3/jc;->a()Lr3/jc;

    invoke-static {}, Lr3/jc;->b()Z

    move-result p0

    if-nez p0, :cond_0

    invoke-static {}, Lr3/hb;->i()Lr3/hb;

    move-result-object p0

    return-object p0

    :cond_0
    sget-object p0, Lr3/jb;->l:Ljava/util/Map;

    const-string v0, "detectorTaskWithResource#run"

    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-nez v1, :cond_1

    new-instance v1, Lr3/jb;

    invoke-direct {v1, v0}, Lr3/jb;-><init>(Ljava/lang/String;)V

    invoke-interface {p0, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lr3/jb;

    return-object p0
.end method


# virtual methods
.method public b()Lr3/jb;
    .locals 4

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtimeNanos()J

    move-result-wide v0

    const-wide/16 v2, 0x3e8

    div-long/2addr v0, v2

    iput-wide v0, p0, Lr3/jb;->h:J

    return-object p0
.end method

.method public c(J)V
    .locals 7

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtimeNanos()J

    move-result-wide v0

    const-wide/16 v2, 0x3e8

    div-long/2addr v0, v2

    iget-wide v2, p0, Lr3/jb;->i:J

    const-wide/16 v4, 0x0

    cmp-long v6, v2, v4

    if-eqz v6, :cond_0

    sub-long v2, v0, v2

    const-wide/32 v4, 0xf4240

    cmp-long v6, v2, v4

    if-ltz v6, :cond_0

    invoke-direct {p0}, Lr3/jb;->a()V

    :cond_0
    iput-wide v0, p0, Lr3/jb;->i:J

    iget v0, p0, Lr3/jb;->f:I

    const/4 v1, 0x1

    add-int/2addr v0, v1

    iput v0, p0, Lr3/jb;->f:I

    iget-wide v2, p0, Lr3/jb;->g:D

    long-to-double v4, p1

    add-double/2addr v2, v4

    iput-wide v2, p0, Lr3/jb;->g:D

    iget-wide v2, p0, Lr3/jb;->j:J

    invoke-static {v2, v3, p1, p2}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v2

    iput-wide v2, p0, Lr3/jb;->j:J

    iget-wide v2, p0, Lr3/jb;->k:J

    invoke-static {v2, v3, p1, p2}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v2

    iput-wide v2, p0, Lr3/jb;->k:J

    iget v0, p0, Lr3/jb;->f:I

    rem-int/lit8 v0, v0, 0x32

    if-nez v0, :cond_1

    sget-object v0, Ljava/util/Locale;->US:Ljava/util/Locale;

    const/4 v2, 0x6

    new-array v2, v2, [Ljava/lang/Object;

    const/4 v3, 0x0

    iget-object v4, p0, Lr3/jb;->e:Ljava/lang/String;

    aput-object v4, v2, v3

    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    aput-object p1, v2, v1

    const/4 p1, 0x2

    iget p2, p0, Lr3/jb;->f:I

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    aput-object p2, v2, p1

    const/4 p1, 0x3

    iget-wide v3, p0, Lr3/jb;->j:J

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p2

    aput-object p2, v2, p1

    const/4 p1, 0x4

    iget-wide v3, p0, Lr3/jb;->k:J

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p2

    aput-object p2, v2, p1

    const/4 p1, 0x5

    iget-wide v3, p0, Lr3/jb;->g:D

    iget p2, p0, Lr3/jb;->f:I

    int-to-double v5, p2

    div-double/2addr v3, v5

    double-to-int p2, v3

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    aput-object p2, v2, p1

    const-string p1, "[%s] cur=%dus, counts=%d, min=%dus, max=%dus, avg=%dus"

    invoke-static {v0, p1, v2}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    invoke-static {}, Lr3/jc;->a()Lr3/jc;

    :cond_1
    iget p1, p0, Lr3/jb;->f:I

    rem-int/lit16 p1, p1, 0x1f4

    if-nez p1, :cond_2

    invoke-direct {p0}, Lr3/jb;->a()V

    :cond_2
    return-void
.end method

.method public close()V
    .locals 5

    iget-wide v0, p0, Lr3/jb;->h:J

    const-wide/16 v2, 0x0

    cmp-long v4, v0, v2

    if-eqz v4, :cond_0

    invoke-virtual {p0, v0, v1}, Lr3/jb;->g(J)V

    return-void

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Did you forget to call start()?"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public g(J)V
    .locals 4

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtimeNanos()J

    move-result-wide v0

    const-wide/16 v2, 0x3e8

    div-long/2addr v0, v2

    sub-long/2addr v0, p1

    invoke-virtual {p0, v0, v1}, Lr3/jb;->c(J)V

    return-void
.end method
