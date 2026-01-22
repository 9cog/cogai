.class Ls8/c$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ls8/c;->o(Ljava/lang/Long;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic e:Landroid/os/Handler;

.field final synthetic f:Ljava/lang/Long;

.field final synthetic g:Ls8/c;


# direct methods
.method constructor <init>(Ls8/c;Landroid/os/Handler;Ljava/lang/Long;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    iput-object p1, p0, Ls8/c$a;->g:Ls8/c;

    iput-object p2, p0, Ls8/c$a;->e:Landroid/os/Handler;

    iput-object p3, p0, Ls8/c$a;->f:Ljava/lang/Long;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 5

    const-string v0, "DartBackgroundExec"

    const-string v1, "Initializing Flutter global instance."

    invoke-static {v0, v1}, Le9/a;->d(Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {}, Lr6/a;->e()Lr6/a;

    move-result-object v0

    invoke-virtual {v0}, Lr6/a;->c()Lv6/f;

    move-result-object v0

    sget-object v1, Ls8/c;->n:Landroid/content/Context;

    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v0, v1}, Lv6/f;->r(Landroid/content/Context;)V

    invoke-static {}, Lr6/a;->e()Lr6/a;

    move-result-object v0

    invoke-virtual {v0}, Lr6/a;->c()Lv6/f;

    move-result-object v0

    sget-object v1, Ls8/c;->n:Landroid/content/Context;

    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    iget-object v2, p0, Ls8/c$a;->e:Landroid/os/Handler;

    new-instance v3, Ls8/c$a$a;

    invoke-direct {v3, p0}, Ls8/c$a$a;-><init>(Ls8/c$a;)V

    const/4 v4, 0x0

    invoke-virtual {v0, v1, v4, v2, v3}, Lv6/f;->i(Landroid/content/Context;[Ljava/lang/String;Landroid/os/Handler;Ljava/lang/Runnable;)V

    return-void
.end method
