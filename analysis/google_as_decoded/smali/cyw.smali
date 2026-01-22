.class public final synthetic Lcyw;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcyx;

.field public final synthetic b:Lcix;


# direct methods
.method public synthetic constructor <init>(Lcyx;Lcix;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcyw;->a:Lcyx;

    .line 5
    .line 6
    iput-object p2, p0, Lcyw;->b:Lcix;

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
    .locals 6

    .line 1
    iget-object v0, p0, Lcyw;->b:Lcix;

    .line 2
    .line 3
    iget-boolean v1, v0, Lcix;->a:Z

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    sget-object v1, Lcyy;->a:Llph;

    .line 8
    .line 9
    invoke-virtual {v1}, Llns;->f()Lloq;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    check-cast v1, Llpe;

    .line 14
    .line 15
    const-string v2, "onResourcesAvailabilityChanged"

    .line 16
    .line 17
    const/16 v3, 0xb0

    .line 18
    .line 19
    const-string v4, "com/google/android/apps/miphone/aiai/captions/settingsui/data/SettingsModelAvailableViewModel$3"

    .line 20
    .line 21
    const-string v5, "SettingsModelAvailableViewModel.java"

    .line 22
    .line 23
    invoke-interface {v1, v4, v2, v3, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    check-cast v1, Llpe;

    .line 28
    .line 29
    iget-object v2, v0, Lcix;->b:Lj$/util/Optional;

    .line 30
    .line 31
    const-string v3, "SettingsModelAvailableViewModel: Model is still not available (%s)"

    .line 32
    .line 33
    invoke-interface {v1, v3, v2}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    :cond_0
    iget-object p0, p0, Lcyw;->a:Lcyx;

    .line 37
    .line 38
    iget-boolean v0, v0, Lcix;->a:Z

    .line 39
    .line 40
    iget-object v1, p0, Lcyx;->b:Lcyy;

    .line 41
    .line 42
    iget-object v1, v1, Lcyy;->b:Labl;

    .line 43
    .line 44
    xor-int/lit8 v0, v0, 0x1

    .line 45
    .line 46
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {v1, v0}, Labl;->i(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    iget-object p0, p0, Lcyx;->b:Lcyy;

    .line 54
    .line 55
    const/4 v0, 0x0

    .line 56
    iput-object v0, p0, Lcyy;->e:Ljava/util/concurrent/ScheduledFuture;

    .line 57
    .line 58
    return-void
    .line 59
.end method
