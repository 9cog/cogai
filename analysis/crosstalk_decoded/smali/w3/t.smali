.class final Lw3/t;
.super Lw3/a;
.source "SourceFile"


# instance fields
.field private final a:Lw3/l0;


# direct methods
.method constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lw3/a;-><init>()V

    new-instance v0, Lw3/l0;

    invoke-direct {v0}, Lw3/l0;-><init>()V

    iput-object v0, p0, Lw3/t;->a:Lw3/l0;

    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 1

    iget-object v0, p0, Lw3/t;->a:Lw3/l0;

    invoke-virtual {v0}, Lw3/l0;->l()Z

    move-result v0

    return v0
.end method

.method public final b(Lw3/i;)Lw3/a;
    .locals 2

    new-instance v0, Lw3/p;

    invoke-direct {v0, p0, p1}, Lw3/p;-><init>(Lw3/t;Lw3/i;)V

    iget-object p1, p0, Lw3/t;->a:Lw3/l0;

    sget-object v1, Lw3/n;->a:Ljava/util/concurrent/Executor;

    invoke-virtual {p1, v1, v0}, Lw3/l0;->f(Ljava/util/concurrent/Executor;Lw3/h;)Lw3/l;

    return-object p0
.end method

.method public final c()V
    .locals 2

    iget-object v0, p0, Lw3/t;->a:Lw3/l0;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lw3/l0;->s(Ljava/lang/Object;)Z

    return-void
.end method
