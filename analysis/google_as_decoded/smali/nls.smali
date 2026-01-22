.class public final Lnls;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public final a:I

.field public final b:Ljava/lang/Object;

.field public final c:Ljava/lang/Object;

.field public final d:Ljava/lang/Object;


# direct methods
.method public constructor <init>(ILpac;Ljava/util/concurrent/Executor;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lnls;->a:I

    iput-object p2, p0, Lnls;->d:Ljava/lang/Object;

    iput-object p3, p0, Lnls;->c:Ljava/lang/Object;

    new-instance p1, Lj$/util/concurrent/ConcurrentHashMap;

    const/16 p2, 0x8

    invoke-direct {p1, p2}, Lj$/util/concurrent/ConcurrentHashMap;-><init>(I)V

    iput-object p1, p0, Lnls;->b:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lkob;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iget v0, p1, Lkob;->a:I

    iput v0, p0, Lnls;->a:I

    iget-object v0, p1, Lkob;->b:Ljava/lang/Object;

    iput-object v0, p0, Lnls;->d:Ljava/lang/Object;

    iget-object v0, p1, Lkob;->c:Ljava/lang/Object;

    iput-object v0, p0, Lnls;->c:Ljava/lang/Object;

    iget-object p1, p1, Lkob;->d:Ljava/lang/Object;

    iput-object p1, p0, Lnls;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a([I)I
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget v1, p0, Lnls;->a:I

    .line 3
    .line 4
    if-ge v0, v1, :cond_1

    .line 5
    .line 6
    iget-object v1, p0, Lnls;->c:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v1, [[I

    .line 9
    .line 10
    aget-object v1, v1, v0

    .line 11
    .line 12
    invoke-static {v1, p1}, Landroid/util/StateSet;->stateSetMatches([I[I)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    return v0

    .line 19
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    const/4 p0, -0x1

    .line 23
    return p0
    .line 24
    .line 25
.end method
