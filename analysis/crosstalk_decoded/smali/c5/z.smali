.class Lc5/z;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lj5/b;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lj5/b<",
        "TT;>;"
    }
.end annotation


# static fields
.field private static final c:Lj5/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lj5/a<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private static final d:Lj5/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lj5/b<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private a:Lj5/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lj5/a<",
            "TT;>;"
        }
    .end annotation
.end field

.field private volatile b:Lj5/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lj5/b<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    invoke-static {}, Lc5/x;->b()Lj5/a;

    move-result-object v0

    sput-object v0, Lc5/z;->c:Lj5/a;

    invoke-static {}, Lc5/y;->a()Lj5/b;

    move-result-object v0

    sput-object v0, Lc5/z;->d:Lj5/b;

    return-void
.end method

.method private constructor <init>(Lj5/a;Lj5/b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lj5/a<",
            "TT;>;",
            "Lj5/b<",
            "TT;>;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc5/z;->a:Lj5/a;

    iput-object p2, p0, Lc5/z;->b:Lj5/b;

    return-void
.end method

.method static a()Lc5/z;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">()",
            "Lc5/z<",
            "TT;>;"
        }
    .end annotation

    new-instance v0, Lc5/z;

    sget-object v1, Lc5/z;->c:Lj5/a;

    sget-object v2, Lc5/z;->d:Lj5/b;

    invoke-direct {v0, v1, v2}, Lc5/z;-><init>(Lj5/a;Lj5/b;)V

    return-object v0
.end method

.method static synthetic b(Lj5/b;)V
    .locals 0

    return-void
.end method

.method static synthetic c()Ljava/lang/Object;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method


# virtual methods
.method d(Lj5/b;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lj5/b<",
            "TT;>;)V"
        }
    .end annotation

    iget-object v0, p0, Lc5/z;->b:Lj5/b;

    sget-object v1, Lc5/z;->d:Lj5/b;

    if-ne v0, v1, :cond_0

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lc5/z;->a:Lj5/a;

    const/4 v1, 0x0

    iput-object v1, p0, Lc5/z;->a:Lj5/a;

    iput-object p1, p0, Lc5/z;->b:Lj5/b;

    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-interface {v0, p1}, Lj5/a;->a(Lj5/b;)V

    return-void

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "provide() can be called only once."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public get()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    iget-object v0, p0, Lc5/z;->b:Lj5/b;

    invoke-interface {v0}, Lj5/b;->get()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method
