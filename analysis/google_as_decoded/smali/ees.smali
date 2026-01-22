.class public final Lees;
.super Lhdv;
.source "PG"


# static fields
.field public static final a:Lees;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lees;

    .line 2
    .line 3
    invoke-direct {v0}, Lees;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lees;->a:Lees;

    .line 7
    .line 8
    :try_start_0
    sget-object v0, Lhej;->d:Lhej;

    .line 9
    .line 10
    iget-object v0, v0, Lhej;->e:Ljava/lang/String;

    .line 11
    .line 12
    new-instance v1, Lnhh;

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-direct {v1, v2, v2}, Lnhh;-><init>([B[B)V

    .line 16
    .line 17
    .line 18
    const/4 v2, 0x1

    .line 19
    invoke-virtual {v1, v2}, Lnhh;->i(I)V

    .line 20
    .line 21
    .line 22
    const-string v2, "aiai-bnd-exs-cnfg-%d"

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Lnhh;->h(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-static {v1}, Lnhh;->j(Lnhh;)Ljava/util/concurrent/ThreadFactory;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-static {v1}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor(Ljava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ExecutorService;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    new-instance v2, Leeq;

    .line 36
    .line 37
    invoke-direct {v2}, Leeq;-><init>()V

    .line 38
    .line 39
    .line 40
    invoke-static {v0, v1, v2}, Landroid/provider/DeviceConfig;->addOnPropertiesChangedListener(Ljava/lang/String;Ljava/util/concurrent/Executor;Landroid/provider/DeviceConfig$OnPropertiesChangedListener;)V
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 41
    .line 42
    .line 43
    :catch_0
    sget-object v0, Lees;->a:Lees;

    .line 44
    .line 45
    invoke-virtual {v0}, Lhdv;->f()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    return-void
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

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lhdv;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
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

.method private static final c(Lofi;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    :try_start_0
    invoke-interface {p0}, Lofi;->a()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    :catch_0
    return-object p1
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

.method private static final e(Lhee;)I
    .locals 2

    .line 1
    new-instance v0, Leer;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Leer;-><init>(Lhfc;I)V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, Lhee;->b:Ljava/lang/Integer;

    .line 8
    .line 9
    invoke-static {v0, p0}, Lees;->c(Lofi;Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, Ljava/lang/Number;

    .line 14
    .line 15
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    return p0
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method


# virtual methods
.method public final bridge synthetic a()Ljava/lang/Object;
    .locals 4

    .line 1
    new-instance p0, Leep;

    .line 2
    .line 3
    sget-object v0, Leet;->a:Lheb;

    .line 4
    .line 5
    sget-object v0, Leet;->a:Lheb;

    .line 6
    .line 7
    const-string v1, "<get-ENABLE>(...)"

    .line 8
    .line 9
    invoke-static {v0, v1}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    new-instance v1, Leer;

    .line 13
    .line 14
    const/4 v2, 0x1

    .line 15
    invoke-direct {v1, v0, v2}, Leer;-><init>(Lhfc;I)V

    .line 16
    .line 17
    .line 18
    iget-object v0, v0, Lheb;->b:Ljava/lang/Boolean;

    .line 19
    .line 20
    invoke-static {v1, v0}, Lees;->c(Lofi;Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Ljava/lang/Boolean;

    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    sget-object v1, Leet;->b:Lhee;

    .line 31
    .line 32
    const-string v2, "<get-QUEUE_LIMIT>(...)"

    .line 33
    .line 34
    invoke-static {v1, v2}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-static {v1}, Lees;->e(Lhee;)I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    sget-object v2, Leet;->c:Lhee;

    .line 42
    .line 43
    const-string v3, "<get-EXCEPTION_ENTRIES_LIMIT>(...)"

    .line 44
    .line 45
    invoke-static {v2, v3}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    invoke-static {v2}, Lees;->e(Lhee;)I

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    invoke-direct {p0, v0, v1, v2}, Leep;-><init>(ZII)V

    .line 53
    .line 54
    .line 55
    return-object p0
    .line 56
    .line 57
    .line 58
    .line 59
.end method
