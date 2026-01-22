.class public final synthetic Liec;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzc;


# instance fields
.field public final synthetic a:Lied;

.field public final synthetic b:Landroid/net/Uri;


# direct methods
.method public synthetic constructor <init>(Lied;Landroid/net/Uri;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Liec;->a:Lied;

    .line 5
    .line 6
    iput-object p2, p0, Liec;->b:Landroid/net/Uri;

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
.method public final a(Ljava/lang/Object;)Lman;
    .locals 3

    .line 1
    check-cast p1, Ljava/lang/Void;

    .line 2
    .line 3
    iget-object p1, p0, Liec;->a:Lied;

    .line 4
    .line 5
    iget-object v0, p1, Lied;->n:Lnzn;

    .line 6
    .line 7
    iget-object p0, p0, Liec;->b:Landroid/net/Uri;

    .line 8
    .line 9
    iget-object v1, p1, Lied;->c:Lhvh;

    .line 10
    .line 11
    iget-object v1, v1, Lhvh;->g:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0, p0, v1}, Liei;->d(Lnzn;Landroid/net/Uri;Ljava/lang/String;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    const-string p1, "%s: Final file checksum verification failed. %s."

    .line 20
    .line 21
    const-string v0, "DeltaFileDownloaderCallbackImpl"

    .line 22
    .line 23
    invoke-static {p1, v0, p0}, Liey;->e(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    invoke-static {}, Lhuu;->a()Lkob;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    sget-object p1, Lhut;->F:Lhut;

    .line 31
    .line 32
    iput-object p1, p0, Lkob;->d:Ljava/lang/Object;

    .line 33
    .line 34
    invoke-virtual {p0}, Lkob;->a()Lhuu;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-static {p0}, Lmgb;->H(Ljava/lang/Throwable;)Lman;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    iget-object p0, p1, Lied;->c:Lhvh;

    .line 44
    .line 45
    iget v0, p1, Lied;->m:I

    .line 46
    .line 47
    iget-object v1, p1, Lied;->b:Licd;

    .line 48
    .line 49
    iget-object p1, p1, Lied;->l:Ljava/util/concurrent/Executor;

    .line 50
    .line 51
    sget-object v2, Lhvr;->e:Lhvr;

    .line 52
    .line 53
    invoke-static {v2, p0, v0, v1, p1}, Lieh;->c(Lhvr;Lhvh;ILicd;Ljava/util/concurrent/Executor;)Lman;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    :goto_0
    return-object p0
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
