.class public final synthetic Ldfj;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lkza;


# instance fields
.field public final synthetic a:Ldfr;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Ldfr;I)V
    .locals 0

    .line 1
    iput p2, p0, Ldfj;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Ldfj;->a:Ldfr;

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
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget v0, p0, Ldfj;->b:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x1

    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    check-cast p1, Ljava/lang/Void;

    .line 9
    .line 10
    iget-object p0, p0, Ldfj;->a:Ldfr;

    .line 11
    .line 12
    :try_start_0
    iget-boolean p1, p0, Ldfr;->c:Z

    .line 13
    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    iget-object p1, p0, Ldfr;->t:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 17
    .line 18
    invoke-virtual {p1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->getAndSet(Z)Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    if-eqz p1, :cond_0

    .line 23
    .line 24
    iget-object p1, p0, Ldfr;->n:Lcul;

    .line 25
    .line 26
    sget-object v0, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 27
    .line 28
    invoke-interface {p1, v3, v0, v3}, Lcul;->x(ZLjava/util/Locale;Z)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    iget-object p1, p0, Ldfr;->n:Lcul;

    .line 33
    .line 34
    invoke-interface {p1}, Lcul;->D()V
    :try_end_0
    .catch Lcug; {:try_start_0 .. :try_end_0} :catch_0

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :catch_0
    move-exception p1

    .line 39
    iget-object p0, p0, Ldfr;->b:Lcuh;

    .line 40
    .line 41
    invoke-interface {p0, p1}, Lcuh;->b(Lcug;)V

    .line 42
    .line 43
    .line 44
    :goto_0
    return-object v1

    .line 45
    :cond_1
    check-cast p1, Ljava/lang/Void;

    .line 46
    .line 47
    iget-object p0, p0, Ldfj;->a:Ldfr;

    .line 48
    .line 49
    iget-object p1, p0, Ldfr;->s:Ljava/lang/Object;

    .line 50
    .line 51
    monitor-enter p1

    .line 52
    :try_start_1
    iput-boolean v3, p0, Ldfr;->u:Z

    .line 53
    .line 54
    iput-boolean v2, p0, Ldfr;->v:Z

    .line 55
    .line 56
    monitor-exit p1

    .line 57
    return-object v1

    .line 58
    :catchall_0
    move-exception p0

    .line 59
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 60
    throw p0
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
