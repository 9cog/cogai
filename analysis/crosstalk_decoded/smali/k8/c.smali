.class public final Lk8/c;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final a:Lk8/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lk8/i<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public static final b:I

.field private static final c:I

.field public static final d:Ln8/h0;

.field private static final e:Ln8/h0;

.field private static final f:Ln8/h0;

.field private static final g:Ln8/h0;

.field private static final h:Ln8/h0;

.field private static final i:Ln8/h0;

.field private static final j:Ln8/h0;

.field private static final k:Ln8/h0;

.field private static final l:Ln8/h0;

.field private static final m:Ln8/h0;

.field private static final n:Ln8/h0;

.field private static final o:Ln8/h0;

.field private static final p:Ln8/h0;

.field private static final q:Ln8/h0;

.field private static final r:Ln8/h0;

.field private static final s:Ln8/h0;


# direct methods
.method static constructor <clinit>()V
    .locals 13

    new-instance v6, Lk8/i;

    const-wide/16 v1, -0x1

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v0, v6

    invoke-direct/range {v0 .. v5}, Lk8/i;-><init>(JLk8/i;Lk8/b;I)V

    sput-object v6, Lk8/c;->a:Lk8/i;

    const-string v7, "kotlinx.coroutines.bufferedChannel.segmentSize"

    const/16 v8, 0x20

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/16 v11, 0xc

    const/4 v12, 0x0

    invoke-static/range {v7 .. v12}, Ln8/i0;->g(Ljava/lang/String;IIIILjava/lang/Object;)I

    move-result v0

    sput v0, Lk8/c;->b:I

    const-string v1, "kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations"

    const/16 v2, 0x2710

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v5, 0xc

    const/4 v6, 0x0

    invoke-static/range {v1 .. v6}, Ln8/i0;->g(Ljava/lang/String;IIIILjava/lang/Object;)I

    move-result v0

    sput v0, Lk8/c;->c:I

    new-instance v0, Ln8/h0;

    const-string v1, "BUFFERED"

    invoke-direct {v0, v1}, Ln8/h0;-><init>(Ljava/lang/String;)V

    sput-object v0, Lk8/c;->d:Ln8/h0;

    new-instance v0, Ln8/h0;

    const-string v1, "SHOULD_BUFFER"

    invoke-direct {v0, v1}, Ln8/h0;-><init>(Ljava/lang/String;)V

    sput-object v0, Lk8/c;->e:Ln8/h0;

    new-instance v0, Ln8/h0;

    const-string v1, "S_RESUMING_BY_RCV"

    invoke-direct {v0, v1}, Ln8/h0;-><init>(Ljava/lang/String;)V

    sput-object v0, Lk8/c;->f:Ln8/h0;

    new-instance v0, Ln8/h0;

    const-string v1, "RESUMING_BY_EB"

    invoke-direct {v0, v1}, Ln8/h0;-><init>(Ljava/lang/String;)V

    sput-object v0, Lk8/c;->g:Ln8/h0;

    new-instance v0, Ln8/h0;

    const-string v1, "POISONED"

    invoke-direct {v0, v1}, Ln8/h0;-><init>(Ljava/lang/String;)V

    sput-object v0, Lk8/c;->h:Ln8/h0;

    new-instance v0, Ln8/h0;

    const-string v1, "DONE_RCV"

    invoke-direct {v0, v1}, Ln8/h0;-><init>(Ljava/lang/String;)V

    sput-object v0, Lk8/c;->i:Ln8/h0;

    new-instance v0, Ln8/h0;

    const-string v1, "INTERRUPTED_SEND"

    invoke-direct {v0, v1}, Ln8/h0;-><init>(Ljava/lang/String;)V

    sput-object v0, Lk8/c;->j:Ln8/h0;

    new-instance v0, Ln8/h0;

    const-string v1, "INTERRUPTED_RCV"

    invoke-direct {v0, v1}, Ln8/h0;-><init>(Ljava/lang/String;)V

    sput-object v0, Lk8/c;->k:Ln8/h0;

    new-instance v0, Ln8/h0;

    const-string v1, "CHANNEL_CLOSED"

    invoke-direct {v0, v1}, Ln8/h0;-><init>(Ljava/lang/String;)V

    sput-object v0, Lk8/c;->l:Ln8/h0;

    new-instance v0, Ln8/h0;

    const-string v1, "SUSPEND"

    invoke-direct {v0, v1}, Ln8/h0;-><init>(Ljava/lang/String;)V

    sput-object v0, Lk8/c;->m:Ln8/h0;

    new-instance v0, Ln8/h0;

    const-string v1, "SUSPEND_NO_WAITER"

    invoke-direct {v0, v1}, Ln8/h0;-><init>(Ljava/lang/String;)V

    sput-object v0, Lk8/c;->n:Ln8/h0;

    new-instance v0, Ln8/h0;

    const-string v1, "FAILED"

    invoke-direct {v0, v1}, Ln8/h0;-><init>(Ljava/lang/String;)V

    sput-object v0, Lk8/c;->o:Ln8/h0;

    new-instance v0, Ln8/h0;

    const-string v1, "NO_RECEIVE_RESULT"

    invoke-direct {v0, v1}, Ln8/h0;-><init>(Ljava/lang/String;)V

    sput-object v0, Lk8/c;->p:Ln8/h0;

    new-instance v0, Ln8/h0;

    const-string v1, "CLOSE_HANDLER_CLOSED"

    invoke-direct {v0, v1}, Ln8/h0;-><init>(Ljava/lang/String;)V

    sput-object v0, Lk8/c;->q:Ln8/h0;

    new-instance v0, Ln8/h0;

    const-string v1, "CLOSE_HANDLER_INVOKED"

    invoke-direct {v0, v1}, Ln8/h0;-><init>(Ljava/lang/String;)V

    sput-object v0, Lk8/c;->r:Ln8/h0;

    new-instance v0, Ln8/h0;

    const-string v1, "NO_CLOSE_CAUSE"

    invoke-direct {v0, v1}, Ln8/h0;-><init>(Ljava/lang/String;)V

    sput-object v0, Lk8/c;->s:Ln8/h0;

    return-void
