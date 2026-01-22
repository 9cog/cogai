.class public final Ln6/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lf7/d$d;


# instance fields
.field private e:Lf7/d$b;

.field private final f:Lf7/d;


# direct methods
.method public constructor <init>(Lf7/c;)V
    .locals 2

    const-string v0, "binaryMessenger"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lf7/d;

    const-string v1, "dev.steenbakker.mobile_scanner/scanner/event"

    invoke-direct {v0, p1, v1}, Lf7/d;-><init>(Lf7/c;Ljava/lang/String;)V

    iput-object v0, p0, Ln6/d;->f:Lf7/d;

    invoke-virtual {v0, p0}, Lf7/d;->d(Lf7/d$d;)V

    return-void
.end method

.method public static synthetic c(Ln6/d;Ljava/util/Map;)V
    .locals 0

    invoke-static {p0, p1}, Ln6/d;->e(Ln6/d;Ljava/util/Map;)V

    return-void
.end method

.method private static final e(Ln6/d;Ljava/util/Map;)V
    .locals 1

    const-string v0, "this$0"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "$event"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p0, p0, Ln6/d;->e:Lf7/d$b;

    if-eqz p0, :cond_0

    invoke-interface {p0, p1}, Lf7/d$b;->success(Ljava/lang/Object;)V

    :cond_0
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;)V
    .locals 0

    const/4 p1, 0x0

    iput-object p1, p0, Ln6/d;->e:Lf7/d$b;

    return-void
.end method

.method public b(Ljava/lang/Object;Lf7/d$b;)V
    .locals 0

    iput-object p2, p0, Ln6/d;->e:Lf7/d$b;

    return-void
.end method

.method public final d(Ljava/util/Map;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    const-string v0, "event"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance v1, Ln6/c;

    invoke-direct {v1, p0, p1}, Ln6/c;-><init>(Ln6/d;Ljava/util/Map;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method
