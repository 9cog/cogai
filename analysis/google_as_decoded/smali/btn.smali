.class public final synthetic Lbtn;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lbtr;

.field public final synthetic b:Lmap;


# direct methods
.method public synthetic constructor <init>(Lbtr;Lmap;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lbtn;->a:Lbtr;

    .line 5
    .line 6
    iput-object p2, p0, Lbtn;->b:Lmap;

    .line 7
    .line 8
    return-void
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object v0, p0, Lbtn;->b:Lmap;

    .line 2
    .line 3
    invoke-interface {v0}, Lmap;->isCancelled()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object p0, p0, Lbtn;->a:Lbtr;

    .line 11
    .line 12
    sget-object v0, Lbtr;->a:Llph;

    .line 13
    .line 14
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Llpe;

    .line 19
    .line 20
    const-string v1, "startInactivityTimer"

    .line 21
    .line 22
    const/16 v2, 0xe8

    .line 23
    .line 24
    const-string v3, "com/google/android/apps/miphone/aiai/attention/service/AttentionServiceConnection"

    .line 25
    .line 26
    const-string v4, "AttentionServiceConnection.java"

    .line 27
    .line 28
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    check-cast v0, Llpe;

    .line 33
    .line 34
    iget-object v1, p0, Lbtr;->b:Ljava/lang/String;

    .line 35
    .line 36
    const-string v2, "No activity in %ds. Unbind the service %s."

    .line 37
    .line 38
    const/16 v3, 0x3c

    .line 39
    .line 40
    invoke-interface {v0, v2, v3, v1}, Llpe;->z(Ljava/lang/String;ILjava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0}, Lbtr;->e()V

    .line 44
    .line 45
    .line 46
    return-void
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method
