.class public final Lbxq;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljad;


# static fields
.field public static final a:Llph;


# instance fields
.field private final b:Ljava/util/Set;

.field private final c:Ldpt;

.field private d:Lofi;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflb;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lbxq;->a:Llph;

    .line 4
    .line 5
    return-void
    .line 6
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
.end method

.method public constructor <init>(Liys;Ljay;)V
    .locals 2

    .line 1
    const-string v0, "chronicle"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "conversationFragmentPolicy"

    .line 7
    .line 8
    invoke-static {p2, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    const-class v0, Ldpt;

    .line 15
    .line 16
    invoke-static {v0}, Lobr;->y(Ljava/lang/Object;)Ljava/util/Set;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iput-object v0, p0, Lbxq;->b:Ljava/util/Set;

    .line 21
    .line 22
    new-instance v0, Liyx;

    .line 23
    .line 24
    const-class v1, Ldpt;

    .line 25
    .line 26
    invoke-direct {v0, v1, p0, p2}, Liyx;-><init>(Ljava/lang/Class;Ljad;Ljay;)V

    .line 27
    .line 28
    .line 29
    sget-object p2, Lbxq;->a:Llph;

    .line 30
    .line 31
    const-string v1, "logger"

    .line 32
    .line 33
    invoke-static {p2, v1}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string v1, "AutofillConversationListener"

    .line 37
    .line 38
    invoke-static {p2, v1}, Ldoz;->i(Llph;Ljava/lang/String;)Loft;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    invoke-interface {p1, v0, p2}, Liys;->b(Liyx;Loft;)Liyt;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    check-cast p1, Ldpt;

    .line 47
    .line 48
    iput-object p1, p0, Lbxq;->c:Ldpt;

    .line 49
    .line 50
    return-void
.end method


# virtual methods
.method public final declared-synchronized a(Lokh;Lbxv;)V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    const-string v0, "scope"

    .line 3
    .line 4
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p2}, Lbxv;->a()V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lbxq;->d:Lofi;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-interface {v0}, Lofi;->a()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    :cond_0
    iget-object v0, p0, Lbxq;->c:Ldpt;

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    new-instance v1, Lbxp;

    .line 22
    .line 23
    invoke-direct {v1, p1, p0, p2}, Lbxp;-><init>(Lokh;Lbxq;Lbxv;)V

    .line 24
    .line 25
    .line 26
    invoke-interface {v0, v1}, Ldpt;->a(Loft;)Lofi;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    const/4 p1, 0x0

    .line 32
    :goto_0
    iput-object p1, p0, Lbxq;->d:Lofi;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    .line 34
    monitor-exit p0

    .line 35
    return-void

    .line 36
    :catchall_0
    move-exception p1

    .line 37
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 38
    throw p1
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

.method public final synthetic c()Ljava/util/Set;
    .locals 0

    .line 1
    invoke-static {p0}, Lhjl;->x(Ljad;)Ljava/util/Set;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
    .line 6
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
.end method

.method public final d()Ljava/util/Set;
    .locals 0

    .line 1
    iget-object p0, p0, Lbxq;->b:Ljava/util/Set;

    .line 2
    .line 3
    return-object p0
    .line 4
    .line 5
    .line 6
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
.end method
