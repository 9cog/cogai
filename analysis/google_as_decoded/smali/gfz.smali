.class final Lgfz;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Loc;


# instance fields
.field final synthetic a:Lgga;


# direct methods
.method public constructor <init>(Lgga;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lgfz;->a:Lgga;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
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
.method public final a()V
    .locals 2

    .line 1
    iget-object p0, p0, Lgfz;->a:Lgga;

    .line 2
    .line 3
    iget-boolean v0, p0, Lgga;->r:Z

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    iput-boolean v0, p0, Lgga;->r:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lgga;->bh()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast p0, Lcom/google/android/apps/miphone/aiai/settings/ui/user/ClearDataActivity;

    .line 15
    .line 16
    check-cast v0, Lbjx;

    .line 17
    .line 18
    iget-object v1, v0, Lbjx;->d:Lbkc;

    .line 19
    .line 20
    iget-object v1, v1, Lbkc;->F:Lneh;

    .line 21
    .line 22
    invoke-interface {v1}, Lneh;->a()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v1, Lhnd;

    .line 27
    .line 28
    iput-object v1, p0, Lcom/google/android/apps/miphone/aiai/settings/ui/user/ClearDataActivity;->q:Lhnd;

    .line 29
    .line 30
    iget-object v1, v0, Lbjx;->d:Lbkc;

    .line 31
    .line 32
    iget-object v1, v1, Lbkc;->q:Lneh;

    .line 33
    .line 34
    invoke-interface {v1}, Lneh;->a()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    check-cast v1, Lebm;

    .line 39
    .line 40
    invoke-virtual {v0}, Lbjx;->d()Ljava/util/Set;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iput-object v0, p0, Lcom/google/android/apps/miphone/aiai/settings/ui/user/ClearDataActivity;->p:Ljava/util/Set;

    .line 45
    .line 46
    :cond_0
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
