.class public final synthetic Lhdp;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Lhdq;


# direct methods
.method public synthetic constructor <init>(Lhdq;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lhdp;->a:Lhdq;

    .line 5
    .line 6
    return-void
    .line 7
    .line 8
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
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 5

    .line 1
    sget-object v0, Lhdq;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llpf;->m()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "clearData"

    .line 8
    .line 9
    const/16 v2, 0x2e

    .line 10
    .line 11
    const-string v3, "com/google/android/apps/miphone/aiai/visualcortex/settings/VisualCortexClearDataDelegate"

    .line 12
    .line 13
    const-string v4, "VisualCortexClearDataDelegate.java"

    .line 14
    .line 15
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Llpe;

    .line 20
    .line 21
    const-string v1, "Clearing the visual cortex pipeline."

    .line 22
    .line 23
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iget-object p0, p0, Lhdp;->a:Lhdq;

    .line 27
    .line 28
    iget-object p0, p0, Lhdq;->b:Lndp;

    .line 29
    .line 30
    iget-object p0, p0, Lndp;->a:Ljava/lang/Object;

    .line 31
    .line 32
    if-eqz p0, :cond_0

    .line 33
    .line 34
    invoke-interface {p0}, Lhcl;->a()V

    .line 35
    .line 36
    .line 37
    :cond_0
    const/4 p0, 0x1

    .line 38
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    return-object p0
    .line 43
    .line 44
    .line 45
    .line 46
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
