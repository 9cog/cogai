.class final Lp3/v0;
.super Lx5/e;
.source "SourceFile"


# direct methods
.method synthetic constructor <init>(Lp3/u0;)V
    .locals 0

    invoke-direct {p0}, Lx5/e;-><init>()V

    return-void
.end method


# virtual methods
.method protected final bridge synthetic a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    check-cast p1, Lp3/k0;

    new-instance v0, Lp3/o0;

    invoke-static {}, Lx5/i;->c()Lx5/i;

    move-result-object v1

    new-instance v2, Lp3/l0;

    invoke-static {}, Lx5/i;->c()Lx5/i;

    move-result-object v3

    invoke-virtual {v3}, Lx5/i;->b()Landroid/content/Context;

    move-result-object v3

    invoke-direct {v2, v3, p1}, Lp3/l0;-><init>(Landroid/content/Context;Lp3/k0;)V

    invoke-virtual {p1}, Lp3/k0;->b()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1}, Lx5/i;->b()Landroid/content/Context;

    move-result-object v3

    const-class v4, Lx5/n;

    invoke-virtual {v1, v4}, Lx5/i;->a(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lx5/n;

    invoke-direct {v0, v3, v1, v2, p1}, Lp3/o0;-><init>(Landroid/content/Context;Lx5/n;Lp3/i0;Ljava/lang/String;)V

    return-object v0
.end method