.end method

.method private static final A(I)J
    .locals 2

    if-eqz p0, :cond_1

    const v0, 0x7fffffff

    if-eq p0, v0, :cond_0

    int-to-long v0, p0

    goto :goto_0

    :cond_0
    const-wide v0, 0x7fffffffffffffffL

    goto :goto_0

    :cond_1
    const-wide/16 v0, 0x0

    :goto_0
    return-wide v0
.end method

.method private static final B(Li8/l;Ljava/lang/Object;Ly7/l;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Li8/l<",
            "-TT;>;TT;",
            "Ly7/l<",
            "-",
            "Ljava/lang/Throwable;",
            "Lo7/r;",
            ">;)Z"
        }
    .end annotation

    const/4 v0, 0x0

    invoke-interface {p0, p1, v0, p2}, Li8/l;->d(Ljava/lang/Object;Ljava/lang/Object;Ly7/l;)Ljava/lang/Object;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-interface {p0, p1}, Li8/l;->k(Ljava/lang/Object;)V

    const/4 p0, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    return p0
.end method

.method static synthetic C(Li8/l;Ljava/lang/Object;Ly7/l;ILjava/lang/Object;)Z
    .locals 0

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    const/4 p2, 0x0

    :cond_0
    invoke-static {p0, p1, p2}, Lk8/c;->B(Li8/l;Ljava/lang/Object;Ly7/l;)Z

    move-result p0

    return p0
.end method

.method public static final synthetic a(JZ)J
    .locals 0

    invoke-static {p0, p1, p2}, Lk8/c;->v(JZ)J

    move-result-wide p0

    return-wide p0
.end method

.method public static final synthetic b(JI)J
    .locals 0

    invoke-static {p0, p1, p2}, Lk8/c;->w(JI)J

    move-result-wide p0

    return-wide p0
.end method

.method public static final synthetic c(JLk8/i;)Lk8/i;
    .locals 0

    invoke-static {p0, p1, p2}, Lk8/c;->x(JLk8/i;)Lk8/i;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic d()Ln8/h0;
    .locals 1

    sget-object v0, Lk8/c;->q:Ln8/h0;

    return-object v0
.end method

.method public static final synthetic e()Ln8/h0;
    .locals 1

    sget-object v0, Lk8/c;->r:Ln8/h0;

    return-object v0
.end method

