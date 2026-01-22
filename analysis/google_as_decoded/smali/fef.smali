.class public final Lfef;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lfdc;


# instance fields
.field public a:Z

.field private final b:Landroid/content/Context;

.field private final c:Lfaj;

.field private final d:Landroid/os/UserManager;

.field private final e:Lfjp;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lfaj;Lfjp;)V
    .locals 2

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "echoBroadcastReceiver"

    .line 7
    .line 8
    invoke-static {p2, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "systemRequest"

    .line 12
    .line 13
    invoke-static {p3, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lfef;->b:Landroid/content/Context;

    .line 20
    .line 21
    iput-object p2, p0, Lfef;->c:Lfaj;

    .line 22
    .line 23
    iput-object p3, p0, Lfef;->e:Lfjp;

    .line 24
    .line 25
    sget-object p3, Lfad;->b:Lfad;

    .line 26
    .line 27
    new-instance v0, Lfed;

    .line 28
    .line 29
    invoke-direct {v0, p0}, Lfed;-><init>(Lfef;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p2, p3, v0}, Lfaj;->a(Lfad;Loft;)V

    .line 33
    .line 34
    .line 35
    const-class p2, Landroid/os/UserManager;

    .line 36
    .line 37
    invoke-virtual {p1, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    check-cast p1, Landroid/os/UserManager;

    .line 42
    .line 43
    iput-object p1, p0, Lfef;->d:Landroid/os/UserManager;

    .line 44
    .line 45
    const/4 p2, 0x1

    .line 46
    const/4 p3, 0x0

    .line 47
    if-nez p1, :cond_0

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    invoke-virtual {p1}, Landroid/os/UserManager;->getUserProfiles()Ljava/util/List;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    if-nez p1, :cond_1

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_1
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    :cond_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-eqz v0, :cond_3

    .line 66
    .line 67
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    check-cast v0, Landroid/os/UserHandle;

    .line 72
    .line 73
    invoke-static {}, Landroid/os/Process;->myUserHandle()Landroid/os/UserHandle;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    invoke-static {v1, v0}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    if-nez v1, :cond_2

    .line 82
    .line 83
    iget-object v1, p0, Lfef;->d:Landroid/os/UserManager;

    .line 84
    .line 85
    invoke-virtual {v1, v0}, Landroid/os/UserManager;->isQuietModeEnabled(Landroid/os/UserHandle;)Z

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    if-eqz v0, :cond_2

    .line 90
    .line 91
    move p3, p2

    .line 92
    :cond_3
    :goto_0
    xor-int/lit8 p1, p3, 0x1

    .line 93
    .line 94
    iput-boolean p1, p0, Lfef;->a:Z

    .line 95
    .line 96
    return-void
    .line 97
.end method


# virtual methods
.method public final e(Lewx;)Lewx;
    .locals 2

    .line 1
    const-string v0, "predictionUpdate"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lfef;->e:Lfjp;

    .line 7
    .line 8
    iget-object v1, v0, Lfjp;->e:Landroid/os/UserHandle;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    iget-object v1, v0, Lfjp;->a:Landroid/os/UserManager;

    .line 13
    .line 14
    invoke-static {v1}, Lfha;->l(Landroid/os/UserManager;)Landroid/os/UserHandle;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    iput-object v1, v0, Lfjp;->e:Landroid/os/UserHandle;

    .line 19
    .line 20
    :cond_0
    iget-object v0, v0, Lfjp;->e:Landroid/os/UserHandle;

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    invoke-virtual {v0}, Landroid/os/UserHandle;->getIdentifier()I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    iget-boolean p0, p0, Lfef;->a:Z

    .line 29
    .line 30
    if-nez p0, :cond_1

    .line 31
    .line 32
    iget-object p0, p1, Lewx;->b:Ljava/util/List;

    .line 33
    .line 34
    new-instance v1, Lfee;

    .line 35
    .line 36
    invoke-direct {v1, v0}, Lfee;-><init>(I)V

    .line 37
    .line 38
    .line 39
    invoke-static {p0, v1}, Lobr;->aH(Ljava/util/List;Loft;)V

    .line 40
    .line 41
    .line 42
    :cond_1
    return-object p1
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
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method
