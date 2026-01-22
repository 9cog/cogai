.class public final Lcjb;
.super Lciw;
.source "PG"


# instance fields
.field private final a:Landroid/content/Context;

.field private final b:Lcji;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcji;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lciw;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcjb;->a:Landroid/content/Context;

    .line 5
    .line 6
    iput-object p2, p0, Lcjb;->b:Lcji;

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
.method public final a()Lcix;
    .locals 2

    .line 1
    iget-object v0, p0, Lcjb;->a:Landroid/content/Context;

    .line 2
    .line 3
    const-class v1, Landroid/os/UserManager;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Landroid/os/UserManager;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/os/UserManager;->isManagedProfile()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iget-object p0, p0, Lcjb;->b:Lcji;

    .line 18
    .line 19
    invoke-interface {p0}, Lcji;->ak()V

    .line 20
    .line 21
    .line 22
    const-string p0, "Running under managed profile"

    .line 23
    .line 24
    invoke-static {p0}, Lcix;->a(Ljava/lang/String;)Lcix;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0

    .line 29
    :cond_0
    invoke-static {}, Lcix;->b()Lcix;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0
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
