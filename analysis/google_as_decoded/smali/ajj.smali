.class public final Lajj;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public final a:Lajg;

.field public final b:Ljava/util/Map;

.field public c:Z

.field public d:Landroid/os/Bundle;

.field public e:Z

.field public f:Z

.field public final g:Lwp;

.field private final h:Lofi;


# direct methods
.method public constructor <init>(Lajg;Lofi;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lajj;->a:Lajg;

    .line 5
    .line 6
    iput-object p2, p0, Lajj;->h:Lofi;

    .line 7
    .line 8
    new-instance p1, Lwp;

    .line 9
    .line 10
    const/4 p2, 0x0

    .line 11
    invoke-direct {p1, p2}, Lwp;-><init>([B)V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lajj;->g:Lwp;

    .line 15
    .line 16
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 17
    .line 18
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, Lajj;->b:Ljava/util/Map;

    .line 22
    .line 23
    const/4 p1, 0x1

    .line 24
    iput-boolean p1, p0, Lajj;->f:Z

    .line 25
    .line 26
    return-void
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
.method public final a()V
    .locals 2

    .line 1
    iget-object v0, p0, Lajj;->a:Lajg;

    .line 2
    .line 3
    invoke-interface {v0}, Lajg;->J()Laaz;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v0, v0, Laaz;->a:Laay;

    .line 8
    .line 9
    sget-object v1, Laay;->b:Laay;

    .line 10
    .line 11
    if-ne v0, v1, :cond_1

    .line 12
    .line 13
    iget-boolean v0, p0, Lajj;->c:Z

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, Lajj;->h:Lofi;

    .line 18
    .line 19
    invoke-interface {v0}, Lofi;->a()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lajj;->a:Lajg;

    .line 23
    .line 24
    invoke-interface {v0}, Lajg;->J()Laaz;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    new-instance v1, Laji;

    .line 29
    .line 30
    invoke-direct {v1, p0}, Laji;-><init>(Lajj;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, v1}, Laaz;->a(Labb;)V

    .line 34
    .line 35
    .line 36
    const/4 v0, 0x1

    .line 37
    iput-boolean v0, p0, Lajj;->c:Z

    .line 38
    .line 39
    return-void

    .line 40
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string v0, "SavedStateRegistry was already attached."

    .line 43
    .line 44
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 49
    .line 50
    const-string v0, "Restarter must be created only during owner\'s initialization stage"

    .line 51
    .line 52
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p0
    .line 56
    .line 57
    .line 58
    .line 59
.end method
