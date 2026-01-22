.class public final synthetic Ldht;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Ldhu;

.field public final synthetic b:Lchv;

.field public final synthetic c:Lixb;


# direct methods
.method public synthetic constructor <init>(Ldhu;Lchv;Lixb;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ldht;->a:Ldhu;

    .line 5
    .line 6
    iput-object p2, p0, Ldht;->b:Lchv;

    .line 7
    .line 8
    iput-object p3, p0, Ldht;->c:Lixb;

    .line 9
    .line 10
    return-void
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
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 5

    .line 1
    sget-object v0, Ldhu;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->c()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llpe;

    .line 8
    .line 9
    const-string v1, "internalInitialize"

    .line 10
    .line 11
    const/16 v2, 0x66

    .line 12
    .line 13
    const-string v3, "com/google/android/apps/miphone/aiai/captions/tulip/uplink/impl/UplinkPlayerImpl"

    .line 14
    .line 15
    const-string v4, "UplinkPlayerImpl.java"

    .line 16
    .line 17
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Llpe;

    .line 22
    .line 23
    const-string v1, "UplinkPlayerImpl::internalInitialize(): Initializing.... Audio Source: %s"

    .line 24
    .line 25
    iget-object v2, p0, Ldht;->b:Lchv;

    .line 26
    .line 27
    invoke-interface {v0, v1, v2}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Ldht;->a:Ldhu;

    .line 31
    .line 32
    iget-object p0, p0, Ldht;->c:Lixb;

    .line 33
    .line 34
    :try_start_0
    iget-object v0, v0, Ldhu;->f:Lixs;

    .line 35
    .line 36
    invoke-virtual {v0, p0}, Lixs;->c(Lixb;)V
    :try_end_0
    .catch Lixq; {:try_start_0 .. :try_end_0} :catch_0

    .line 37
    .line 38
    .line 39
    const/4 p0, 0x0

    .line 40
    return-object p0

    .line 41
    :catch_0
    move-exception p0

    .line 42
    new-instance v0, Ldhi;

    .line 43
    .line 44
    invoke-direct {v0, p0}, Ldhi;-><init>(Ljava/lang/Throwable;)V

    .line 45
    .line 46
    .line 47
    throw v0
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
