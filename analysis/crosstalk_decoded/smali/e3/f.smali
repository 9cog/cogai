.class public final Le3/f;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Le3/f$a;
    }
.end annotation


# instance fields
.field private final a:Ljava/util/List;

.field private final b:Le3/a;

.field private final c:Ljava/util/concurrent/Executor;


# direct methods
.method synthetic constructor <init>(Ljava/util/List;Le3/a;Ljava/util/concurrent/Executor;ZLe3/k;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string p4, "APIs must not be null."

    invoke-static {p1, p4}, Lb3/r;->l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result p4

    xor-int/lit8 p4, p4, 0x1

    const-string p5, "APIs must not be empty."

    invoke-static {p4, p5}, Lb3/r;->b(ZLjava/lang/Object;)V

    if-eqz p3, :cond_0

    const-string p4, "Listener must not be null when listener executor is set."

    invoke-static {p2, p4}, Lb3/r;->l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    iput-object p1, p0, Le3/f;->a:Ljava/util/List;

    iput-object p2, p0, Le3/f;->b:Le3/a;

    iput-object p3, p0, Le3/f;->c:Ljava/util/concurrent/Executor;

    return-void
.end method

.method public static d()Le3/f$a;
    .locals 1

    new-instance v0, Le3/f$a;

    invoke-direct {v0}, Le3/f$a;-><init>()V

    return-object v0
.end method


# virtual methods
.method public a()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lz2/g;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Le3/f;->a:Ljava/util/List;

    return-object v0
.end method

.method public b()Le3/a;
    .locals 1

    iget-object v0, p0, Le3/f;->b:Le3/a;

    return-object v0
.end method

.method public c()Ljava/util/concurrent/Executor;
    .locals 1

    iget-object v0, p0, Le3/f;->c:Ljava/util/concurrent/Executor;

    return-object v0
.end method
