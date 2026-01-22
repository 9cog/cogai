.class final Lhkv;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lhlj;


# instance fields
.field public final a:Lhjo;

.field public final b:Lhki;

.field public c:Ljava/util/Set;

.field public d:Z

.field final synthetic e:Lhkw;

.field public f:Lhmh;


# direct methods
.method public constructor <init>(Lhkw;Lhjo;Lhki;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lhkv;->e:Lhkw;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    iput-object p1, p0, Lhkv;->f:Lhmh;

    .line 8
    .line 9
    iput-object p1, p0, Lhkv;->c:Ljava/util/Set;

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    iput-boolean p1, p0, Lhkv;->d:Z

    .line 13
    .line 14
    iput-object p2, p0, Lhkv;->a:Lhjo;

    .line 15
    .line 16
    iput-object p3, p0, Lhkv;->b:Lhki;

    .line 17
    .line 18
    return-void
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
.method public final a(Lhis;)V
    .locals 1

    .line 1
    new-instance v0, Lhku;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lhku;-><init>(Lhkv;Lhis;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lhkv;->e:Lhkw;

    .line 7
    .line 8
    iget-object p0, p0, Lhkw;->k:Landroid/os/Handler;

    .line 9
    .line 10
    invoke-virtual {p0, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 11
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
.end method

.method public final b(Lhis;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lhkv;->e:Lhkw;

    .line 2
    .line 3
    iget-object v0, v0, Lhkw;->j:Ljava/util/Map;

    .line 4
    .line 5
    iget-object p0, p0, Lhkv;->b:Lhki;

    .line 6
    .line 7
    invoke-interface {v0, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lhks;

    .line 12
    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Lhks;->l(Lhis;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final c()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lhkv;->d:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lhkv;->f:Lhmh;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v1, p0, Lhkv;->a:Lhjo;

    .line 10
    .line 11
    iget-object p0, p0, Lhkv;->c:Ljava/util/Set;

    .line 12
    .line 13
    invoke-interface {v1, v0, p0}, Lhjo;->l(Lhmh;Ljava/util/Set;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
    .line 17
    .line 18
.end method
