.class final Lw3/v;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lw3/g0;


# instance fields
.field private final a:Ljava/util/concurrent/Executor;

.field private final b:Lw3/c;

.field private final c:Lw3/l0;


# direct methods
.method public constructor <init>(Ljava/util/concurrent/Executor;Lw3/c;Lw3/l0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lw3/v;->a:Ljava/util/concurrent/Executor;

    iput-object p2, p0, Lw3/v;->b:Lw3/c;

    iput-object p3, p0, Lw3/v;->c:Lw3/l0;

    return-void
.end method

.method static bridge synthetic a(Lw3/v;)Lw3/c;
    .locals 0

    iget-object p0, p0, Lw3/v;->b:Lw3/c;

    return-object p0
.end method

.method static bridge synthetic b(Lw3/v;)Lw3/l0;
    .locals 0

    iget-object p0, p0, Lw3/v;->c:Lw3/l0;

    return-object p0
.end method


# virtual methods
.method public final c(Lw3/l;)V
    .locals 1

    new-instance v0, Lw3/u;

    invoke-direct {v0, p0, p1}, Lw3/u;-><init>(Lw3/v;Lw3/l;)V

    iget-object p1, p0, Lw3/v;->a:Ljava/util/concurrent/Executor;

    invoke-interface {p1, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method
