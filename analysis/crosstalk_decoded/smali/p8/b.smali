.class public final Lp8/b;
.super Li8/g1;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Executor;


# static fields
.field public static final h:Lp8/b;

.field private static final i:Li8/g0;


# direct methods
.method static constructor <clinit>()V
    .locals 9

    new-instance v0, Lp8/b;

    invoke-direct {v0}, Lp8/b;-><init>()V

    sput-object v0, Lp8/b;->h:Lp8/b;

    sget-object v0, Lp8/m;->g:Lp8/m;

    invoke-static {}, Ln8/i0;->a()I

    move-result v1

    const/16 v2, 0x40

    invoke-static {v2, v1}, Le8/d;->a(II)I

    move-result v4

    const-string v3, "kotlinx.coroutines.io.parallelism"

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/16 v7, 0xc

    const/4 v8, 0x0

    invoke-static/range {v3 .. v8}, Ln8/i0;->g(Ljava/lang/String;IIIILjava/lang/Object;)I

    move-result v1

    invoke-virtual {v0, v1}, Lp8/m;->R(I)Li8/g0;

    move-result-object v0

    sput-object v0, Lp8/b;->i:Li8/g0;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Li8/g1;-><init>()V

    return-void
.end method


# virtual methods
.method public P(Lq7/g;Ljava/lang/Runnable;)V
    .locals 1

    sget-object v0, Lp8/b;->i:Li8/g0;

    invoke-virtual {v0, p1, p2}, Li8/g0;->P(Lq7/g;Ljava/lang/Runnable;)V

    return-void
.end method

.method public close()V
    .locals 2

    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Cannot be invoked on Dispatchers.IO"

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public execute(Ljava/lang/Runnable;)V
    .locals 1

    sget-object v0, Lq7/h;->e:Lq7/h;

    invoke-virtual {p0, v0, p1}, Lp8/b;->P(Lq7/g;Ljava/lang/Runnable;)V

    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    const-string v0, "Dispatchers.IO"

    return-object v0
.end method
