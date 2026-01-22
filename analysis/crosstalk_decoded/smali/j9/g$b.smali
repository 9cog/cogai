.class Lj9/g$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lj9/g;->g()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic e:Lj9/g;

.field final synthetic f:Lj9/g;


# direct methods
.method constructor <init>(Lj9/g;Lj9/g;)V
    .locals 0

    iput-object p1, p0, Lj9/g$b;->f:Lj9/g;

    iput-object p2, p0, Lj9/g$b;->e:Lj9/g;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 7

    const/4 v0, 0x0

    :try_start_0
    iget-object v1, p0, Lj9/g$b;->e:Lj9/g;

    invoke-virtual {v1}, Lj9/g;->a()Ljava/lang/Object;

    move-result-object v1

    iget-object v2, p0, Lj9/g$b;->e:Lj9/g;

    invoke-virtual {v2, v1}, Lj9/g;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    iget-object v2, p0, Lj9/g$b;->f:Lj9/g;

    invoke-virtual {v2, v1, v0}, Lj9/g;->h(Ljava/lang/Object;Lb9/a;)V
    :try_end_0
    .catch Lb9/a; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v1

    :try_start_1
    iget-object v2, p0, Lj9/g$b;->f:Lj9/g;

    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object v3

    const-string v4, "NotificationThread"

    const-string v5, "NOTIFICATION_THREAD_EXCEPTION"

    const-string v6, "unexpectedError"

    invoke-virtual {v3, v4, v5, v6, v1}, Lb9/b;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)Lb9/a;

    move-result-object v1

    invoke-virtual {v2, v0, v1}, Lj9/g;->h(Ljava/lang/Object;Lb9/a;)V
    :try_end_1
    .catch Lb9/a; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_0

    :catch_1
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    goto :goto_0

    :catch_2
    move-exception v1

    :try_start_2
    iget-object v2, p0, Lj9/g$b;->f:Lj9/g;

    invoke-virtual {v2, v0, v1}, Lj9/g;->h(Ljava/lang/Object;Lb9/a;)V
    :try_end_2
    .catch Lb9/a; {:try_start_2 .. :try_end_2} :catch_1

    :goto_0
    return-void
.end method
