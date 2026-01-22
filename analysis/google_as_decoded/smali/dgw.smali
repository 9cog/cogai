.class public final Ldgw;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ldgf;


# static fields
.field public static final a:Llph;


# instance fields
.field public final b:Lmaq;

.field public final c:Landroid/content/Context;

.field public final d:Ldgk;

.field public volatile e:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflc;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Ldgw;->a:Llph;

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

.method public constructor <init>(Landroid/content/Context;Ldgk;Lmaq;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Ldgw;->e:Z

    .line 6
    .line 7
    iput-object p1, p0, Ldgw;->c:Landroid/content/Context;

    .line 8
    .line 9
    iput-object p3, p0, Ldgw;->b:Lmaq;

    .line 10
    .line 11
    iput-object p2, p0, Ldgw;->d:Ldgk;

    .line 12
    .line 13
    return-void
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
.method public final a(Ljava/util/Set;)Lman;
    .locals 5

    .line 1
    sget-object v0, Ldgw;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llpe;

    .line 8
    .line 9
    const-string v1, "fetch"

    .line 10
    .line 11
    const/16 v2, 0x3a

    .line 12
    .line 13
    const-string v3, "com/google/android/apps/miphone/aiai/captions/tulip/tts/androidimpl/TtsLangFetcherImpl"

    .line 14
    .line 15
    const-string v4, "TtsLangFetcherImpl.java"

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
    const-string v1, "TtsLangFetcherImpl::fetch(). Fetching locales %s"

    .line 24
    .line 25
    const-string v2, " ; "

    .line 26
    .line 27
    invoke-static {v2, p1}, Landroid/text/TextUtils;->join(Ljava/lang/CharSequence;Ljava/lang/Iterable;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-interface {v0, v1, v2}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Ldgw;->d:Ldgk;

    .line 35
    .line 36
    invoke-interface {v0}, Ldgk;->b()Lman;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-static {v0}, Lmaf;->q(Lman;)Lmaf;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    new-instance v1, Ldgo;

    .line 45
    .line 46
    invoke-direct {v1, p0, p1}, Ldgo;-><init>(Ldgw;Ljava/util/Set;)V

    .line 47
    .line 48
    .line 49
    iget-object p0, p0, Ldgw;->b:Lmaq;

    .line 50
    .line 51
    invoke-static {v0, v1, p0}, Llys;->h(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    return-object p0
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

.method public final b()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Ldgw;->e:Z

    .line 2
    .line 3
    return p0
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