.method public static final synthetic f()Ln8/h0;
    .locals 1

    sget-object v0, Lk8/c;->i:Ln8/h0;

    return-object v0
.end method

.method public static final synthetic g()I
    .locals 1

    sget v0, Lk8/c;->c:I

    return v0
.end method

.method public static final synthetic h()Ln8/h0;
    .locals 1

    sget-object v0, Lk8/c;->o:Ln8/h0;

    return-object v0
.end method

.method public static final synthetic i()Ln8/h0;
    .locals 1

    sget-object v0, Lk8/c;->k:Ln8/h0;

    return-object v0
.end method

.method public static final synthetic j()Ln8/h0;
    .locals 1

    sget-object v0, Lk8/c;->j:Ln8/h0;

    return-object v0
.end method

.method public static final synthetic k()Ln8/h0;
    .locals 1

    sget-object v0, Lk8/c;->e:Ln8/h0;

    return-object v0
.end method

.method public static final synthetic l()Ln8/h0;
    .locals 1

    sget-object v0, Lk8/c;->s:Ln8/h0;

    return-object v0
.end method

.method public static final synthetic m()Ln8/h0;
    .locals 1

    sget-object v0, Lk8/c;->p:Ln8/h0;

    return-object v0
.end method

.method public static final synthetic n()Lk8/i;
    .locals 1

    sget-object v0, Lk8/c;->a:Lk8/i;

    return-object v0
.end method

.method public static final synthetic o()Ln8/h0;
    .locals 1

    sget-object v0, Lk8/c;->h:Ln8/h0;

    return-object v0
.end method

.method public static final synthetic p()Ln8/h0;
    .locals 1

    sget-object v0, Lk8/c;->g:Ln8/h0;

    return-object v0
.end method

.method public static final synthetic q()Ln8/h0;
    .locals 1

    sget-object v0, Lk8/c;->f:Ln8/h0;

    return-object v0
.end method

.method public static final synthetic r()Ln8/h0;
    .locals 1

    sget-object v0, Lk8/c;->m:Ln8/h0;

    return-object v0
.end method

.method public static final synthetic s()Ln8/h0;
    .locals 1

    sget-object v0, Lk8/c;->n:Ln8/h0;

    return-object v0
.end method

.method public static final synthetic t(I)J
    .locals 2

    invoke-static {p0}, Lk8/c;->A(I)J

    move-result-wide v0

    return-wide v0
.end method

.method public static final synthetic u(Li8/l;Ljava/lang/Object;Ly7/l;)Z
    .locals 0

    invoke-static {p0, p1, p2}, Lk8/c;->B(Li8/l;Ljava/lang/Object;Ly7/l;)Z

    move-result p0

    return p0
.end method

.method private static final v(JZ)J
    .locals 2

    if-eqz p2, :cond_0

    const-wide/high16 v0, 0x4000000000000000L    # 2.0

    goto :goto_0

    :cond_0
    const-wide/16 v0, 0x0

    :goto_0
    add-long/2addr v0, p0

    return-wide v0
.end method

.method private static final w(JI)J
    .locals 2

    int-to-long v0, p2

    const/16 p2, 0x3c

    shl-long/2addr v0, p2

    add-long/2addr v0, p0

    return-wide v0
.end method

.method private static final x(JLk8/i;)Lk8/i;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/lang/Object;",
            ">(J",
            "Lk8/i<",
            "TE;>;)",
            "Lk8/i<",
            "TE;>;"
        }
    .end annotation

    new-instance v6, Lk8/i;

    invoke-virtual {p2}, Lk8/i;->u()Lk8/b;

    move-result-object v4

    const/4 v5, 0x0

    move-object v0, v6

    move-wide v1, p0

    move-object v3, p2

    invoke-direct/range {v0 .. v5}, Lk8/i;-><init>(JLk8/i;Lk8/b;I)V

    return-object v6
.end method

.method public static final y()Lf8/e;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/lang/Object;",
            ">()",
            "Lf8/e<",
            "Lk8/i<",
            "TE;>;>;"
        }
    .end annotation

    sget-object v0, Lk8/c$a;->e:Lk8/c$a;

    return-object v0
.end method

.method public static final z()Ln8/h0;
    .locals 1

    sget-object v0, Lk8/c;->l:Ln8/h0;

    return-object v0
.end method
